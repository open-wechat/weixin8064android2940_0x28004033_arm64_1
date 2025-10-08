package m81;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f303311d;

    public b(e eVar, p5 p5Var) {
        this.f303311d = p5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        za zaVar;
        p5 p5Var = this.f303311d;
        if (!p5Var.isRunning() || (zaVar = p5Var.L) == null) {
            m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "exitFullscreen, invalid state", null);
            return;
        }
        nb1.k fullscreenImpl = zaVar.getFullscreenImpl();
        if (fullscreenImpl == null) {
            m2.e("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "exitFullscreen, state error", null);
        } else {
            fullscreenImpl.g();
            m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "exitFullscreen", null);
        }
    }
}
