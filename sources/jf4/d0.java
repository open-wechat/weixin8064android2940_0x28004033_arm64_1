package jf4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public final String f279659d;

    /* renamed from: e */
    public JSONObject f279660e;

    public d0(String str, String str2, String str3, String str4, long j16, long j17, String str5, String str6, int i16, int i17) {
        this.f279659d = "";
        this.f279659d = str;
        HashMap map = new HashMap();
        map.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, str);
        map.put("award_id", str2);
        map.put("send_record_id", str3);
        map.put("user_record_id", str4);
        map.put("activity_mch_id", j16 + "");
        map.put("activity_type", j17 + "");
        map.put("bank_type", str5 + "");
        map.put("bank_serial", str6 + "");
        map.put("bindbankscene", i16 + "");
        map.put("realname_scene", i17 + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1773;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1773;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/querybindcardaward";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean isBlock() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayQueryBindPayaward", "errcode %s errmsg %s json %s", Integer.valueOf(i16), str, jSONObject);
        this.f279660e = jSONObject;
    }
}
