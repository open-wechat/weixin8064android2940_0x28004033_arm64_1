package com.tencent.mm.wallet_core.tenpay.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;
import yy0.o1;

/* loaded from: classes10.dex */
public class i extends r {

    /* renamed from: d, reason: collision with root package name */
    public JSONObject f200690d;

    /* renamed from: e, reason: collision with root package name */
    public int f200691e = 0;

    public i(Map map) {
        m2.j("MicroMsg.NetSceneDelayQueryOrder", "NetSceneDelayQueryOrder call", null);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return com.tencent.mm.minigame.download.mmdownloader.f.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return com.tencent.mm.minigame.download.mmdownloader.f.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/payorderquery";
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        super.onGYNetEnd(i16, str, jSONObject);
        if (o1.S) {
            try {
                jSONObject = new JSONObject("{\"retcode\":268447844,\"retmsg\":\"\u7cfb\u7edf\u9ebb\u70e6\u8bf7\u7a0d\u540e\u518d\u8bd5\",\"can_pay_retry\":1,\"show_retmsg_type\":1}");
            } catch (Exception unused) {
            }
        }
        m2.j("MicroMsg.NetSceneDelayQueryOrder", "errCode = " + i16 + "errMsg=" + str, null);
        this.f200690d = jSONObject;
        if (jSONObject != null) {
            jSONObject.toString();
            jSONObject.optInt("can_pay_retry");
            this.f200691e = jSONObject.optInt("show_retmsg_type");
        }
    }
}
