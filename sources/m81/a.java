package m81;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f303309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f303310e;

    public a(e eVar, p5 p5Var, int i16) {
        this.f303309d = p5Var;
        this.f303310e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        za zaVar;
        p5 p5Var = this.f303309d;
        if (!p5Var.isRunning() || (zaVar = p5Var.L) == null) {
            m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "requestFullscreen, invalid state", null);
            return;
        }
        nb1.k fullscreenImpl = zaVar.getFullscreenImpl();
        View wrapperView = p5Var.L.getWrapperView();
        if (fullscreenImpl == null || wrapperView == null) {
            m2.e("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "requestFullscreen, state error, FullscreenImp[%s], fullscreenWebView[%s]", fullscreenImpl, wrapperView);
            return;
        }
        int i16 = this.f303310e;
        fullscreenImpl.e(wrapperView, i16);
        m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "requestFullscreen, target orientation:%s", Integer.valueOf(i16));
    }
}
