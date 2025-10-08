package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class r0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public final String f200629d;

    public r0(String str) {
        this.f200629d = str;
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        map.put("crt_no", eo.r0.a(str));
        map.put("deviceid", vn.w0.g(false));
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1568;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1568;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o, com.tencent.mm.modelbase.n1
    public int getType() {
        return 1568;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/deletedigitalcert";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneDeletedigitalcert", "onGYNetEnd %d %s", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd2(o oVar, JSONObject jSONObject) {
    }
}
