package tj4;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.i4;
import com.tencent.mm.plugin.appbrand.preload.IAppBrandBatchPreloadController;
import com.tencent.mm.sdk.platformtools.x8;
import gj4.j;
import gj4.y2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends jj4.a {
    @Override // gj4.q2
    public boolean a(j jVar, y2 y2Var) {
        JSONObject jSONObject = y2Var.f247559d;
        if (jSONObject == null) {
            return false;
        }
        String strPreload = ((IAppBrandBatchPreloadController) n0.c(IAppBrandBatchPreloadController.class)).preload(jSONObject, true);
        if (x8.K0(strPreload)) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":error", null);
        } else {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":" + strPreload, null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 366;
    }

    @Override // gj4.q2
    public String c() {
        return i4.NAME;
    }
}
