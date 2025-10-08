package org.webrtc;

import org.webrtc.EncodedImage;

/* loaded from: classes13.dex */
public interface VideoEncoder {

    public static class BitrateAllocation {
        public final int[][] bitratesBbs;

        public BitrateAllocation(int[][] iArr) {
            this.bitratesBbs = iArr;
        }

        public int getSum() {
            int i16 = 0;
            for (int[] iArr : this.bitratesBbs) {
                for (int i17 : iArr) {
                    i16 += i17;
                }
            }
            return i16;
        }
    }

    public interface Callback {
        void onEncodedFrame(EncodedImage encodedImage, CodecSpecificInfo codecSpecificInfo);
    }

    /* loaded from: classes6.dex */
    public static class Capabilities {
        public final boolean lossNotification;

        public Capabilities(boolean z16) {
            this.lossNotification = z16;
        }
    }

    public static class CodecSpecificInfo {
    }

    public static class CodecSpecificInfoAV1 extends CodecSpecificInfo {
    }

    public static class CodecSpecificInfoH264 extends CodecSpecificInfo {
    }

    public static class CodecSpecificInfoVP8 extends CodecSpecificInfo {
    }

    public static class CodecSpecificInfoVP9 extends CodecSpecificInfo {
    }

    /* loaded from: classes6.dex */
    public static class EncodeInfo {
        public final EncodedImage.FrameType[] frameTypes;

        public EncodeInfo(EncodedImage.FrameType[] frameTypeArr) {
            this.frameTypes = frameTypeArr;
        }
    }

    public static class RateControlParameters {
        public final BitrateAllocation bitrate;
        public final double framerateFps;

        public RateControlParameters(BitrateAllocation bitrateAllocation, double d16) {
            this.bitrate = bitrateAllocation;
            this.framerateFps = d16;
        }
    }

    /* loaded from: classes6.dex */
    public static class ResolutionBitrateLimits {
        public final int frameSizePixels;
        public final int maxBitrateBps;
        public final int minBitrateBps;
        public final int minStartBitrateBps;

        public ResolutionBitrateLimits(int i16, int i17, int i18, int i19) {
            this.frameSizePixels = i16;
            this.minStartBitrateBps = i17;
            this.minBitrateBps = i18;
            this.maxBitrateBps = i19;
        }

        public int getFrameSizePixels() {
            return this.frameSizePixels;
        }

        public int getMaxBitrateBps() {
            return this.maxBitrateBps;
        }

        public int getMinBitrateBps() {
            return this.minBitrateBps;
        }

        public int getMinStartBitrateBps() {
            return this.minStartBitrateBps;
        }
    }

    public static class Settings {
        public final boolean automaticResizeOn;
        public final Capabilities capabilities;
        public final int height;
        public final int maxFramerate;
        public final int numberOfCores;
        public final int numberOfSimulcastStreams;
        public final int startBitrate;
        public final int width;

        @Deprecated
        public Settings(int i16, int i17, int i18, int i19, int i26, int i27, boolean z16) {
            this(i16, i17, i18, i19, i26, i27, z16, new Capabilities(false));
        }

        public Settings(int i16, int i17, int i18, int i19, int i26, int i27, boolean z16, Capabilities capabilities) {
            this.numberOfCores = i16;
            this.width = i17;
            this.height = i18;
            this.startBitrate = i19;
            this.maxFramerate = i26;
            this.numberOfSimulcastStreams = i27;
            this.automaticResizeOn = z16;
            this.capabilities = capabilities;
        }
    }

    default long createNativeVideoEncoder() {
        return 0L;
    }

    VideoCodecStatus encode(VideoFrame videoFrame, EncodeInfo encodeInfo);

    String getImplementationName();

    default ResolutionBitrateLimits[] getResolutionBitrateLimits() {
        return new ResolutionBitrateLimits[0];
    }

    ScalingSettings getScalingSettings();

    VideoCodecStatus initEncode(Settings settings, Callback callback);

    default boolean isHardwareEncoder() {
        return true;
    }

    VideoCodecStatus release();

    VideoCodecStatus setRateAllocation(BitrateAllocation bitrateAllocation, int i16);

    default VideoCodecStatus setRates(RateControlParameters rateControlParameters) {
        return setRateAllocation(rateControlParameters.bitrate, (int) Math.ceil(rateControlParameters.framerateFps));
    }

    public static class ScalingSettings {
        public static final ScalingSettings OFF = new ScalingSettings();
        public final Integer high;
        public final Integer low;

        /* renamed from: on */
        public final boolean f321749on;

        public ScalingSettings(int i16, int i17) {
            this.f321749on = true;
            this.low = Integer.valueOf(i16);
            this.high = Integer.valueOf(i17);
        }

        public String toString() {
            if (!this.f321749on) {
                return "OFF";
            }
            return "[ " + this.low + ", " + this.high + " ]";
        }

        private ScalingSettings() {
            this.f321749on = false;
            this.low = null;
            this.high = null;
        }

        @Deprecated
        public ScalingSettings(boolean z16) {
            this.f321749on = z16;
            this.low = null;
            this.high = null;
        }

        @Deprecated
        public ScalingSettings(boolean z16, int i16, int i17) {
            this.f321749on = z16;
            this.low = Integer.valueOf(i16);
            this.high = Integer.valueOf(i17);
        }
    }
}
