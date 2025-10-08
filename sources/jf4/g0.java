package jf4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class g0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public final String f279687d;

    /* renamed from: e, reason: collision with root package name */
    public JSONObject f279688e;

    public g0(String str, String str2, String str3, String str4, String str5, String str6, long j16) {
        this.f279687d = "";
        this.f279687d = str;
        HashMap map = new HashMap();
        map.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, str);
        map.put("award_id", str2);
        map.put("send_record_id", str3);
        map.put("user_record_id", str4);
        map.put("req_key", str5);
        map.put(oa.b.TRANSACTION_ID, str6);
        map.put("activity_mch_id", j16 + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1979;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1979;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/querypayaward";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean isBlock() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayQueryPayaward", "errcode %s errmsg %s json %s", Integer.valueOf(i16), str, jSONObject);
        this.f279688e = jSONObject;
    }
}
