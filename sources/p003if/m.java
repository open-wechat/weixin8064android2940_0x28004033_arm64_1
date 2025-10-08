package p003if;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269705d;

    public m(f fVar) {
        this.f269705d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269705d;
        l lVarL = fVar.f269659s.l();
        p5 p5VarL0 = lVarL instanceof p5 ? (p5) lVarL : lVarL instanceof t8 ? ((t8) lVarL).l0() : null;
        if (p5VarL0 != null) {
            AppBrandRuntime runtime = p5VarL0.getRuntime();
            m2.j(fVar.B(), "requestAppEnterBackground close runtime", null);
            runtime.n();
        }
    }
}
