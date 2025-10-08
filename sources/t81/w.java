package t81;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f362342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f362343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f362344f;

    public w(z zVar, p5 p5Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f362344f = zVar;
        this.f362342d = p5Var;
        this.f362343e = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        za zaVar;
        p5 p5Var = this.f362342d;
        if (!p5Var.isRunning() || (zaVar = p5Var.L) == null) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "exitFullscreen, invalid state", null);
            return;
        }
        nb1.k fullscreenImpl = zaVar.getFullscreenImpl();
        if (fullscreenImpl == null) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "exitFullscreen, state error", null);
            return;
        }
        this.f362344f.g(this.f362343e);
        fullscreenImpl.g();
        m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "exitFullscreen", null);
    }
}
