package by1;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.HellBizIdEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.jh;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sm3;
import wq4.tm3;

/* loaded from: classes14.dex */
public abstract class a {
    public static void a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        h65.b bVarC = null;
        try {
            jSONObject.put("businessId", str3);
            jSONObject.put("dataPath", str);
            jSONObject.put("value", str2);
        } catch (JSONException e16) {
            m2.n("HABBYGE-MALI.AsyncBizCollector", e16, "AsyncBizCollector, generateParamJSONOBject, %s", e16.getMessage());
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        m2.j("HABBYGE-MALI.AsyncBizCollector", "_collectBizData: %s, %s, %s", str, str2, str3);
        String strA = cy1.a.a();
        if (strA == null || strA.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            cy1.a.b(System.currentTimeMillis() + "@" + jSONArray.toString());
            return;
        }
        if ("-1".equals(strA)) {
            m2.e("HABBYGE-MALI.AsyncBizDao", " AsyncBizDao putBiz NOT LOGIN", null);
            return;
        }
        if (strA.split("@").length <= 1) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject);
            cy1.a.b(strA + "@" + jSONArray2.toString());
            return;
        }
        if (!strA.isEmpty()) {
            String[] strArrSplit = strA.split("@");
            if (strArrSplit.length > 0) {
                bVarC = strArrSplit.length == 1 ? h65.j.c(strArrSplit[0], null) : h65.j.c(strArrSplit[0], strArrSplit[1]);
            }
        }
        if (bVarC == null) {
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put(jSONObject);
            cy1.a.b(System.currentTimeMillis() + "@" + jSONArray3.toString());
            return;
        }
        if (TextUtils.isEmpty((CharSequence) bVarC.a(1)) && !TextUtils.isEmpty((CharSequence) bVarC.a(0))) {
            JSONArray jSONArray4 = new JSONArray();
            jSONArray4.put(jSONObject);
            cy1.a.b(((String) bVarC.a(0)) + "@" + jSONArray4.toString());
            return;
        }
        try {
            JSONArray jSONArray5 = new JSONArray((String) bVarC.a(1));
            jSONArray5.put(jSONObject);
            cy1.a.b(((String) bVarC.a(0)) + "@" + jSONArray5.toString());
        } catch (JSONException e17) {
            m2.n("HABBYGE-MALI.AsyncBizDao", e17, "AsyncBizDao.putBiz crash: %s", e17.getMessage());
        }
    }

    public static void b(String str) {
        String str2;
        h65.b bVarA = b.a();
        if (bVarA == null) {
            str2 = null;
            m2.e("HABBYGE-MALI.AsyncBizCollector", "getBizId, tuple2 is NULL", null);
        } else {
            sm3 sm3Var = (sm3) bVarA.a(0);
            int iIntValue = ((Integer) bVarA.a(1)).intValue();
            int size = sm3Var.f410015h.size() + 1;
            LinkedList linkedList = sm3Var.f410017m;
            int size2 = linkedList.size() + 1;
            com.tencent.mm.plugin.expt.hellhound.ext.session.config.b bVar = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a;
            int i16 = size >= size2 ? size + 1 : size2 + 1;
            tm3 tm3Var = new tm3();
            tm3Var.f410867f = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.d(sm3Var.f410012e, i16);
            sm3Var.f410015h.add(tm3Var);
            linkedList.add(tm3Var);
            dy1.b.i(sm3Var, iIntValue);
            m2.j("HABBYGE-MALI.AsyncBizCollector", "getBizId, addBizIdCurPageFlowItem: %s", tm3Var.f410867f);
            str2 = tm3Var.f410867f;
        }
        m2.j("HABBYGE-MALI.AsyncBizCollector", "AsyncBizCollector, _collectBizId: %s", str2);
        g.aa().getClass();
        m2.j("MicroMsg.HellBizService", "HABBYGE-MALI, notifyGetBizId: requestId:%s, bizId:%s", str, str2);
        HellBizIdEvent hellBizIdEvent = new HellBizIdEvent();
        jh jhVar = hellBizIdEvent.f51780g;
        jhVar.f213279a = str;
        jhVar.f213280b = str2;
        hellBizIdEvent.e();
    }
}
