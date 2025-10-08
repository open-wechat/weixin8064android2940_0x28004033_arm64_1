package org.webrtc;

/* loaded from: classes13.dex */
public interface VideoDecoder {

    public interface Callback {
        void onDecodedFrame(VideoFrame videoFrame, Integer num, Integer num2);
    }

    public static class DecodeInfo {
        public final boolean isMissingFrames;
        public final long renderTimeMs;

        public DecodeInfo(boolean z16, long j16) {
            this.isMissingFrames = z16;
            this.renderTimeMs = j16;
        }
    }

    public static class Settings {
        public final int height;
        public final int numberOfCores;
        public final int width;

        public Settings(int i16, int i17, int i18) {
            this.numberOfCores = i16;
            this.width = i17;
            this.height = i18;
        }
    }

    default long createNativeVideoDecoder() {
        return 0L;
    }

    VideoCodecStatus decode(EncodedImage encodedImage, DecodeInfo decodeInfo);

    String getImplementationName();

    VideoCodecStatus initDecode(Settings settings, Callback callback);

    VideoCodecStatus release();
}
