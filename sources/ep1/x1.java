package ep1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class x1 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public boolean f222891d;

    /* renamed from: e */
    public final boolean f222892e;

    /* renamed from: f */
    public int f222893f;

    /* renamed from: g */
    public final int f222894g;

    /* renamed from: h */
    public int f222895h;

    /* renamed from: i */
    public int f222896i;

    /* renamed from: m */
    public long f222897m;

    /* renamed from: n */
    public String f222898n;

    /* renamed from: o */
    public final List f222899o;

    public x1(int i16, long j16, int i17, int i18, int i19) {
        this.f222891d = false;
        this.f222892e = false;
        this.f222899o = new ArrayList();
        this.f222894g = i17;
        HashMap map = new HashMap();
        map.put("type", "" + i16);
        map.put("from_timestamp", "" + j16);
        map.put("direction_flag", "" + i17);
        map.put("num", "" + i18);
        map.put("choose_flag", "" + i19);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1993;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/f2frcvrcdhissta";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        jSONObject.toString();
        this.f222893f = jSONObject.optInt("choose_flag", 0);
        this.f222897m = jSONObject.optLong("from_timestamp", -1L);
        this.f222895h = jSONObject.optInt("finish_flag", 0);
        this.f222896i = jSONObject.optInt("try_num", 0);
        this.f222898n = jSONObject.optString("retmsg", "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("records");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTenpayF2fHistoryRecordList", "empty records", null);
        } else {
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
                    n1 n1Var = new n1();
                    n1Var.f222806a = jSONObject2.optInt("type", 0);
                    n1Var.f222807b = jSONObject2.optLong("from_timestamp", 0L);
                    n1Var.f222808c = jSONObject2.optInt("total_num", 0);
                    n1Var.f222809d = jSONObject2.optInt("total_amt", 0);
                    ((ArrayList) this.f222899o).add(n1Var);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneTenpayF2fHistoryRecordList", e16, "", new Object[0]);
                }
            }
        }
        if (this.f222895h == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTenpayF2fHistoryRecordList", "finish query", null);
            this.f222891d = true;
        }
    }

    public x1(int i16, long j16, int i17, int i18, int i19, int i26) {
        this.f222891d = false;
        this.f222892e = false;
        this.f222899o = new ArrayList();
        this.f222892e = true;
        this.f222894g = i17;
        HashMap map = new HashMap();
        map.put("type", "" + i16);
        map.put("from_timestamp", "" + j16);
        map.put("direction_flag", "" + i17);
        map.put("num", "" + i18);
        map.put("choose_flag", "" + i19);
        map.put("try_num", "" + i26);
        setRequestData(map);
    }
}
