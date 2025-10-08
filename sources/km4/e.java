package km4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class e extends o {

    /* renamed from: d */
    public List f291532d;

    /* renamed from: e */
    public String f291533e;

    /* renamed from: f */
    public int f291534f;

    public e(String str) {
        HashMap map = new HashMap();
        map.put("bind_serialno", str);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 59;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        if (i16 != 0) {
            return;
        }
        try {
            this.f291533e = jSONObject.getString("session_key");
            this.f291534f = jSONObject.optInt("answer_times_left", -1);
            JSONArray jSONArray = jSONObject.getJSONArray("Array");
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            HashMap map = new HashMap();
            int length = jSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                l lVar = new l();
                lVar.f291554b = jSONObject2.getString("qt_id");
                lVar.f291556d = jSONObject2.getString("parent_id");
                jSONObject2.getString("qt_type");
                lVar.f291557e = jSONObject2.getString("qt_cont");
                jSONObject2.getInt("ans_len");
                lVar.f291558f = jSONObject2.getString("wording");
                lVar.f291559g = jSONObject2.getInt(oa.b.LEVEL);
                if (!map.containsKey(lVar.f291556d) || "0".equals(lVar.f291556d)) {
                    map.put(lVar.f291554b, lVar);
                } else {
                    ((l) map.get(lVar.f291556d)).f291560h = lVar;
                }
            }
            this.f291532d = new ArrayList(map.values());
            map.clear();
        } catch (JSONException e16) {
            m2.n("Micromsg.NetSceneTenpayCheckPwd", e16, "", new Object[0]);
        }
    }
}
