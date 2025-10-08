package af;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class b implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d */
    public final /* synthetic */ c f2769d;

    public b(c cVar) {
        this.f2769d = cVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        c cVar = this.f2769d;
        WeakReference weakReference = cVar.f2777c;
        if (weakReference == null) {
            m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "onDestroy, mPageViewRef is null", null);
            return;
        }
        p5 p5Var = (p5) weakReference.get();
        if (p5Var == null) {
            m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "onDestroy, thePageView is null", null);
            return;
        }
        Activity activityL0 = p5Var.L0();
        if (activityL0 == null) {
            m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "onDestroy, null == activity", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.platform.window.activity.e0 e0VarB = com.tencent.mm.plugin.appbrand.platform.window.activity.e0.b(activityL0);
        com.tencent.mm.plugin.appbrand.platform.window.activity.f0 orientationObserver = cVar.f2781g;
        kotlin.jvm.internal.o.g(orientationObserver, "orientationObserver");
        ((CopyOnWriteArrayList) e0VarB.f82490f).remove(orientationObserver);
        p5Var.n(cVar.f2782h);
    }
}
