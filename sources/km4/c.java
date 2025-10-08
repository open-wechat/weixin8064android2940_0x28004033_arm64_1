package km4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c extends o {

    /* renamed from: d */
    public double f291530d = 0.0d;

    public c(List list, String str, String str2) {
        HashMap map = new HashMap();
        map.put("session_key", str);
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            l lVar = (l) it.next();
            map.put("qt_id_" + i16, lVar.f291554b);
            map.put("ans_cont_" + i16, lVar.f291555c);
            map.put("level_" + i16, lVar.f291559g + "");
            StringBuilder sb6 = new StringBuilder("parent_id_");
            sb6.append(i16);
            map.put(sb6.toString(), lVar.f291556d);
            i16++;
            if (lVar.f291560h != null && "Y".equals(lVar.f291555c)) {
                map.put("qt_id_" + i16, lVar.f291560h.f291554b);
                map.put("ans_cont_" + i16, lVar.f291560h.f291555c);
                map.put("level_" + i16, lVar.f291560h.f291559g + "");
                StringBuilder sb7 = new StringBuilder("parent_id_");
                sb7.append(i16);
                map.put(sb7.toString(), lVar.f291560h.f291556d);
                i16++;
            }
        }
        map.put("total_num", i16 + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 60;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        try {
            this.f291530d = jSONObject.getInt("credit_amount") / 100.0d;
        } catch (Exception e16) {
            m2.n("Micromsg.NetSceneTenpayCheckPwd", e16, "", new Object[0]);
        }
    }
}
