package c61;

import com.tencent.mm.plugin.appbrand.jsapi.s1;
import com.tencent.mm.plugin.appbrand.utils.z4;
import org.json.JSONObject;
import ph5.c1;
import rd5.t0;

/* loaded from: classes8.dex */
public final class d0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 794;
    public static final String NAME = "stopNFCDiscovery";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            return;
        }
        s1 s1Var = (s1) uc.f.a(s1.class);
        if (s1Var != null && !((z4) s1Var).a()) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13019, "fail:user is not authorized", c1.h(new oh5.l("errCode", 13019))));
            return;
        }
        d61.w wVarA = d61.w.f208347c.a(lVar);
        c0 c0Var = new c0(lVar, i16, this, wVarA);
        ((t0) t0.f344539d).B(new d61.t(wVarA, c0Var));
    }
}
