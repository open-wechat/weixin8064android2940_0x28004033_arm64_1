package df;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f210893d;

    public q(b bVar) {
        this.f210893d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f210893d;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = bVar.f210837p.l();
        p5 p5VarL0 = lVarL instanceof p5 ? (p5) lVarL : lVarL instanceof t8 ? ((t8) lVarL).l0() : null;
        if (p5VarL0 != null) {
            AppBrandRuntime runtime = p5VarL0.getRuntime();
            m2.j(bVar.w(), "requestAppEnterBackground close runtime", null);
            runtime.n();
        }
    }
}
