package t81;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f362283d;

    public c0(b0 b0Var) {
        this.f362283d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL;
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar = this.f362283d.f362273b;
        if (bVar == null || (lVarL = bVar.l()) == null) {
            return;
        }
        Activity activityP0 = lVarL instanceof t8 ? ((t8) lVarL).p0() : ((lVarL instanceof p5) && (lVarL.getContext() instanceof Activity)) ? (Activity) lVarL.getContext() : null;
        if (activityP0 != null) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "startKeepScreenOn", null);
            try {
                activityP0.getWindow().addFlags(128);
            } catch (Exception e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "startKeepScreenOn exception", e16);
            }
        }
    }
}
