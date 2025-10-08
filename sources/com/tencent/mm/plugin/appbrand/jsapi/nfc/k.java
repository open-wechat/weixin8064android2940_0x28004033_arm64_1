package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import com.tencent.mm.plugin.appbrand.jsapi.s1;
import com.tencent.mm.plugin.appbrand.utils.z4;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 788;
    public static final String NAME = "isSupportNFC";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            return;
        }
        s1 s1Var = (s1) uc.f.a(s1.class);
        if (s1Var != null && !((z4) s1Var).a()) {
            lVar.a(i16, v.a(this, 13019, "fail:user is not authorized", c1.h(new oh5.l("errCode", 13019))));
        } else if (b61.d.b()) {
            lVar.a(i16, v.a(this, 0, "ok", null));
        } else {
            lVar.a(i16, v.a(this, 13000, "fail", c1.h(new oh5.l("errCode", 13000))));
        }
    }
}
