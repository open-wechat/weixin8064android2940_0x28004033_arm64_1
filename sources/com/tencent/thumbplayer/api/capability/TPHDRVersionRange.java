package com.tencent.thumbplayer.api.capability;

/* loaded from: classes13.dex */
public class TPHDRVersionRange {
    public int lowerboundAndroidAPILevel;
    public int lowerboundPatchVersion;
    public int lowerboundSystemVersion;
    public int upperboundAndroidAPILevel;
    public int upperboundPatchVersion;
    public int upperboundSystemVersion;

    public TPHDRVersionRange(int i16, int i17, int i18, int i19) {
        this.upperboundSystemVersion = i16;
        this.lowerboundSystemVersion = i17;
        this.upperboundPatchVersion = i18;
        this.lowerboundPatchVersion = i19;
    }

    public TPHDRVersionRange(int i16, int i17) {
        this.upperboundAndroidAPILevel = i16;
        this.lowerboundAndroidAPILevel = i17;
    }
}
