package bf1;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import t81.z;

/* loaded from: classes8.dex */
public final class a extends z {

    /* renamed from: f */
    public final String f15017f = "MicroMsg.SameLayer.AppBrandVideoCustomHandlerWC";

    @Override // t81.z
    public w81.a a() {
        return new b();
    }

    @Override // t81.z
    public boolean c(m71.e eVar) {
        return !this.f362352c.b(eVar);
    }

    @Override // t81.z
    public void f(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        h7 h7VarL0 = null;
        m2.j(this.f15017f, "triggerAppFullScreenIfNeed", null);
        if (lVar instanceof h7) {
            h7VarL0 = (h7) lVar;
        } else if (lVar instanceof c0) {
            h7VarL0 = ((c0) lVar).l0();
        }
        if (h7VarL0 != null && h7VarL0.T1().t0()) {
            h7VarL0.T1().f79175w2.f85931g = true;
        }
    }

    @Override // t81.z
    public void g(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        h7 h7VarL0 = null;
        m2.j(this.f15017f, "triggerAppHalfScreenIfNeed", null);
        if (lVar instanceof h7) {
            h7VarL0 = (h7) lVar;
        } else if (lVar instanceof c0) {
            h7VarL0 = ((c0) lVar).l0();
        }
        if (h7VarL0 == null || !h7VarL0.T1().t0() || h7VarL0.T1().a0().D1.P) {
            return;
        }
        h7VarL0.T1().f79175w2.f85931g = false;
    }
}
