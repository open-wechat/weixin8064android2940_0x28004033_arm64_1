package ve1;

import bv4.n0;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.m9;
import com.tencent.mm.plugin.appbrand.report.quality.m0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.plugin.appbrand.v8_snapshot.d1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fk.c3;
import h21.o0;
import java.lang.ref.WeakReference;
import rd5.t0;

/* loaded from: classes8.dex */
public abstract class s extends c {
    public static final void n(s sVar, com.tencent.mm.plugin.appbrand.jsapi.m mVar, Runnable runnable) {
        sVar.getClass();
        m0 m0Var = m0.PreloadOnProcessCreated;
        x xVar = mVar instanceof x ? (x) mVar : null;
        if (m0Var != (xVar != null ? xVar.M : null)) {
            ((t0) t0.f344539d).q(runnable, "MicroMsg.V8WorkerManagerWC");
        }
    }

    @Override // fk.l3
    public c0 d(int i16, WeakReference weakReference) {
        m9[] m9VarArr = m9.f80801d;
        return i16 == 0 ? new o(this, weakReference) : new c3(this, weakReference);
    }

    @Override // fk.l3
    public IJSRuntime$Config j(com.tencent.mm.plugin.appbrand.jsapi.m component) {
        kotlin.jvm.internal.o.g(component, "component");
        IJSRuntime$Config iJSRuntime$ConfigJ = super.j(component);
        d1 d1Var = (d1) n0.c(d1.class);
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoM4 = d1Var != null ? d1Var.M4() : null;
        iJSRuntime$ConfigJ.f51306q = new r(wxaPkgV8SnapshotInfoM4, this, component);
        if (wxaPkgV8SnapshotInfoM4 == null) {
            return iJSRuntime$ConfigJ;
        }
        m2.j("MicroMsg.V8WorkerManagerWC", "setupJSRuntimeConfig, use nodeOnly snapshot", null);
        iJSRuntime$ConfigJ.f51291b = wxaPkgV8SnapshotInfoM4.f85421i;
        iJSRuntime$ConfigJ.f51292c = true;
        iJSRuntime$ConfigJ.f51294e = wxaPkgV8SnapshotInfoM4.c();
        return iJSRuntime$ConfigJ;
    }

    @Override // fk.l3
    public int k() {
        m9[] m9VarArr = m9.f80801d;
        return 1;
    }

    @Override // ve1.c
    public String m(com.tencent.mm.plugin.appbrand.jsapi.m component) {
        o0 o0VarI0;
        WxaPkgWrappingInfo wxaPkgWrappingInfo;
        kotlin.jvm.internal.o.g(component, "component");
        if (!(component instanceof t8)) {
            return "";
        }
        AppBrandRuntime runtime = ((t8) component).getRuntime();
        String str = (runtime == null || (o0VarI0 = runtime.i0()) == null || (wxaPkgWrappingInfo = o0VarI0.f258277r) == null) ? null : wxaPkgWrappingInfo.f71012md5;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }
}
