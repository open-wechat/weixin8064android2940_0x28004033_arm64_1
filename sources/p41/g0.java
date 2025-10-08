package p41;

import com.tencent.mm.plugin.appbrand.x0;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f324149d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f324150e;

    public g0(k0 k0Var, WeakReference weakReference, WeakReference weakReference2) {
        this.f324149d = weakReference;
        this.f324150e = weakReference2;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        a0 a0Var = (a0) this.f324149d.get();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = (com.tencent.mm.plugin.appbrand.jsapi.t) this.f324150e.get();
        if (a0Var == null || tVar == null) {
            return;
        }
        tVar.l(a0Var);
        tVar.r(a0Var);
        tVar.n(a0Var);
        b.f324142a.b(a0Var.getCameraId(), true);
        x0.e(tVar.getAppId(), this);
    }
}
