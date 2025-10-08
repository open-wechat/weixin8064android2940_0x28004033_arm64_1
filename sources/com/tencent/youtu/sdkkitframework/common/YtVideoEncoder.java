package com.tencent.youtu.sdkkitframework.common;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import android.view.Surface;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;

/* loaded from: classes13.dex */
public class YtVideoEncoder {
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "YtVideoEncoder";
    public static int mCropWidth;
    private static int mHeight;
    private static int mWidth;
    private static JSONArray supportCodecJSONArray;
    private static final Set<Integer> supportCodecType;
    private MediaCodecInfo codecInfo;
    byte[] mCroppedData;
    private CountDownLatch mNewFrameLatch;
    private File mOutputFile;
    private MediaMuxer mediaMuxer;
    private MediaFormat mediaMuxerFormat;
    private String outputFileString;
    private MediaCodec videoEncoder;
    private int videoTrackIndex;
    private ConcurrentLinkedQueue<YTImageData> vidoeEncodeQueue = new ConcurrentLinkedQueue<>();
    private boolean isMediaMuxerStarted = false;
    private final Object mFrameSync = new Object();
    private final Object mediaMuxerSync = new Object();
    private int videoRotation = 0;
    private int videoGenerateIndex = 0;
    private int addedTrackCount = 0;
    private boolean mNoMoreFrames = false;
    private boolean isEncodingStarted = false;
    private int colorFormat = 21;
    private int realColorFormat = 0;
    private Map<MediaCodecInfo, Set<Integer>> selectEncode = new HashMap();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface VideoEncodeResultCode {
        public static final int VIDEO_ENCODE_FAIL = -2;
        public static final int VIDEO_ENCODE_SUCCESS = 0;
        public static final int VIDEO_MEDIA_NOT_HAS_USE = -1;
        public static final int VIDEO_START_SUCCESS = 0;
    }

    static {
        HashSet hashSet = new HashSet();
        supportCodecType = hashSet;
        hashSet.add(21);
        hashSet.add(39);
        hashSet.add(19);
        hashSet.add(20);
    }

    private void I420ToNV21(int i16, int i17, byte[] bArr, byte[] bArr2) {
        if (bArr2 == null) {
            bArr2 = new byte[((i16 * i17) * 3) / 2];
        }
        int i18 = i16 * i17;
        if (i18 >= 0) {
            System.arraycopy(bArr, 0, bArr2, 0, i18);
        }
        int i19 = (i18 / 4) + i18;
        int i26 = i18;
        int i27 = i26;
        while (i26 < (i18 * 3) / 2) {
            bArr2[i19] = bArr[i26];
            bArr2[i27] = bArr[i26 + 1];
            i19++;
            i27++;
            i26 += 2;
        }
    }

    private void NV12ToNV21(int i16, int i17, byte[] bArr, byte[] bArr2) {
        if (bArr2 == null) {
            bArr2 = new byte[((i16 * i17) * 3) / 2];
        }
        int i18 = i16 * i17;
        if (i18 >= 0) {
            System.arraycopy(bArr, 0, bArr2, 0, i18);
        }
        int i19 = i18;
        while (i19 < (i18 * 3) / 2) {
            int i26 = i19 + 1;
            if (i26 % 2 == 0) {
                int i27 = i19 - 1;
                bArr2[i19] = bArr[i27];
                bArr2[i27] = bArr[i19];
            }
            i19 = i26;
        }
    }

    public static String colorFormatInt2String(int i16) {
        for (Field field : MediaCodecInfo.CodecCapabilities.class.getDeclaredFields()) {
            if (field.getName().toLowerCase().contains("COLOR_".toLowerCase())) {
                try {
                    if (field.getInt(null) == i16) {
                        return field.getName();
                    }
                    continue;
                } catch (IllegalAccessException unused) {
                    continue;
                }
            }
        }
        return "unknown colorFormat: " + i16;
    }

    private long computePresentationTime(long j16, int i16) {
        return ((j16 * 1000000) / i16) + 132;
    }

    private void convertYUV(YTImageData yTImageData, byte[] bArr) {
        cropYUV(yTImageData.imgData, yTImageData.getWidth(), yTImageData.getHeight(), mCropWidth);
        int i16 = this.colorFormat;
        if (i16 == 21) {
            NV12ToNV21(mCropWidth, yTImageData.getHeight(), this.mCroppedData, bArr);
        } else if (i16 != 39) {
            I420ToNV21(mCropWidth, yTImageData.getHeight(), this.mCroppedData, bArr);
        } else {
            byte[] bArr2 = this.mCroppedData;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        }
    }

