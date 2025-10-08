package h21;

import com.tencent.mm.plugin.appbrand.config.WxaProfileAttributes;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class j5 extends HashMap {
    public j5(WxaProfileAttributes wxaProfileAttributes, t8 t8Var) {
        put("nickName", wxaProfileAttributes.f73077f);
        put("iconUrl", wxaProfileAttributes.f73079h);
        put("appId", wxaProfileAttributes.f73076e);
        put(gl.d4.COL_USERNAME, wxaProfileAttributes.f73075d);
        put("debugMode", Integer.valueOf(t8Var.getRuntime().a0().f72851g));
        put("weappVersion", Integer.valueOf(wxaProfileAttributes.f73093y));
        put("signature", wxaProfileAttributes.f73078g);
        put("appBrandInfo", new i5(wxaProfileAttributes));
    }
}
