package com.tencent.thumbplayer.api.capability;

/* loaded from: classes11.dex */
public class TPACodecCapabilityForGet {
    private int maxBitrate;
    private int maxChannels;
    private int maxLevel;
    private int maxProfile;
    private int maxSamplerate;

    public TPACodecCapabilityForGet(int i16, int i17, int i18, int i19, int i26) {
        this.maxSamplerate = i16;
        this.maxChannels = i17;
        this.maxBitrate = i18;
        this.maxProfile = i19;
        this.maxLevel = i26;
    }

    public int getMaxBitrate() {
        return this.maxBitrate;
    }

    public int getMaxChannels() {
        return this.maxChannels;
    }

    public int getMaxLevel() {
        return this.maxLevel;
    }

    public int getMaxProfile() {
        return this.maxProfile;
    }

    public int getMaxSamplerate() {
        return this.maxSamplerate;
    }
}
