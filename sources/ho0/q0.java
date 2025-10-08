package ho0;

import np0.h2;

/* loaded from: classes6.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f263583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float[] f263584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f263585f;

    public q0(r0 r0Var, float[] fArr, float f16) {
        this.f263583d = r0Var;
        this.f263584e = fArr;
        this.f263585f = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p0 p0Var = this.f263583d.f263587a;
        ((h2) p0Var).a(this.f263584e, this.f263585f);
    }
}
