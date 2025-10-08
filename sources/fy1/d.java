package fy1;

import com.tencent.mm.plugin.expt.hellhound.ext.session.report.HellCommonReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import uw1.l;
import wq4.es4;
import wq4.ks4;
import wq4.sm3;
import wq4.um3;

/* loaded from: classes14.dex */
public abstract class d {
    public static JSONArray a(List list, JSONObject jSONObject, long j16) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        long j17 = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            try {
                sm3 sm3Var = (sm3) list.get(i16);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("pageName", sm3Var.f410011d);
                jSONObject2.put("tbe", sm3Var.f410012e);
                long jMax = Math.max(sm3Var.f410013f, 0L);
                jSONObject2.put("in", jMax);
                j17 += jMax;
                if (i16 == 0) {
                    jSONObject.put("tbe", sm3Var.f410012e);
                }
                h.b(jSONObject2, sm3Var, false, j16);
                h.c(jSONObject2, sm3Var, j16);
                jSONArray.put(jSONObject2);
            } catch (JSONException e16) {
                m2.n("HABBYGE-MALI.HellSessionPageDetailReport", e16, "createPagePathJsonArray json crash", new Object[0]);
            }
        }
        jSONObject.put("in", Math.max(j17, 0L));
        return jSONArray;
    }

    public static String b(um3 um3Var, String str) {
        Iterator it = um3Var.f411767f.iterator();
        while (it.hasNext()) {
            ks4 ks4Var = (ks4) it.next();
            if (ks4Var != null && ks4Var.f403407d.equals(str)) {
                return com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.i(ks4Var.f403422v);
            }
        }
        Iterator it5 = um3Var.f411769h.iterator();
        while (it5.hasNext()) {
            es4 es4Var = (es4) it5.next();
            if (es4Var != null) {
                if (!es4Var.f398475d.equals(str)) {
                    if ((es4Var.f398481m + "_" + es4Var.f398478g).equals(str)) {
                    }
                }
                return com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.i(es4Var.f398485q);
            }
        }
        return null;
    }

    public static void c(List list) throws NumberFormatException {
        String strC;
        boolean z16;
        int i16 = fx1.b.i();
        if (i16 == 0) {
            strC = "-1";
        } else {
            strC = gx1.c.c("mmkv_key_hellSenPageFlRptChe_" + i16);
            if (strC == null || strC.isEmpty()) {
                strC = null;
            }
        }
        String strA = cy1.d.a(strC);
        if (strA != null && !strA.isEmpty()) {
            try {
                String[] strArrSplit = strA.split("\\|");
                if (strArrSplit.length > 0) {
                    if (strArrSplit.length == 1) {
                        String[] strArrSplit2 = strArrSplit[0].split("-");
                        if (strArrSplit2.length == 2) {
                            if (list == null) {
                                list = new ArrayList();
                            }
                            list.add(h65.j.c(strArrSplit2[0], strArrSplit2[1]));
                        }
                    } else {
                        for (String str : strArrSplit) {
                            if (str != null) {
                                String[] strArrSplit3 = str.split("-");
                                if (strArrSplit3.length == 2) {
                                    if (list == null) {
                                        list = new ArrayList();
                                    }
                                    list.add(h65.j.c(strArrSplit3[0], strArrSplit3[1]));
                                }
                            }
                        }
                    }
                }
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.HellSessionPageDetailReport", e16, "restoreSessionMap crash: %s", e16.getMessage());
            }
        }
        if (list == null || list.isEmpty()) {
            z16 = false;
        } else {
            z16 = false;
            for (h65.b bVar : list) {
                String str2 = (String) bVar.a(1);
                if (str2 != null) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(str2).optJSONArray("content");
                        if (jSONArrayOptJSONArray.length() > 0) {
                            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optLong("pagePathId", 0L) == 1179880) {
                                    ql3.f.INSTANCE.c(19354, 9);
                                }
                            }
                        }
                    } catch (Exception e17) {
                        m2.n("HABBYGE-MALI.HellSessionPageDetailReport", e17, "realReportFlow, crash: %s", e17.getMessage());
                    }
                }
                String str3 = (String) bVar.a(0);
                if (str2 != null) {
                    int length = str2.length();
                    if (length >= 1900) {
                        int i18 = length / 1900;
                        int i19 = length % 1900;
                        for (int i26 = 0; i26 < i18; i26++) {
                            int i27 = i26 * 1900;
                            m2.j("HABBYGE-MALI.HellSessionPageDetailReport", "reportSessionPageDetail-item-%d: %s, %s", Integer.valueOf(i26), str3, str2.substring(i27, i27 + 1900));
                        }
                        if (i19 > 0) {
                            m2.j("HABBYGE-MALI.HellSessionPageDetailReport", "reportSessionPageDetail-item-left: %s, %s", str3, str2.substring(i18 * 1900));
                        }
                    } else {
                        m2.j("HABBYGE-MALI.HellSessionPageDetailReport", "reportSessionPageDetail-item: %s, %s", str3, str2);
                    }
                }
                HellCommonReportStruct.p(x8.O((String) bVar.a(0), -1), str2, 5120);
                for (h65.b bVar2 : list) {
                    l lVar = kw1.f.fa().f294348d;
                    String str4 = (String) bVar2.a(1);
                    int i28 = Integer.parseInt((String) bVar2.a(0));
                    lVar.getClass();
                    if (kw1.i.h()) {
                        if (i28 <= 0 || ym5.l.e(str4)) {
                            m2.e("EdgeComputingDataSourceService", "[EdgeComputingDataSourceService] sendSessionPageSingle data or sessionPageID isEmpty!", null);
                        } else {
                            kw1.i.a("EdgeComputingDataSourceService", "[EdgeComputingDataSourceService] sendSessionPageSingle reportID : " + i28 + ", data : " + str4);
                            lVar.f376452b.post(new uw1.g(lVar, i28, System.currentTimeMillis(), str4));
                        }
                    }
                }
                z16 = true;
            }
        }
        if (z16) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            int i29 = fx1.b.i();
            if (i29 == 0) {
                return;
            }
            if (strValueOf == null) {
                strValueOf = "";
            }
            try {
                gx1.c.e("mmkv_key_hellSenPageFlRptChe_" + i29, strValueOf);
            } catch (Exception e18) {
                m2.n("HABBYGE-MALI.HellSessionPageDao", e18, "HellSessionReportCache.writeBackOfFlow", new Object[0]);
            }
        }
    }
}
