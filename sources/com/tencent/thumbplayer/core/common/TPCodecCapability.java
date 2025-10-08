package com.tencent.thumbplayer.core.common;

import java.io.Serializable;

/* loaded from: classes13.dex */
public interface TPCodecCapability {
    public static final int DEFAULT_FRAMERATE = 30;
    public static final int DEFAULT_INVALID_PARAMETER = -1;

    public static class TPACodecPropertyRange implements Serializable {
        public int level;
        public int lowerboundBitRate;
        public int lowerboundChannels;
        public int lowerboundSampleRate;
        public int profile;
        public int upperboundBitRate;
        public int upperboundChannels;
        public int upperboundSampleRate;

        public void set(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
            this.upperboundSampleRate = i16;
            this.upperboundChannels = i17;
            this.upperboundBitRate = i18;
            this.lowerboundSampleRate = i19;
            this.lowerboundChannels = i26;
            this.lowerboundBitRate = i27;
            this.profile = i28;
            this.level = i29;
        }
    }

    public static class TPVCodecPropertyRange implements Serializable {
        public int level;
        public int lowerboundHeight;
        public int lowerboundWidth;
        public int profile;
        public int upperboundHeight;
        public int upperboundWidth;

        public void set(int i16, int i17, int i18, int i19, int i26, int i27) {
            this.upperboundWidth = i16;
            this.upperboundHeight = i17;
            this.lowerboundWidth = i18;
            this.lowerboundHeight = i19;
            this.profile = i26;
            this.level = i27;
        }
    }

    public static class TPHdrSupportVersionRange implements Serializable {
        public int lowerboundAndroidAPILevel;
        public int lowerboundPatchVersion;
        public int lowerboundSystemVersion;
        public int upperboundAndroidAPILevel;
        public int upperboundPatchVersion;
        public int upperboundSystemVersion;

        public TPHdrSupportVersionRange(int i16, int i17, int i18, int i19) {
            this.upperboundSystemVersion = i16;
            this.lowerboundSystemVersion = i17;
            this.upperboundPatchVersion = i18;
            this.lowerboundPatchVersion = i19;
        }

        public TPHdrSupportVersionRange(int i16, int i17) {
            this.upperboundAndroidAPILevel = i16;
            this.lowerboundAndroidAPILevel = i17;
        }
    }

    public static class TPCodecMaxCapability implements Serializable {
        public int maxBitRate;
        public int maxChannels;
        public int maxFramerateFormaxLumaSamples;
        public int maxLevel;
        public int maxLumaSamples;
        public int maxProfile;
        public int maxSampleRate;

        @Deprecated
        public TPCodecMaxCapability(int i16, int i17, int i18) {
            this.maxLumaSamples = i16;
            this.maxProfile = i17;
            this.maxLevel = i18;
            this.maxFramerateFormaxLumaSamples = 30;
            this.maxBitRate = -1;
            this.maxSampleRate = -1;
            this.maxChannels = -1;
        }

        public TPCodecMaxCapability(int i16, int i17, int i18, int i19) {
            this.maxLumaSamples = i16;
            this.maxProfile = i17;
            this.maxLevel = i18;
            this.maxFramerateFormaxLumaSamples = i19;
            this.maxBitRate = -1;
            this.maxSampleRate = -1;
            this.maxChannels = -1;
        }

        public TPCodecMaxCapability(int i16, int i17, int i18, int i19, int i26) {
            this.maxProfile = i16;
            this.maxLevel = i17;
            this.maxBitRate = i19;
            this.maxSampleRate = i18;
            this.maxChannels = i26;
            this.maxLumaSamples = -1;
            this.maxFramerateFormaxLumaSamples = -1;
        }
    }
}