    private void cropYUV(byte[] bArr, int i16, int i17, int i18) {
        if (this.mCroppedData == null) {
            this.mCroppedData = new byte[((i18 * i17) * 3) / 2];
        }
        int i19 = (i16 - i18) / 2;
        int i26 = (i16 * i17) + i19;
        for (int i27 = 0; i27 < i17; i27++) {
            System.arraycopy(bArr, i19, this.mCroppedData, i27 * i18, i18);
            i19 += i16;
        }
        for (int i28 = 0; i28 < i17 / 2; i28++) {
            System.arraycopy(bArr, i26, this.mCroppedData, (i18 * i17) + (i28 * i18), i18);
            i26 += i16;
        }
    }

    private ByteBuffer getInputBuffer(int i16) {
        return this.videoEncoder.getInputBuffer(i16);
    }

    private ByteBuffer getOutputBuffer(int i16) {
        return this.videoEncoder.getOutputBuffer(i16);
    }

    private void release() {
        synchronized (this.mediaMuxerSync) {
            if (this.videoEncoder != null) {
                String str = TAG;
                YtLogger.d(str, "reset media codec");
                this.videoEncoder.reset();
                YtLogger.d(str, "stop media codec");
                this.videoEncoder.stop();
                YtLogger.d(str, "Release media codec");
                this.videoEncoder.release();
                this.videoEncoder = null;
                YtLogger.d(str, "RELEASE Video CODEC");
            }
            if (this.mediaMuxer != null) {
                String str2 = TAG;
                YtLogger.d(str2, "Stop media muxer");
                this.mediaMuxer.stop();
                YtLogger.d(str2, "Release media muxer");
                this.mediaMuxer.release();
                this.mediaMuxer = null;
                this.isMediaMuxerStarted = false;
                YtLogger.d(str2, "RELEASE MUXER");
            }
            this.mediaMuxerFormat = null;
        }
    }

    private void startMediaMuxer(MediaFormat mediaFormat) {
        synchronized (this.mediaMuxerSync) {
            if (this.isMediaMuxerStarted) {
                MediaFormat mediaFormat2 = this.mediaMuxerFormat;
                if (mediaFormat2 != null && mediaFormat != null && mediaFormat2.toString().equals(mediaFormat.toString())) {
                    return;
                }
                try {
                    this.mediaMuxer.stop();
                } catch (Exception e16) {
                    YtLogger.e(TAG, "media muxer stop failed:" + Log.getStackTraceString(e16));
                }
                this.mediaMuxer.release();
                this.mediaMuxer = null;
                this.isMediaMuxerStarted = false;
                try {
                    this.mediaMuxer = new MediaMuxer(this.outputFileString, 0);
                } catch (Exception e17) {
                    YtLogger.e(TAG, "Unable to get path for " + Log.getStackTraceString(e17));
                    return;
                }
            }
            this.mediaMuxerFormat = mediaFormat;
            this.videoTrackIndex = this.mediaMuxer.addTrack(mediaFormat);
            int i16 = this.addedTrackCount + 1;
            this.addedTrackCount = i16;
            if (i16 >= 1) {
                YtLogger.d(TAG, "Media muxer is starting...");
                this.mediaMuxer.start();
                this.isMediaMuxerStarted = true;
                this.mediaMuxerSync.notifyAll();
            }
        }
    }

    public void abortEncoding() {
        this.isEncodingStarted = false;
        if (this.mOutputFile != null) {
            YtLogger.d(TAG, "Clean up record file");
            this.mOutputFile.delete();
            this.mOutputFile = null;
        }
        if (this.videoEncoder == null || this.mediaMuxer == null) {
            YtLogger.i(TAG, "Failed to abort encoding since it never started");
            return;
        }
        YtLogger.i(TAG, "Aborting encoding");
        release();
        this.mNoMoreFrames = true;
        this.vidoeEncodeQueue = new ConcurrentLinkedQueue<>();
        synchronized (this.mFrameSync) {
            CountDownLatch countDownLatch = this.mNewFrameLatch;
            if (countDownLatch != null && countDownLatch.getCount() > 0) {
                this.mNewFrameLatch.countDown();
            }
        }
    }

