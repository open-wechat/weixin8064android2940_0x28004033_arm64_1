package p81;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.sdk.platformtools.m2;
import ff.i0;

/* loaded from: classes8.dex */
public class a extends v0 {

    /* renamed from: d */
    public final /* synthetic */ String f325744d;

    /* renamed from: e */
    public final /* synthetic */ i0 f325745e;

    /* renamed from: f */
    public final /* synthetic */ ze.f f325746f;

    /* renamed from: g */
    public final /* synthetic */ h f325747g;

    public a(h hVar, String str, i0 i0Var, ze.f fVar) {
        this.f325747g = hVar;
        this.f325744d = str;
        this.f325745e = i0Var;
        this.f325746f = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        super.e(w0Var);
        h hVar = this.f325747g;
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "onPause mIsVoip:%b isVoipPageBackgroundRuntimeForegroundState:%b", Boolean.valueOf(hVar.f325764c), Boolean.valueOf(hVar.f325765d));
        if (hVar.f325764c && hVar.f325765d) {
            i0 i0Var = this.f325745e;
            if (i0Var.f228509i == null) {
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "onPause livePusherPluginHandler.getAdapter() null", null);
            } else {
                if (h()) {
                    return;
                }
                i0Var.f228509i.e(false);
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "onPause enterBackground", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void f() {
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "pushBegin, onReconnected", null);
        super.f();
        if (this.f325747g.f325766e) {
            b41.e.f11854e.T(b41.d.f11851h, true, this.f325744d);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        super.g();
        h hVar = this.f325747g;
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "onResume mIsVoip:%b isVoipPageBackgroundRuntimeForegroundState:%b", Boolean.valueOf(hVar.f325764c), Boolean.valueOf(hVar.f325765d));
        if (hVar.f325764c && hVar.f325765d) {
            i0 i0Var = this.f325745e;
            if (i0Var.f228509i == null) {
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "onResume livePusherPluginHandler.getAdapter() null", null);
            } else {
                if (h()) {
                    return;
                }
                i0Var.f228509i.j();
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "onPause enterForeground", null);
            }
        }
    }

    public final boolean h() throws Throwable {
        h hVar;
        AppBrandRuntime appBrandRuntime;
        ze.f fVar = this.f325746f;
        if (fVar == null || fVar.l() == null || (appBrandRuntime = (hVar = this.f325747g).f325767f) == null || appBrandRuntime.d0() == null || hVar.f325767f.d0().getCurrentPage() == null || hVar.f325767f.d0().getCurrentPage().getCurrentPageView() == null) {
            m2.s("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "isLivePusherPageTheCurrentPage sth npe", null);
            return true;
        }
        int componentId = fVar.l().getComponentId();
        int iM0 = hVar.f325767f.d0().getCurrentPage().getCurrentPageView().M0();
        boolean z16 = componentId == iM0;
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "isLivePusherPageTheCurrentPage livePusherPageId:%d, livePusherPageId:%d", Integer.valueOf(componentId), Integer.valueOf(iM0));
        return z16;
    }
}
