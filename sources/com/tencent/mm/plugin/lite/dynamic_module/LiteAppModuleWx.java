package com.tencent.mm.plugin.lite.dynamic_module;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import ic.b;
import ic.c;
import java.util.HashMap;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes8.dex */
public class LiteAppModuleWx extends c {
    private static final String TAG = "LiteAppModuleWx";

    @b(uiThread = false)
    public JSONObject getAccountInfo() {
        String str = (String) j1.u().d().l(274436, null);
        Boolean boolValueOf = Boolean.valueOf(x8.K0(str) || "CN".equalsIgnoreCase(str));
        HashMap map = new HashMap();
        map.put("isRegInChina", boolValueOf);
        return new JSONObject(map);
    }

    @b(uiThread = false)
    public boolean isCNPayWalletRegion() {
        j1.i();
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, -1)).intValue();
        return iIntValue == 0 || iIntValue == 1;
    }
}
