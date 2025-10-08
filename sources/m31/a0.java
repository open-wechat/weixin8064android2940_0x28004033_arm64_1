package m31;

import android.view.SurfaceHolder;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f302120d;

    /* renamed from: e */
    public final /* synthetic */ int f302121e;

    /* renamed from: f */
    public final /* synthetic */ SurfaceHolder f302122f;

    /* renamed from: g */
    public final /* synthetic */ int f302123g;

    /* renamed from: h */
    public final /* synthetic */ o f302124h;

    /* renamed from: i */
    public final /* synthetic */ f0 f302125i;

    public a0(f0 f0Var, int i16, int i17, SurfaceHolder surfaceHolder, int i18, o oVar) {
        this.f302125i = f0Var;
        this.f302120d = i16;
        this.f302121e = i17;
        this.f302122f = surfaceHolder;
        this.f302123g = i18;
        this.f302124h = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f302125i;
        pm0.c cVar = f0Var.f302148i;
        int i16 = this.f302121e;
        int i17 = this.f302120d;
        if (cVar != null) {
            cVar.t(i17, i16);
            f0Var.f302148i.u(i17, i16);
        }
        f0Var.f302150n.getAndSet(true);
        f0Var.getClass();
        f0Var.f302143d.f(this.f302122f, this.f302123g, i17, i16);
        f0Var.f302143d.b(this.f302124h);
    }
}
