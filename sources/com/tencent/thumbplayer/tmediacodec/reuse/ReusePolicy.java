package com.tencent.thumbplayer.tmediacodec.reuse;

/* loaded from: classes12.dex */
public final class ReusePolicy {
    public static final ReusePolicy DEFAULT = new ReusePolicy(1920, 1920);
    public static final int DEFAULT_INIT_HEIGHT = 1920;
    public static final int DEFAULT_INIT_WIDTH = 1920;
    public int initHeight;
    public int initWidth;
    public boolean reConfigByRealFormat = true;
    public EraseType eraseType = EraseType.First;

    public enum EraseType {
        First,
        SAME
    }

    public ReusePolicy(int i16, int i17) {
        this.initWidth = i16;
        this.initHeight = i17;
    }

    public String toString() {
        return "[initWidth:" + this.initWidth + ", initHeight:" + this.initHeight + ", reConfigByRealFormat:" + this.reConfigByRealFormat + ']';
    }
}
