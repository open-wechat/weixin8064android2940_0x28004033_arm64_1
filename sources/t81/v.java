package t81;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f362336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f362337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f362338f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f362339g;

    public v(z zVar, p5 p5Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f362339g = zVar;
        this.f362336d = p5Var;
        this.f362337e = lVar;
        this.f362338f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = this.f362336d;
        if (!p5Var.isRunning() || p5Var.L == null) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "requestFullscreen, invalid state", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f362337e;
        z zVar = this.f362339g;
        zVar.f(lVar);
        nb1.k fullscreenImpl = p5Var.L.getFullscreenImpl();
        View wrapperView = p5Var.L.getWrapperView();
        if (fullscreenImpl == null || wrapperView == null) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "requestFullscreen, state error, FullscreenImp[%s], fullscreenWebView[%s]", fullscreenImpl, wrapperView);
            return;
        }
        int i16 = this.f362338f;
        fullscreenImpl.e(wrapperView, i16);
        nb1.c cVar = zVar.f362350a;
        if (cVar != null) {
            fullscreenImpl.d(cVar);
        }
        m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "requestFullscreen, target orientation:%s", Integer.valueOf(i16));
    }
}
