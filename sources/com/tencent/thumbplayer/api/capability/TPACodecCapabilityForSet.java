package com.tencent.thumbplayer.api.capability;

/* loaded from: classes13.dex */
public class TPACodecCapabilityForSet {
    private int level;
    private int lowerboundBitrate;
    private int lowerboundChannels;
    private int lowerboundSamplerate;
    private int profile;
    private int upperboundBitrate;
    private int upperboundChannels;
    private int upperboundSamplerate;

    public TPACodecCapabilityForSet(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.upperboundSamplerate = i16;
        this.upperboundChannels = i17;
        this.upperboundBitrate = i18;
        this.lowerboundSamplerate = i19;
        this.lowerboundChannels = i26;
        this.lowerboundBitrate = i27;
        this.profile = i28;
        this.level = i29;
    }

    public int getLevelForSet() {
        return this.level;
    }

    public int getLowerboundBitrate() {
        return this.lowerboundBitrate;
    }

    public int getLowerboundChannels() {
        return this.lowerboundChannels;
    }

    public int getLowerboundSamplerate() {
        return this.lowerboundSamplerate;
    }

    public int getProfileForSet() {
        return this.profile;
    }

    public int getUpperboundBitrate() {
        return this.upperboundBitrate;
    }

    public int getUpperboundChannels() {
        return this.upperboundChannels;
    }

    public int getUpperboundSamplerate() {
        return this.upperboundSamplerate;
    }

    public TPACodecCapabilityForSet(int i16, int i17, int i18) {
        this.upperboundSamplerate = i16;
        this.upperboundChannels = i17;
        this.upperboundBitrate = i18;
        this.lowerboundSamplerate = 0;
        this.lowerboundChannels = 0;
        this.lowerboundBitrate = 0;
        this.profile = 0;
        this.level = 0;
    }
}
