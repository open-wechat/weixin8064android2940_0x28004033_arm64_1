package i51;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.menu.s;
import com.tencent.mm.plugin.appbrand.service.c0;
import org.json.JSONObject;
import qw2.r1;
import qw2.v0;

/* loaded from: classes8.dex */
public class c extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1030;
    public static final String NAME = "exitGameLive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        r1 r1Var = (r1) n0.c(r1.class);
        String appId = c0Var.getAppId();
        int i17 = c0Var.I0().a0().f72851g;
        Context f139119d = c0Var.getF139119d();
        s[] sVarArr = s.f81025d;
        ((v0) r1Var).da(appId, i17, f139119d, 3, new b(this, c0Var, i16));
    }
}
