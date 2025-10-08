package j81;

import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import java.lang.ref.WeakReference;
import p41.a0;

/* loaded from: classes8.dex */
public class b extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f278506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f278507e;

    public b(g gVar, WeakReference weakReference, t tVar) {
        this.f278506d = weakReference;
        this.f278507e = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        a0 a0Var;
        t tVar = this.f278507e;
        WeakReference weakReference = this.f278506d;
        if (weakReference != null && (a0Var = (a0) weakReference.get()) != null) {
            tVar.l(a0Var);
            tVar.r(a0Var);
            tVar.n(a0Var);
            p41.b.f324142a.b(a0Var.getCameraId(), true);
        }
        x0.e(tVar.getAppId(), this);
    }
}
