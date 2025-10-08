package com.tencent.qqmusic.mediaplayer.codec;

import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.text.TextUtils;
import android.view.Surface;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.AudioInformation;
import com.tencent.qqmusic.mediaplayer.AudioRecognition;
import com.tencent.qqmusic.mediaplayer.NativeLibs;
import com.tencent.qqmusic.mediaplayer.codec.ffmpeg.FfmpegRecognition;
import com.tencent.qqmusic.mediaplayer.codec.flac.FLACRecognition;
import com.tencent.qqmusic.mediaplayer.codec.wav.WavRecognition;
import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.SeekTable;
import com.tencent.qqmusic.mediaplayer.seektable.flac.FlacSeekTable;
import com.tencent.qqmusic.mediaplayer.seektable.mp3.Mp3SeekTable;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.Mp4SeekTable;
import com.tencent.qqmusic.mediaplayer.upstream.FileDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class MediaCodecDecoder extends BaseDecoder {
    private static final int CONTINUOUS_TIMEOUT_COUNT = 500;
    private static final String KEY_BIT_RATE = "bit-rate";
    private static final String KEY_PCM_ENCODING = "pcm-encoding";
    private static final String TAG = "MediaCodecDecoder";
    private static final long TIMEOUT_AUTO_SEEK_INTERVAL_MS = 5000;
    private static final int TIMEOUT_US = 1000;
    private final MediaExtractor mMediaExtractor = new MediaExtractor();
    private MediaCodec mMediaCodec = null;
    private AudioInformation mInfo = null;
    private boolean mDecoderFinished = false;
    private long mCurrentDecodeTime = 0;
    private volatile byte[] mRemainBuffer = null;
    private SeekTable mSeekTable = null;
    private long mFileSize = 0;
    private WeakReference<AudioTrack> mAudioTrackRef = new WeakReference<>(null);

    /* loaded from: classes11.dex */
    public static class BufferTimeoutException extends Exception {
        public BufferTimeoutException() {
            super("buffer timeout exception");
        }
    }

    /* loaded from: classes11.dex */
    public static class NullInputBufferException extends Exception {
        public NullInputBufferException() {
            super("Null Input Buffer exception");
        }
    }

    private int decodeDataInternal(int i16, byte[] bArr) throws MediaCodec.CryptoException, BufferTimeoutException {
        int iProcessInputOutputBuffer;
        byte[] bArr2 = this.mRemainBuffer;
        if (bArr2 != null && bArr2.length > 0) {
            if (i16 >= bArr2.length) {
                System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
                int length = bArr2.length;
                this.mRemainBuffer = null;
                return length;
            }
            System.arraycopy(bArr2, 0, bArr, 0, i16);
            int length2 = bArr2.length - i16;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(bArr2, i16, bArr3, 0, length2);
            this.mRemainBuffer = bArr3;
            return i16;
        }
        if (this.mMediaCodec == null) {
            return 0;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iMin = 0;
        int i17 = 0;
        while (!this.mDecoderFinished && iMin <= 0) {
            try {
                iProcessInputOutputBuffer = processInputOutputBuffer(bufferInfo);
            } catch (NullInputBufferException unused) {
            }
            if (iProcessInputOutputBuffer == -3) {
                Logger.i(TAG, "INFO_OUTPUT_BUFFERS_CHANGED");
            } else if (iProcessInputOutputBuffer == -2) {
                MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
                AudioTrack audioTrack = this.mAudioTrackRef.get();
                if (audioTrack != null && outputFormat != null) {
                    audioTrack.setPlaybackRate(outputFormat.getInteger("sample-rate"));
                }
                Logger.i(TAG, "New format " + outputFormat);
            } else if (iProcessInputOutputBuffer != -1) {
                ByteBuffer outputBuffer = this.mMediaCodec.getOutputBuffer(iProcessInputOutputBuffer);
                if (outputBuffer != null) {
                    iMin = Math.min(Math.min(i16, outputBuffer.remaining()), bArr.length);
                    outputBuffer.get(bArr, 0, iMin);
                    int i18 = bufferInfo.size;
                    if (i18 > i16) {
                        int i19 = i18 - i16;
                        this.mRemainBuffer = new byte[i19];
                        outputBuffer.get(this.mRemainBuffer, 0, i19);
                    }
                    outputBuffer.clear();
                    this.mMediaCodec.releaseOutputBuffer(iProcessInputOutputBuffer, false);
                    long j16 = this.mCurrentDecodeTime;
                    this.mCurrentDecodeTime = bufferInfo.presentationTimeUs / 1000;
                    AudioInformation audioInformation = this.mInfo;
                    if (audioInformation != null && audioInformation.getBitDepth() == 0) {
                        this.mInfo.setBitDept(AudioRecognition.calcBitDept(bufferInfo.size, this.mCurrentDecodeTime - j16, this.mInfo.getChannels(), this.mInfo.getSampleRate()));
                    }
                }
            } else {
                i17++;
                Logger.i(TAG, "dequeueOutputBuffer timed out!");
                if (i17 == 500) {
                    throw new BufferTimeoutException();
                }
            }
            if ((bufferInfo.flags & 4) != 0) {
                this.mDecoderFinished = true;
                this.mCurrentDecodeTime = getDuration();
                Logger.i(TAG, "OutputBuffer BUFFER_FLAG_END_OF_STREAM");
            }
        }
        return iMin;
    }

    public static AudioFormat.AudioType getAudioType(String str) {
        boolean z16;
        AudioFormat.AudioType audioType = AudioFormat.AudioType.UNSUPPORT;
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(str);
            z16 = true;
        } catch (Throwable th6) {
            Logger.e(TAG, "getAudioType", th6);
            z16 = false;
        }
        if (!z16) {
            return audioType;
        }
        FileDataSource fileDataSource = new FileDataSource(str);
        fileDataSource.open();
        AudioFormat.AudioType audioType2 = getAudioType(mediaExtractor, fileDataSource);
        fileDataSource.close();
        return audioType2;
    }

    private static MediaFormat getMediaFormatByExtractor(MediaExtractor mediaExtractor) {
        for (int i16 = 0; i16 < mediaExtractor.getTrackCount(); i16++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i16);
            String string = trackFormat.getString("mime");
            if (!TextUtils.isEmpty(string) && string.startsWith("audio")) {
                return trackFormat;
            }
        }
        return null;
    }

    private boolean initAudioInformation(String str, int i16, MediaFormat mediaFormat, IDataSource iDataSource, AudioFormat.AudioType audioType) throws MediaCodec.CryptoException, IOException {
        MediaFormat outputFormat;
        this.mMediaExtractor.selectTrack(i16);
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
        this.mMediaCodec = mediaCodecCreateDecoderByType;
        mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
        this.mMediaCodec.start();
        int iProcessInputOutputBuffer = -1;
        for (int i17 = 0; i17 < 500 && (iProcessInputOutputBuffer == -1 || iProcessInputOutputBuffer == -3); i17++) {
            try {
                iProcessInputOutputBuffer = processInputOutputBuffer(new MediaCodec.BufferInfo());
            } catch (NullInputBufferException unused) {
            }
            if (iProcessInputOutputBuffer == -2) {
                outputFormat = this.mMediaCodec.getOutputFormat();
                break;
            }
        }
        outputFormat = null;
        if (outputFormat == null) {
            this.mMediaCodec.release();
            return false;
        }
        Logger.i(TAG, "format:" + mediaFormat + " outputFormat:" + outputFormat);
        String str2 = KEY_PCM_ENCODING;
        if (outputFormat.containsKey(str2)) {
            mediaFormat.setInteger(str2, outputFormat.getInteger(str2));
        }
        if (outputFormat.containsKey("sample-rate")) {
            mediaFormat.setInteger("sample-rate", outputFormat.getInteger("sample-rate"));
        }
        if (outputFormat.containsKey("channel-count")) {
            mediaFormat.setInteger("channel-count", outputFormat.getInteger("channel-count"));
        }
        setAudioInformationByMediaFormat(this.mInfo, mediaFormat, iDataSource.getSize());
        if (audioType == AudioFormat.AudioType.FLAC) {
            this.mSeekTable = new FlacSeekTable((int) this.mInfo.getSampleRate());
        } else if (audioType == AudioFormat.AudioType.M4A || audioType == AudioFormat.AudioType.MP4) {
            this.mSeekTable = new Mp4SeekTable();
        } else if (audioType == AudioFormat.AudioType.MP3) {
            this.mSeekTable = new Mp3SeekTable();
        }
        SeekTable seekTable = this.mSeekTable;
        if (seekTable != null) {
            try {
                seekTable.parse(iDataSource);
            } catch (InvalidBoxException e16) {
                this.mSeekTable = null;
                Logger.e(TAG, "seek table parse", e16);
            }
        }
        return this.mInfo.getDuration() > 0 && this.mInfo.getChannels() >= 2;
    }

    private boolean initMediaCodecAndFormat(IDataSource iDataSource) {
        for (int i16 = 0; i16 < this.mMediaExtractor.getTrackCount(); i16++) {
            MediaFormat trackFormat = this.mMediaExtractor.getTrackFormat(i16);
            String string = trackFormat.getString("mime");
            if (!TextUtils.isEmpty(string) && string.startsWith("audio")) {
                this.mInfo = new AudioInformation();
                AudioFormat.AudioType audioType = iDataSource.getAudioType();
                this.mInfo.setAudioType(audioType);
                setAudioType(audioType);
                return initAudioInformation(string, i16, trackFormat, iDataSource, audioType);
            }
        }
        return false;
    }

    private int processInputOutputBuffer(MediaCodec.BufferInfo bufferInfo) throws NullInputBufferException, MediaCodec.CryptoException {
        int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(1000L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = this.mMediaCodec.getInputBuffer(iDequeueInputBuffer);
            if (inputBuffer == null) {
                throw new NullInputBufferException();
            }
            int sampleData = this.mMediaExtractor.readSampleData(inputBuffer, 0);
            if (sampleData < 0) {
                Logger.i(TAG, "InputBuffer BUFFER_FLAG_END_OF_STREAM");
                this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
            } else {
                this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, this.mMediaExtractor.getSampleTime(), 0);
                this.mMediaExtractor.advance();
            }
        }
        return this.mMediaCodec.dequeueOutputBuffer(bufferInfo, 1000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void setAudioInformationByMediaFormat(com.tencent.qqmusic.mediaplayer.AudioInformation r16, android.media.MediaFormat r17, long r18) {
        /*
            r0 = r16
            r1 = r17
            java.lang.String r2 = "sample-rate"
            int r2 = r1.getInteger(r2)
            java.lang.String r3 = "channel-count"
            int r3 = r1.getInteger(r3)
            java.lang.String r4 = "bitrate"
            boolean r5 = r1.containsKey(r4)
            r6 = 0
            if (r5 == 0) goto L21
            int r4 = r1.getInteger(r4)
            int r4 = r4 / 1000
            goto L31
        L21:
            java.lang.String r4 = "bit-rate"
            boolean r5 = r1.containsKey(r4)
            if (r5 == 0) goto L30
            int r4 = r1.getInteger(r4)
            int r4 = r4 / 1000
            goto L31
        L30:
            r4 = r6
        L31:
            r7 = 8
            r9 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r5 = "durationUs"
            if (r4 <= 0) goto L4c
            boolean r11 = r1.containsKey(r5)
            if (r11 == 0) goto L45
            long r7 = r1.getLong(r5)
            long r7 = r7 / r9
            goto L69
        L45:
            long r9 = (long) r4
            long r9 = r18 / r9
            long r9 = r9 * r7
            int r5 = (int) r9
            long r7 = (long) r5
            goto L69
        L4c:
            boolean r11 = r1.containsKey(r5)
            r12 = 0
            if (r11 == 0) goto L68
            long r4 = r1.getLong(r5)
            long r4 = r4 / r9
            int r9 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r9 <= 0) goto L65
            long r9 = r18 / r4
            long r9 = r9 * r7
            int r7 = (int) r9
            r14 = r4
            r4 = r7
            r7 = r14
            goto L69
        L65:
            r7 = r4
            r4 = r6
            goto L69
        L68:
            r7 = r12
        L69:
            java.lang.String r5 = com.tencent.qqmusic.mediaplayer.codec.MediaCodecDecoder.KEY_PCM_ENCODING
            boolean r9 = r1.containsKey(r5)
            r10 = 3
            r11 = 1
            r12 = 2
            if (r9 == 0) goto L7d
            int r5 = r1.getInteger(r5)
            if (r5 == r10) goto L7f
            r9 = 4
            if (r5 == r9) goto L80
        L7d:
            r9 = r12
            goto L80
        L7f:
            r9 = r11
        L80:
            java.lang.String r5 = "bitrate-mode"
            int r6 = r1.getInteger(r5)     // Catch: java.lang.Exception -> L86
        L86:
            if (r6 == r11) goto L8f
            if (r6 == r12) goto L8b
            goto L92
        L8b:
            r0.setCbr(r11)
            goto L92
        L8f:
            r0.setCbr(r10)
        L92:
            long r1 = (long) r2
            r0.setSampleRate(r1)
            r0.setChannels(r3)
            r0.setDuration(r7)
            r0.setBitrate(r4)
            r0.setBitDept(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.codec.MediaCodecDecoder.setAudioInformationByMediaFormat(com.tencent.qqmusic.mediaplayer.AudioInformation, android.media.MediaFormat, long):void");
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int decodeData(int i16, byte[] bArr) {
        long currentTime;
        try {
            return decodeDataInternal(i16, bArr);
        } catch (BufferTimeoutException unused) {
            do {
                currentTime = getCurrentTime() + TIMEOUT_AUTO_SEEK_INTERVAL_MS;
                Logger.i(TAG, "decodeData buffer timeout, seekTime:" + currentTime);
                seekTo((int) Math.min(getDuration(), currentTime));
                try {
                    return decodeDataInternal(i16, bArr);
                } catch (BufferTimeoutException unused2) {
                    if (currentTime < getDuration()) {
                        return -1;
                    }
                }
            } while (currentTime < getDuration());
            return -1;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public AudioInformation getAudioInformation() {
        return this.mInfo;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getBytePositionOfTime(long j16) {
        int bitrate = this.mInfo.getBitrate();
        SeekTable seekTable = this.mSeekTable;
        if (seekTable != null) {
            return seekTable.seek(j16);
        }
        if (bitrate > 0) {
            return j16 * bitrate;
        }
        if (getDuration() > 0) {
            return (this.mFileSize * j16) / getDuration();
        }
        return 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getCurrentTime() {
        return this.mCurrentDecodeTime;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getDuration() {
        AudioInformation audioInformation = this.mInfo;
        if (audioInformation != null) {
            return audioInformation.getDuration();
        }
        return 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int getErrorCodeMask() {
        return -1;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getMinBufferSize() {
        AudioInformation audioInformation = this.mInfo;
        if (audioInformation == null) {
            return 0L;
        }
        int bitDepth = audioInformation.getBitDepth();
        return AudioTrack.getMinBufferSize((int) this.mInfo.getSampleRate(), 12, bitDepth == 1 ? 3 : bitDepth == 4 ? 4 : 2);
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public List<NativeLibs> getNativeLibs() {
        return new ArrayList();
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int init(INativeDataSource iNativeDataSource) {
        return -1;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int release() {
        this.mMediaExtractor.release();
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return 0;
        }
        mediaCodec.release();
        return 0;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int seekTo(int i16) {
        this.mMediaCodec.flush();
        this.mRemainBuffer = null;
        this.mMediaExtractor.seekTo(i16 * 1000, 2);
        this.mCurrentDecodeTime = i16;
        return i16;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public void setAudioTrack(AudioTrack audioTrack) {
        this.mAudioTrackRef = new WeakReference<>(audioTrack);
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int init(String str, boolean z16) {
        return init(new FileDataSource(str));
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int init(final IDataSource iDataSource) {
        if (iDataSource == null) {
            return -1;
        }
        try {
            iDataSource.open();
            this.mMediaExtractor.setDataSource(new MediaDataSource() { // from class: com.tencent.qqmusic.mediaplayer.codec.MediaCodecDecoder.1
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }

                @Override // android.media.MediaDataSource
                public long getSize() {
                    return iDataSource.getSize();
                }

                @Override // android.media.MediaDataSource
                public int readAt(long j16, byte[] bArr, int i16, int i17) {
                    return iDataSource.readAt(j16, bArr, i16, i17);
                }
            });
            this.mFileSize = iDataSource.getSize();
            return initMediaCodecAndFormat(iDataSource) ? 0 : -1;
        } catch (Throwable th6) {
            Logger.e(TAG, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, th6);
            return -1;
        }
    }

    private static AudioFormat.AudioType getAudioType(MediaExtractor mediaExtractor, IDataSource iDataSource) {
        AudioFormat.AudioType audioType = AudioFormat.AudioType.UNSUPPORT;
        MediaFormat mediaFormatByExtractor = getMediaFormatByExtractor(mediaExtractor);
        if (mediaFormatByExtractor == null) {
            return audioType;
        }
        String string = mediaFormatByExtractor.getString("mime");
        if (TextUtils.isEmpty(string) || !string.startsWith("audio")) {
            return audioType;
        }
        switch (string) {
            case "audio/vorbis":
                return AudioFormat.AudioType.OGG;
            case "audio/mp4a-latm":
                return FfmpegRecognition.isM4a(iDataSource) ? AudioFormat.AudioType.M4A : audioType;
            case "audio/raw":
                if (FLACRecognition.isFlac(iDataSource)) {
                    return AudioFormat.AudioType.FLAC;
                }
                return WavRecognition.isWav(iDataSource) ? AudioFormat.AudioType.WAV : audioType;
            case "audio/flac":
                return AudioFormat.AudioType.FLAC;
            case "audio/mpeg":
                return AudioFormat.AudioType.MP3;
            default:
                return audioType;
        }
    }
}
