package kc1;

import cb1.j0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;
import rd1.b0;

/* loaded from: classes8.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f288357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f288358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f288359f;

    public s(t8 t8Var, u uVar, int i16) {
        this.f288357d = t8Var;
        this.f288358e = uVar;
        this.f288359f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t8 t8Var = this.f288357d;
        AppBrandRuntime runtime = t8Var.getRuntime();
        cb1.v vVar = runtime != null ? runtime.f70493y : null;
        u uVar = this.f288358e;
        if (uVar.f288363g == null) {
            uVar.f288363g = new q(t8Var, vVar);
            if (vVar != null) {
                AppBrandTranslateLayout appBrandTranslateLayoutE = vVar.e();
                rd1.z zVar = uVar.f288363g;
                kotlin.jvm.internal.o.d(zVar);
                appBrandTranslateLayoutE.setOnHideCallback(zVar);
            }
        }
        if (uVar.f288364h == null) {
            uVar.f288364h = new r(vVar, t8Var);
            if (vVar != null) {
                AppBrandTranslateLayout appBrandTranslateLayoutE2 = vVar.e();
                b0 b0Var = uVar.f288364h;
                kotlin.jvm.internal.o.d(b0Var);
                appBrandTranslateLayoutE2.setOnTranslateRectCallback(b0Var);
            }
        }
        AppBrandRuntime runtime2 = t8Var.getRuntime();
        kotlin.jvm.internal.o.f(runtime2, "getRuntime(...)");
        runtime2.f70493y.f21687e.c(new j0(2, this.f288359f, 3, 0L, -1, 0L, null, 0, 0L, null, 1000, null));
    }
}
