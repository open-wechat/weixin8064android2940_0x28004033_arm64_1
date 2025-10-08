package fy1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ro5;
import wq4.tm3;
import wq4.tw2;
import wq4.uw2;

/* loaded from: classes14.dex */
public abstract class a {
    public static void a(JSONObject jSONObject, uw2 uw2Var, tw2 tw2Var) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (tw2Var == null) {
            jSONObject.put("businessParam", jSONArray);
            return;
        }
        ro5 ro5Var = uw2Var.f412029f;
        LinkedList linkedList = uw2Var.f412028e;
        String strH = (!linkedList.isEmpty() && linkedList.size() == 1) ? fx1.b.h(((ro5) linkedList.get(0)).f409206d) : null;
        String strH2 = fx1.b.h(ro5Var.f409206d);
        String strH3 = fx1.b.h(tw2Var.f411112d);
        if (strH != null && strH.equals(strH3)) {
            m2.j("HABBYGE-MALI.FuzzyDetailReport", "sPrePageName: %s, %s", strH, strH3);
            b(tw2Var, jSONArray, uw2Var.f412034n);
        } else if (strH2 == null || !strH2.equals(strH3)) {
            m2.e("HABBYGE-MALI.FuzzyDetailReport", "Neither prePage nor curPage !!", null);
            jSONObject.put("businessParam", jSONArray);
            return;
        } else {
            m2.j("HABBYGE-MALI.FuzzyDetailReport", "sCurPageName: %s, %s", strH2, strH3);
            b(tw2Var, jSONArray, uw2Var.f412034n);
        }
        jSONObject.put("businessParam", jSONArray);
    }

    public static void b(tw2 tw2Var, JSONArray jSONArray, long j16) throws JSONException {
        String strD;
        if (tw2Var.f411115g.isEmpty()) {
            String strH = fx1.b.h(tw2Var.f411112d);
            if (strH != null) {
                h.e(strH, false, j16);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = tw2Var.f411115g;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            tm3 tm3Var = (tm3) it.next();
            if (tm3Var != null && !TextUtils.isEmpty(tm3Var.f410867f)) {
                arrayList.add(tm3Var.f410867f);
            }
        }
        try {
            Iterator it5 = linkedList.iterator();
            int i16 = 0;
            while (it5.hasNext()) {
                tm3 tm3Var2 = (tm3) it5.next();
                if (tm3Var2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    String str = tm3Var2.f410866e;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put("dataPath", str);
                    String str3 = tm3Var2.f410865d;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    jSONObject.put("value", str2);
                    if (TextUtils.isEmpty(tm3Var2.f410867f)) {
                        do {
                            i16++;
                            strD = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.d(tw2Var.f411113e, i16);
                        } while (arrayList.contains(strD));
                        arrayList.add(strD);
                    } else {
                        strD = tm3Var2.f410867f;
                    }
                    jSONObject.put("businessId", strD);
                    m2.j("HABBYGE-MALI.HellSessionReportUtil", "handleSessionPageDetailParams, bizId, %s", strD);
                    jSONArray.put(jSONObject);
                }
            }
        } catch (JSONException e16) {
            m2.n("HABBYGE-MALI.HellSessionReportUtil", e16, "handleFuzzyPathDetailParams: %s", e16.getMessage());
        }
        k.a(j16, jSONArray.length() <= 0 ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x000d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(org.json.JSONObject r13, wq4.uw2 r14, wq4.tw2 r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy1.a.c(org.json.JSONObject, wq4.uw2, wq4.tw2):void");
    }

    public static JSONArray d(uw2 uw2Var, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (uw2Var != null) {
            LinkedList linkedList = uw2Var.f412030g;
            if (!linkedList.isEmpty()) {
                int size = linkedList.size();
                long j16 = 0;
                for (int i16 = 0; i16 < size; i16++) {
                    try {
                        tw2 tw2Var = (tw2) linkedList.get(i16);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("pageName", tw2Var.f411112d);
                        jSONObject2.put("tbe", tw2Var.f411113e);
                        jSONObject2.put("in", tw2Var.f411114f);
                        j16 += tw2Var.f411114f;
                        if (i16 == 0) {
                            try {
                                jSONObject.put("tbe", tw2Var.f411113e);
                                try {
                                    a(jSONObject2, uw2Var, tw2Var);
                                } catch (JSONException e16) {
                                    m2.n("HABBYGE-MALI.FuzzyDetailReport", e16, "_getBizParams crash: %s", e16.getMessage());
                                }
                                c(jSONObject2, uw2Var, tw2Var);
                                jSONArray.put(jSONObject2);
                            } catch (Exception e17) {
                                m2.o("HABBYGE-MALI.FuzzyDetailReport", "createFuzzyPathJsonArray, exception: %s", e17.getMessage());
                            }
                        } else {
                            a(jSONObject2, uw2Var, tw2Var);
                            c(jSONObject2, uw2Var, tw2Var);
                            jSONArray.put(jSONObject2);
                        }
                    } catch (JSONException e18) {
                        m2.n("HABBYGE-MALI.FuzzyDetailReport", e18, "createFuzzyPathJsonArray crash: %s", e18.getMessage());
                    }
                }
                jSONObject.put("in", j16 > 0 ? j16 : 0L);
            }
        }
        return jSONArray;
    }
}
