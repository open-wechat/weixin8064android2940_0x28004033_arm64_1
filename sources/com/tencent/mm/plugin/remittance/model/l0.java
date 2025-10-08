package com.tencent.mm.plugin.remittance.model;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class l0 extends com.tencent.mm.wallet_core.tenpay.model.o {
    public l0(String str, String str2) {
        HashMap map = new HashMap();
        map.put("receiver_user_name", str);
        map.put("transfer_qrcode_id", str2);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1535;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/transfersendcancelf2f";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }

    public l0(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("receiver_user_name", str);
        map.put("transfer_qrcode_id", str2);
        map.put("rcvr_ticket", str3);
        map.put("receiver_openid", str4);
        setRequestData(map);
    }
}
