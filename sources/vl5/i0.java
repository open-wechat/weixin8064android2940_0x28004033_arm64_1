package vl5;

/* loaded from: classes14.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final i0[] f384503a;

    /* renamed from: b, reason: collision with root package name */
    public final int f384504b;

    /* renamed from: c, reason: collision with root package name */
    public final int f384505c;

    public i0() {
        this.f384503a = new i0[256];
        this.f384504b = 0;
        this.f384505c = 0;
    }

    public i0(int i16, int i17) {
        this.f384503a = null;
        this.f384504b = i16;
        int i18 = i17 & 7;
        this.f384505c = i18 == 0 ? 8 : i18;
    }
}