    public void clearCache() {
        if (this.mOutputFile != null) {
            YtLogger.d(TAG, "Clean up record file");
            this.mOutputFile.delete();
            this.mOutputFile = null;
        }
        if (this.isEncodingStarted) {
            try {
                this.videoEncoder.stop();
                this.videoEncoder.release();
            } catch (IllegalStateException e16) {
                YtLogger.e(TAG, "restart:stop video error" + Log.getStackTraceString(e16));
            }
        }
        if (this.mediaMuxer != null) {
            this.mediaMuxer = null;
        }
        this.vidoeEncodeQueue.clear();
        this.isEncodingStarted = false;
    }

    public void encode(int i16, byte[] bArr) throws MediaCodec.CryptoException, InterruptedException {
        CountDownLatch countDownLatch;
        if (this.isEncodingStarted) {
            YtLogger.d(TAG, "Encoder started");
            if (this.mNoMoreFrames && this.vidoeEncodeQueue.size() == 0) {
                return;
            }
            YTImageData yTImageDataPoll = this.vidoeEncodeQueue.poll();
            if (yTImageDataPoll == null) {
                synchronized (this.mFrameSync) {
                    countDownLatch = new CountDownLatch(1);
                    this.mNewFrameLatch = countDownLatch;
                }
                try {
                    countDownLatch.await();
                } catch (InterruptedException e16) {
                    YtLogger.e(TAG, "Queueing frame" + Log.getStackTraceString(e16));
                }
                yTImageDataPoll = this.vidoeEncodeQueue.poll();
            }
            if (yTImageDataPoll == null) {
                YtLogger.e(TAG, "encode data is Null!!: ");
                return;
            }
            convertYUV(yTImageDataPoll, bArr);
            int iDequeueInputBuffer = this.videoEncoder.dequeueInputBuffer(200000L);
            long jComputePresentationTime = computePresentationTime(this.videoGenerateIndex, i16);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                inputBuffer.put(bArr);
                this.videoEncoder.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, jComputePresentationTime, 0);
                this.videoGenerateIndex++;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.videoEncoder.dequeueOutputBuffer(bufferInfo, 200000L);
            if (iDequeueOutputBuffer == -1) {
                YtLogger.e(TAG, "No output from encoder available");
                return;
            }
            if (iDequeueOutputBuffer == -2) {
                startMediaMuxer(this.videoEncoder.getOutputFormat());
                return;
            }
            if (iDequeueOutputBuffer < 0) {
                YtLogger.e(TAG, "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                return;
            }
            if (bufferInfo.size != 0) {
                ByteBuffer outputBuffer = getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer == null) {
                    YtLogger.e(TAG, "encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                    return;
                }
                outputBuffer.position(bufferInfo.offset);
                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                YtLogger.d(TAG, "media muxer write video data outputindex " + this.videoGenerateIndex);
                synchronized (this.mediaMuxer) {
                    this.mediaMuxer.writeSampleData(this.videoTrackIndex, outputBuffer, bufferInfo);
                }
                this.videoEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
            }
        }
    }

    public MediaCodecInfo getCodecInfo() {
        return this.codecInfo;
    }

    public int getColorFormat() {
        return this.realColorFormat;
    }

