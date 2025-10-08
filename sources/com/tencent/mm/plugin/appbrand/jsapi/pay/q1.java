package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
class q1 implements com.tencent.mm.ipcinvoker.k0 {
    private q1() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String[] strArrSplit = ((IPCString) obj).f64406d.split(",");
        if (strArrSplit.length != 2) {
            return null;
        }
        com.tencent.mm.plugin.wallet_core.utils.u0 u0Var = com.tencent.mm.plugin.wallet_core.utils.u0.f170955a;
        String str = strArrSplit[0];
        WCPaySessionInfoRecorder$JsApiPayInfo wCPaySessionInfoRecorder$JsApiPayInfo = str != null ? (WCPaySessionInfoRecorder$JsApiPayInfo) ((LinkedHashMap) com.tencent.mm.plugin.wallet_core.utils.u0.f170956b).get(str) : null;
        if (wCPaySessionInfoRecorder$JsApiPayInfo != null) {
            return wCPaySessionInfoRecorder$JsApiPayInfo;
        }
        String str2 = strArrSplit[1];
        if (str2 != null) {
            return (WCPaySessionInfoRecorder$JsApiPayInfo) ((LinkedHashMap) com.tencent.mm.plugin.wallet_core.utils.u0.f170956b).get(str2);
        }
        return null;
    }
}
