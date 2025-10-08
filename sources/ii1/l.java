package ii1;

import android.animation.ValueAnimator;
import rd5.t0;
import rd5.u0;

/* loaded from: classes13.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f270221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f270222f;

    public l(z zVar, boolean z16, ValueAnimator valueAnimator) {
        this.f270220d = zVar;
        this.f270221e = z16;
        this.f270222f = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f270220d;
        boolean z16 = z.B;
        zVar.t(1.0f, false);
        u0 u0Var = t0.f344539d;
        k kVar = new k(this.f270220d, this.f270221e, this.f270222f);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(kVar, 50L, false);
    }
}
