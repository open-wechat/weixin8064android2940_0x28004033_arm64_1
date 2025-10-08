package gu;

/* loaded from: classes7.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f256004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f256005f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f256006g;

    public q0(String str, int i16, int i17, String str2) {
        this.f256003d = str;
        this.f256004e = i16;
        this.f256005f = i17;
        this.f256006g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((g2) ((iu.j) bv4.n0.c(iu.j.class))).sa()) {
            r0.f256019a.c(this.f256003d, this.f256004e, this.f256005f, this.f256006g);
        }
    }
}
