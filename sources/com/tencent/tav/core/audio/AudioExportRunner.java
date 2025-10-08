package com.tencent.tav.core.audio;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.EncoderWriter;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.logger.Logger;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public class AudioExportRunner implements Runnable {
    static final int EDGE_DURATION_MS = 200;
    private static final int MAX_INPUT_SIZE = 8192;
    private static String MIME = "audio/mp4a-latm";
    static final int PACKET_FPS = 44;
    public static final String TAG = "AudioEncoder";
    private static final long WAIT_TRANSIENT_MS = 20;
    IAudioSource<? extends IDecoderTrack> mAudioAsset;
    IDecoderTrack mAudioDecoder;
    private MediaCodec mAudioEncoder;
    private ExportCallback mCallback;
    private FileOutputStream mFos;
    private String mSavePath;
    CMTimeRange mSelectedTimeRange;
    private Thread mThread;
    private String mMime = MIME;
    private int mRate = EncoderWriter.OUTPUT_AUDIO_BIT_RATE;
    private int mSampleRate = 44100;
    private int mChannelCount = 1;
    private int mStatus = 0;
    private AtomicBoolean mStop = new AtomicBoolean(false);
    private boolean mCancel = false;
    private boolean enOfAudioInputStream = false;

    public AudioExportRunner(IAudioSource<? extends IDecoderTrack> iAudioSource, CMTimeRange cMTimeRange) {
        this.mAudioAsset = iAudioSource;
        if (cMTimeRange == null) {
            this.mSelectedTimeRange = new CMTimeRange(CMTime.CMTimeZero, iAudioSource.getDuration());
        } else {
            this.mSelectedTimeRange = cMTimeRange;
        }
    }

    private int dequeueInputBuffer(MediaCodec mediaCodec) {
        try {
            return mediaCodec.dequeueInputBuffer(1000L);
        } catch (Error | Exception e16) {
            Logger.e(TAG, "dequeueInputBuffer e = ", e16);
            if (e16 instanceof MediaCodec.CodecException) {
                StringBuilder sb6 = new StringBuilder("CodecException - isTransient = ");
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) e16;
                sb6.append(codecException.isTransient());
                sb6.append(" , isRecoverable = ");
                sb6.append(codecException.isRecoverable());
                sb6.append(" , errorCode = ");
                sb6.append(codecException.getErrorCode());
                Logger.e(TAG, sb6.toString());
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    return dequeueInputBuffer(mediaCodec);
                }
            }
            throw e16;
        }
    }

    private ByteBuffer getInputBuffer(int i16) {
        return this.mAudioEncoder.getInputBuffer(i16);
    }

    private ByteBuffer getOutputBuffer(int i16) {
        return this.mAudioEncoder.getOutputBuffer(i16);
    }

    private void initAudioDecoder() {
        try {
            IDecoderTrack sourceAudioDecoder = this.mAudioAsset.getSourceAudioDecoder(this.mSelectedTimeRange);
            this.mAudioDecoder = sourceAudioDecoder;
            sourceAudioDecoder.start();
            CMTime start = this.mSelectedTimeRange.getStart();
            IDecoderTrack iDecoderTrack = this.mAudioDecoder;
            CMTime cMTimeSub = CMTime.CMTimeZero;
            if (start.bigThan(cMTimeSub)) {
                cMTimeSub = start.sub(CMTime.fromMs(200L));
            }
            iDecoderTrack.seekTo(cMTimeSub, false, false);
        } catch (Throwable unused) {
        }
    }

    private void initAudioEncoder() throws IOException {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MIME, this.mSampleRate, this.mChannelCount);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.mRate);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", 8192);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.mMime);
        this.mAudioEncoder = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
    }

    private boolean isFinish(MediaCodec.BufferInfo bufferInfo) {
        return bufferInfo.presentationTimeUs >= this.mSelectedTimeRange.getEndUs();
    }

    private boolean isValidBuffer(MediaCodec.BufferInfo bufferInfo) {
        return bufferInfo.size > 0 && bufferInfo.presentationTimeUs >= this.mSelectedTimeRange.getStartUs() && bufferInfo.presentationTimeUs <= this.mSelectedTimeRange.getEndUs() && (bufferInfo.flags & 2) == 0;
    }

    private void notifyProgressUpdate(long j16) {
        CMTimeRange cMTimeRange;
        if (this.mCallback == null || (cMTimeRange = this.mSelectedTimeRange) == null) {
            return;
        }
        this.mCallback.onProgress(this.mStatus, ((j16 - cMTimeRange.getStartUs()) * 1.0f) / this.mSelectedTimeRange.getDurationUs());
    }

    private void queueInputBuffer(MediaCodec mediaCodec, int i16, int i17, int i18, long j16, int i19) throws MediaCodec.CryptoException, InterruptedException {
        try {
            mediaCodec.queueInputBuffer(i16, i17, i18, j16, i19);
        } catch (Error | Exception e16) {
            Logger.e(TAG, "queueInputBuffer", e16);
            if (e16 instanceof MediaCodec.CodecException) {
                StringBuilder sb6 = new StringBuilder("CodecException - isTransient = ");
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) e16;
                sb6.append(codecException.isTransient());
                sb6.append(" , isRecoverable = ");
                sb6.append(codecException.isRecoverable());
                sb6.append(" , errorCode = ");
                sb6.append(codecException.getErrorCode());
                Logger.e(TAG, sb6.toString());
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    queueInputBuffer(mediaCodec, i16, i17, i18, j16, i19);
                }
            }
            throw e16;
        }
    }

    private void readNextSample() throws MediaCodec.CryptoException {
        CMSampleBuffer sample = this.mAudioDecoder.readSample();
        CMTime time = sample.getTime();
        if (time.value > 0 && time.getTimeUs() <= this.mSelectedTimeRange.getEndUs()) {
            ByteBuffer sampleByteBuffer = sample.getSampleByteBuffer();
            int iLimit = sampleByteBuffer.limit() - sampleByteBuffer.position();
            byte[] bArr = new byte[iLimit];
            sampleByteBuffer.get(bArr);
            writeAudioSample(time, iLimit, bArr);
            return;
        }
        long stateCode = sample.getState().getStateCode();
        if (stateCode >= -1 && !this.enOfAudioInputStream) {
            signalEndOfAudioStream();
            this.enOfAudioInputStream = true;
        }
        this.mStatus = stateCode < -1 ? 255 : this.mStatus;
    }

    private void signalEndOfAudioStream() {
        try {
            Logger.d(TAG, "signalEndOfAudioStream: ");
            int iDequeueInputBuffer = dequeueInputBuffer(this.mAudioEncoder);
            if (iDequeueInputBuffer >= 0) {
                queueInputBuffer(this.mAudioEncoder, iDequeueInputBuffer, 0, 0, 0L, 4);
            }
        } catch (Throwable th6) {
            Logger.e(TAG, "signalEndOfAudioStream failed", th6);
        }
    }

    private synchronized void stop() {
        if (!this.mStop.get()) {
            this.mStop.set(true);
            try {
                this.mAudioDecoder.release();
                this.mAudioEncoder.stop();
                this.mAudioEncoder.release();
                this.mFos.flush();
                this.mFos.close();
            } catch (Exception unused) {
            }
        }
        notifyProgressUpdate(this.mSelectedTimeRange.getEndUs());
        this.mCancel = false;
    }

    private void waitTime(long j16) throws InterruptedException {
        try {
            wait(j16);
        } catch (InterruptedException unused) {
        }
    }

    private void write(byte[] bArr) throws IOException {
        if (this.mFos == null) {
            this.mFos = new FileOutputStream(this.mSavePath);
        }
        this.mFos.write(bArr);
    }

    private void writeAudioSample(CMTime cMTime, int i16, byte[] bArr) throws MediaCodec.CryptoException {
        int i17 = 0;
        while (i16 - i17 > 0) {
            int iDequeueInputBuffer = this.mAudioEncoder.dequeueInputBuffer(-1L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                int iMin = Math.min(inputBuffer.capacity(), i16);
                inputBuffer.put(bArr, i17, iMin);
                i17 += iMin;
                this.mAudioEncoder.queueInputBuffer(iDequeueInputBuffer, 0, iMin, cMTime.getTimeUs(), 1);
            }
        }
    }

    public synchronized void cancel() {
        this.mCancel = true;
    }

    public int getRate() {
        return this.mRate;
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public String getSavePath() {
        return this.mSavePath;
    }

    public CMTimeRange getSelectedTimeRange() {
        return this.mSelectedTimeRange;
    }

    public void prepare() throws IOException {
        initAudioDecoder();
        initAudioEncoder();
    }

    @Override // java.lang.Runnable
    public void run() {
        Logger.d(TAG, "encoder start - " + this);
        while (this.mStatus <= 1 && !this.mCancel) {
            try {
                readNextSample();
                writeAudioSample();
            } catch (Throwable unused) {
                this.mStatus = 255;
            }
        }
        if (this.mCancel) {
            this.mStatus = 4;
        }
        Logger.d(TAG, "encoder finish - " + this + "  mStatus = " + this.mStatus);
        stop();
    }

    public void setAsset(IAudioSource<? extends IDecoderTrack> iAudioSource) {
        this.mAudioAsset = iAudioSource;
    }

    public void setCallback(ExportCallback exportCallback) {
        this.mCallback = exportCallback;
    }

    public void setMime(String str) {
        this.mMime = str;
    }

    public void setRate(int i16) {
        this.mRate = i16;
    }

    public void setSampleRate(int i16) {
        this.mSampleRate = i16;
    }

    public void setSavePath(String str) {
        this.mSavePath = str;
    }

    public void setSelectedTimeRange(CMTimeRange cMTimeRange) {
        this.mSelectedTimeRange = cMTimeRange;
    }

    public synchronized void start() {
        if (this.mThread == null) {
            this.mAudioEncoder.start();
            Thread thread = new Thread(this);
            this.mThread = thread;
            thread.start();
            this.mStop.set(false);
            this.mCancel = false;
            this.enOfAudioInputStream = false;
            this.mStatus = 1;
        }
    }

    private void writeAudioSample() throws IOException {
        int iDequeueOutputBuffer;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        do {
            iDequeueOutputBuffer = this.mAudioEncoder.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer >= 0 && isValidBuffer(bufferInfo) && this.mStatus != 2) {
                if ((bufferInfo.flags & 4) != 0) {
                    Logger.d(TAG, "writeAudioFrame: BUFFER_FLAG_END_OF_STREAM ");
                    this.mStatus = 2;
                }
                ByteBuffer outputBuffer = getOutputBuffer(iDequeueOutputBuffer);
                outputBuffer.position(bufferInfo.offset);
                int i16 = bufferInfo.size;
                byte[] bArr = new byte[i16 + 7];
                outputBuffer.get(bArr, 7, i16);
                EncoderUtils.addADTStoPacket(bArr, this.mChannelCount);
                Logger.v(TAG, "dequeue finish - " + bufferInfo.presentationTimeUs + "--" + bufferInfo.flags + " -- " + bufferInfo.size + "  -  " + iDequeueOutputBuffer + " endUs = " + this.mSelectedTimeRange.getEndUs());
                write(bArr);
                this.mAudioEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if (this.mStatus != 2) {
                    notifyProgressUpdate(bufferInfo.presentationTimeUs);
                } else {
                    notifyProgressUpdate(this.mSelectedTimeRange.getEndUs());
                }
            } else if (isFinish(bufferInfo)) {
                this.mStatus = 2;
            } else if (iDequeueOutputBuffer != -1 && iDequeueOutputBuffer != -2) {
                if ((bufferInfo.flags & 4) != 0) {
                    Logger.d(TAG, "writeAudioFrame: BUFFER_FLAG_END_OF_STREAM " + bufferInfo.size + "/" + bufferInfo.presentationTimeUs);
                    this.mStatus = 2;
                    this.mAudioEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                } else {
                    this.mAudioEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                }
            }
        } while (iDequeueOutputBuffer >= 0);
    }
}
