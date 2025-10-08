package com.tencent.mm.hardcoder;

/* loaded from: classes11.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f64272a;

    /* renamed from: b, reason: collision with root package name */
    public final long f64273b;

    /* renamed from: c, reason: collision with root package name */
    public final int f64274c;

    /* renamed from: d, reason: collision with root package name */
    public final int f64275d;

    /* renamed from: e, reason: collision with root package name */
    public final int f64276e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f64277f;

    public k(int i16, long j16, int i17, int i18, int i19, int[] iArr) {
        this.f64272a = i16;
        this.f64273b = j16;
        this.f64274c = i17;
        this.f64275d = i18;
        this.f64276e = i19;
        this.f64277f = (int[]) iArr.clone();
    }

    public String toString() {
        return "[RequestStatus, scene:" + this.f64272a + ", action:" + this.f64273b + ", cpulevel:" + this.f64274c + ", gpulevel:" + this.f64275d + ", iolevel:" + this.f64276e + ", bindtids size:" + this.f64277f.length + "]";
    }
}
