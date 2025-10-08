package fy1;

import android.os.Process;
import com.tencent.mm.autogen.mmdata.rpt.SessionUBAStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.es4;
import wq4.ks4;
import wq4.sm3;

/* loaded from: classes14.dex */
public abstract class i {
    public static JSONArray a(Map map, ks4 ks4Var) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        List<sm3> list = (List) map.get(ks4Var.f403407d);
        JSONObject jSONObject = null;
        if (list == null || list.isEmpty()) {
            m2.e("HABBYGE-MALI.HellSessionUBAReport", "pagePathJsonArrayForSession: NULL", null);
            return jSONArray;
        }
        try {
            long j16 = 0;
            int i16 = 0;
            for (sm3 sm3Var : list) {
                if (sm3Var != null) {
                    jSONObject = new JSONObject();
                    jSONObject.put("pageName", sm3Var.f410011d);
                    jSONObject.put("tbe", sm3Var.f410012e);
                    jSONObject.put("in", sm3Var.f410013f);
                    j16 += sm3Var.f410013f;
                    i16++;
                    h.b(jSONObject, sm3Var, true, -1L);
                    jSONArray.put(jSONObject);
                }
            }
            long j17 = ks4Var.f403413m;
            long j18 = ks4Var.f403412i;
            long j19 = j17 - j18;
            if (j19 < 5000) {
                ks4Var.f403413m = j18 + j16;
            } else if (i16 == 1) {
                jSONObject.put("in", j19);
            }
        } catch (JSONException e16) {
            m2.n("HABBYGE-MALI.HellSessionUBAReport", e16, "pagePathJsonArrayForSession json crash", new Object[0]);
        }
        return jSONArray;
    }

    public static JSONArray b(Map map, es4 es4Var) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        String str = es4Var.f398481m;
        if (str != null && !str.isEmpty()) {
            String str2 = es4Var.f398481m + "_" + es4Var.f398478g;
            m2.j("HABBYGE-MALI.HellSessionUBAReport", "pagePathJsonArrayForUnknowPage, unknonwSessionId: %s", str2);
            List<sm3> list = (List) map.get(str2);
            JSONObject jSONObject = null;
            if (list != null && !list.isEmpty()) {
                try {
                    long j16 = 0;
                    int i16 = 0;
                    for (sm3 sm3Var : list) {
                        if (sm3Var != null) {
                            jSONObject = new JSONObject();
                            jSONObject.put("pageName", sm3Var.f410011d);
                            jSONObject.put("tbe", sm3Var.f410012e);
                            jSONObject.put("in", sm3Var.f410013f);
                            j16 += sm3Var.f410013f;
                            i16++;
                            jSONArray.put(jSONObject);
                        }
                    }
                    long j17 = es4Var.f398479h;
                    long j18 = es4Var.f398478g;
                    long j19 = j17 - j18;
                    if (j19 < 5000) {
                        es4Var.f398479h = j18 + j16;
                    } else if (i16 == 1) {
                        jSONObject.put("in", j19);
                    }
                    m2.j("HABBYGE-MALI.HellSessionUBAReport", "pagePathJsonArrayForUnknowPage: %s", jSONArray.toString());
                } catch (JSONException e16) {
                    m2.n("HABBYGE-MALI.HellSessionUBAReport", e16, "pagePathJsonArrayForUnknowPage json crash", new Object[0]);
                }
                return jSONArray;
            }
            m2.e("HABBYGE-MALI.HellSessionUBAReport", "pagePathJsonArrayForUnknowPage, unknowPageFlow NULL", null);
        }
        return jSONArray;
    }

    public static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        m2.j("HABBYGE-MALI.HellSessionUBAReport", "HellSessionUBAReport, reportSessionUBA: %s", str);
        List listC = ql3.a.c(str.replace(',', '#'), 5120);
        if (listC == null) {
            return false;
        }
        SessionUBAStruct sessionUBAStruct = new SessionUBAStruct();
        sessionUBAStruct.f57384d = Process.myPid();
        sessionUBAStruct.f57385e = sessionUBAStruct.b("PName", ((vg0.c) j1.p().a()).f381488a, true);
        sessionUBAStruct.f57386f = ql3.a.e();
        ArrayList arrayList = (ArrayList) listC;
        sessionUBAStruct.f57388h = arrayList.size();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            sessionUBAStruct.f57387g = i16;
            sessionUBAStruct.f57389i = sessionUBAStruct.b("DataContent", (String) arrayList.get(i16), true);
            sessionUBAStruct.k();
        }
        return true;
    }
}