    public void getMediaCodecInfos() {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (codecInfoAt.isEncoder() && (codecInfoAt.getName().contains("google") || codecInfoAt.getName().contains(Platform.ANDROID))) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase("video/avc")) {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                        HashSet hashSet = new HashSet();
                        int i17 = 0;
                        while (true) {
                            int[] iArr = capabilitiesForType.colorFormats;
                            if (i17 >= iArr.length) {
                                break;
                            }
                            int i18 = iArr[i17];
                            if (supportCodecType.contains(Integer.valueOf(i18))) {
                                hashSet.add(Integer.valueOf(i18));
                            }
                            i17++;
                        }
                        if (hashSet.size() > 0) {
                            this.selectEncode.put(codecInfoAt, hashSet);
                        }
                    }
                }
            }
        }
        supportCodecJSONArray = new JSONArray();
        for (MediaCodecInfo mediaCodecInfo : this.selectEncode.keySet()) {
            try {
                supportCodecJSONArray.put(mediaCodecInfo.getName() + ":" + Arrays.toString(this.selectEncode.get(mediaCodecInfo).toArray(new Integer[0])));
            } catch (Exception e16) {
                YtLogger.e(TAG, "supportCodecJSONArray error" + Log.getStackTraceString(e16));
            }
        }
        YtLogger.d(TAG, supportCodecJSONArray.length() + "--getMediaCodecInfos:" + supportCodecJSONArray.toString());
    }

    public String getSupportCodecJSONStr() {
        return supportCodecJSONArray.toString();
    }

    public boolean isEncodingStarted() {
        return this.isEncodingStarted;
    }

    public void queueFrame(YTImageData yTImageData) {
        if (!this.isEncodingStarted || this.videoEncoder == null || this.mediaMuxer == null) {
            return;
        }
        YtLogger.d(TAG, "Queueing frame");
        this.vidoeEncodeQueue.add(yTImageData);
        synchronized (this.mFrameSync) {
            CountDownLatch countDownLatch = this.mNewFrameLatch;
            if (countDownLatch != null && countDownLatch.getCount() > 0) {
                this.mNewFrameLatch.countDown();
            }
        }
    }

    public int selectColorFormat() {
        Map<MediaCodecInfo, Set<Integer>> map = this.selectEncode;
        if (map != null && map.size() != 0) {
            if (this.codecInfo == null) {
                Iterator<MediaCodecInfo> it = this.selectEncode.keySet().iterator();
                if (it.hasNext()) {
                    this.codecInfo = it.next();
                }
            }
            Set<Integer> set = this.selectEncode.get(this.codecInfo);
            if (set == null || set.size() == 0) {
                this.selectEncode.remove(this.codecInfo);
                Iterator<MediaCodecInfo> it5 = this.selectEncode.keySet().iterator();
                if (it5.hasNext()) {
                    MediaCodecInfo next = it5.next();
                    this.codecInfo = next;
                    set = this.selectEncode.get(next);
                }
            }
            if (set.contains(21)) {
                set.remove(21);
                YtLogger.d(TAG, "codecInfo=" + this.codecInfo.getName() + "|selectColorFormat:" + colorFormatInt2String(21));
                return 21;
            }
            Iterator<Integer> it6 = set.iterator();
            if (it6.hasNext()) {
                Integer next2 = it6.next();
                it6.remove();
                YtLogger.d(TAG, "codecInfo=" + this.codecInfo.getName() + "|selectColorFormat:" + colorFormatInt2String(next2.intValue()));
                return next2.intValue();
            }
            YtLogger.e(TAG, "selectColorFormat error");
        }
        return -1;
    }

    public void startEncoding(int i16, int i17, File file, int i18, int i19, int i26, int i27) {
        if (i16 == 480) {
            mCropWidth = com.tencent.wcdb.FileUtils.S_IRWXU;
        } else if (i16 == 720) {
            mCropWidth = 704;
        } else {
            mCropWidth = i16;
        }
        mWidth = i16;
        mHeight = i17;
        this.mOutputFile = file;
        file.delete();
        this.outputFileString = file.getCanonicalPath();
        if (this.mediaMuxer == null) {
            MediaMuxer mediaMuxer = new MediaMuxer(this.outputFileString, 0);
            this.mediaMuxer = mediaMuxer;
            mediaMuxer.setOrientationHint(this.videoRotation);
        }
        String str = TAG;
        YtLogger.d(str, "found codec: " + this.codecInfo.getName() + "|colorFormat:" + i27);
        this.realColorFormat = i27;
        this.videoEncoder = MediaCodec.createByCodecName(this.codecInfo.getName());
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", mCropWidth, mHeight);
        mediaFormatCreateVideoFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, i18);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i19);
        mediaFormatCreateVideoFormat.setInteger("color-format", i27);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i26);
        this.videoEncoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.videoEncoder.start();
        YtLogger.i(str, "Initialization complete. Starting encoder...");
        this.isEncodingStarted = true;
    }

    public void stopEncoding() {
        this.isEncodingStarted = false;
        if (this.videoEncoder == null || this.mediaMuxer == null) {
            return;
        }
        YtLogger.i(TAG, "Stopping encoding");
        this.mNoMoreFrames = true;
        synchronized (this.mFrameSync) {
            CountDownLatch countDownLatch = this.mNewFrameLatch;
            if (countDownLatch != null && countDownLatch.getCount() > 0) {
                this.mNewFrameLatch.countDown();
            }
        }
        release();
    }
}
