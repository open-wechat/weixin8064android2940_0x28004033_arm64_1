package t81;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f362285d;

    public d0(b0 b0Var) {
        this.f362285d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL;
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar = this.f362285d.f362273b;
        if (bVar == null || (lVarL = bVar.l()) == null) {
            return;
        }
        Activity activityP0 = lVarL instanceof t8 ? ((t8) lVarL).p0() : ((lVarL instanceof p5) && (lVarL.getF139119d() instanceof Activity)) ? (Activity) lVarL.getF139119d() : null;
        if (activityP0 != null) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "stopKeepScreenOn", null);
            try {
                activityP0.getWindow().clearFlags(128);
            } catch (Exception e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "stopKeepScreenOn exception", e16);
            }
        }
    }
}
