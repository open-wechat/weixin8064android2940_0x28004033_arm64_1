package com.tencent.thumbplayer.api.capability;

/* loaded from: classes13.dex */
public class TPVCodecCapabilityForSet {
    private int level;
    private int lowerboundHeight;
    private int lowerboundWidth;
    private int profile;
    private int upperboundHeight;
    private int upperboundWidth;

    public TPVCodecCapabilityForSet(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.upperboundWidth = i16;
        this.upperboundHeight = i17;
        this.lowerboundWidth = i18;
        this.lowerboundHeight = i19;
        this.profile = i26;
        this.level = i27;
    }

    public int getLevel() {
        return this.level;
    }

    public int getLowerboundHeight() {
        return this.lowerboundHeight;
    }

    public int getLowerboundWidth() {
        return this.lowerboundWidth;
    }

    public int getProfile() {
        return this.profile;
    }

    public int getUpperboundHeight() {
        return this.upperboundHeight;
    }

    public int getUpperboundWidth() {
        return this.upperboundWidth;
    }

    public TPVCodecCapabilityForSet(int i16, int i17) {
        this.upperboundWidth = i16;
        this.upperboundHeight = i17;
        this.lowerboundWidth = 0;
        this.lowerboundHeight = 0;
        this.profile = -1;
        this.level = -1;
    }

    public TPVCodecCapabilityForSet(int i16, int i17, int i18) {
        this.upperboundWidth = i16;
        this.upperboundHeight = i17;
        this.profile = i18;
        this.lowerboundWidth = 0;
        this.lowerboundHeight = 0;
        this.level = -1;
    }
}
