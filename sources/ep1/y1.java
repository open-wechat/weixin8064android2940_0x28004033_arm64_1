package ep1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class y1 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public int f222918d;

    /* renamed from: e */
    public int f222919e;

    /* renamed from: f */
    public long f222920f;

    /* renamed from: g */
    public int f222921g;

    /* renamed from: i */
    public final int f222923i;

    /* renamed from: h */
    public final List f222922h = new ArrayList();

    /* renamed from: m */
    public boolean f222924m = false;

    public y1(int i16, long j16, String str, int i17) {
        this.f222923i = i17;
        HashMap map = new HashMap();
        map.put("type", String.valueOf(i16));
        map.put("from_timestamp", String.valueOf(j16));
        map.put("last_bill_id", str);
        map.put("num", String.valueOf(i17));
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1963;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/f2frcvdlist";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f222918d = jSONObject.optInt("total_num");
        this.f222919e = jSONObject.optInt("total_amt");
        this.f222920f = jSONObject.optLong("from_timestamp", 0L);
        this.f222921g = jSONObject.optInt("type", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("records");
        List list = this.f222922h;
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTenpayF2fRecordList", "empty records", null);
        } else {
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                try {
                    ((ArrayList) list).add(g.a(jSONArrayOptJSONArray.getJSONObject(i17)));
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneTenpayF2fRecordList", e16, "", new Object[0]);
                }
            }
        }
        if (((ArrayList) list).size() < this.f222923i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTenpayF2fRecordList", "finish query", null);
            this.f222924m = true;
        }
    }
}
