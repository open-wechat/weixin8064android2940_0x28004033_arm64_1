package d33;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.x8;
import l23.a0;
import l23.b0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class r extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public static boolean f207801e = true;

    @Override // l23.c0
    public String f() {
        return "preloadLiteApp";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("appId", "");
        if (x8.K0(strOptString)) {
            r().invoke(h(1, "preloadLiteApp fail, appId is null"));
            return;
        }
        String strOptString2 = data.optString(WxaLiteAppInfo.KEY_PAGE, "");
        String str = data.optBoolean("onlyPreLoadBaseLib", false) ? "updateBaseLibPath" : "preloadLiteApp";
        if (f207801e) {
            f207801e = false;
            u0 u0Var = t0.f344539d;
            p pVar = new p(this, strOptString, strOptString2, str);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(pVar, 500L, false);
            u0 u0Var2 = t0.f344539d;
            q qVar = q.f207800d;
            t0 t0Var2 = (t0) u0Var2;
            t0Var2.getClass();
            t0Var2.z(qVar, 5000L, false);
        }
        r().invoke(k());
    }
}
