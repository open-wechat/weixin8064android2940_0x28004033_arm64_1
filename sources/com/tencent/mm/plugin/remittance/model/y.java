package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class y extends u95.a {
    public y(String str, String str2, int i16, long j16, int i17) {
        HashMap map = new HashMap();
        map.put("recv_username", str);
        map.put("qrcodeid", str2);
        map.put(oa.b.CURRENCY, String.valueOf(i16));
        map.put("amount", String.valueOf(j16));
        map.put("set_amount", String.valueOf(i17));
        setRequestData(map);
        m2.j("MicroMsg.NetSceneH5F2fTransferCancelPay", "qrcodeId: %s, currency: %s", str2, Integer.valueOf(i16));
    }

    @Override // u95.a
    public String K() {
        return "/cgi-bin/mmpay-bin/h5f2ftransfercancelpay";
    }

    @Override // u95.a
    public int L() {
        return 1257;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1257;
    }

    @Override // u95.a
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        jSONObject.toString();
        m2.j("MicroMsg.NetSceneH5F2fTransferCancelPay", "errCode: %s, errMsg: %s", Integer.valueOf(i16), str);
    }
}
