package com.tencent.maas.camstudio;

/* loaded from: classes6.dex */
public class MJRecordingResultTraits {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29426a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29427b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29428c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29429d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29430e;

    public MJRecordingResultTraits() {
        this.f29426a = false;
        this.f29427b = false;
        this.f29428c = false;
        this.f29429d = 0;
        this.f29430e = 0;
    }

    public String toString() {
        return "MJRecordingResultTraits{hasFaceSticker=" + this.f29426a + ", hasOverlaySticker=" + this.f29427b + ", has3DLayer=" + this.f29428c + ", faceTimePercentage=" + this.f29429d + ", likelyDefective=" + this.f29430e + '}';
    }

    public MJRecordingResultTraits(boolean z16, boolean z17, boolean z18, int i16, int i17) {
        this.f29426a = z16;
        this.f29427b = z17;
        this.f29428c = z18;
        this.f29429d = i16;
        this.f29430e = i17;
    }
}
