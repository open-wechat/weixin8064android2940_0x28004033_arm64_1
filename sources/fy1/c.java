package fy1;

import android.os.Process;
import com.tencent.mm.autogen.mmdata.rpt.SessionFlowMergeStatStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.es4;
import wq4.ks4;

/* loaded from: classes14.dex */
public abstract class c {
    public static JSONObject a(es4 es4Var) throws JSONException {
        if (es4Var.f398478g <= 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID, com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.h(es4Var.f398481m));
            long j16 = es4Var.f398479h - es4Var.f398478g;
            jSONObject.put("in", j16 > 0 ? j16 : 0L);
            jSONObject.put("count", 1);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject b(ks4 ks4Var) throws JSONException {
        if (ks4Var.f403412i <= 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID, com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var.f403407d));
            long j16 = ks4Var.f403413m - ks4Var.f403412i;
            jSONObject.put("in", j16 > 0 ? j16 : 0L);
            jSONObject.put("count", 1);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        m2.j("HABBYGE-MALI.HellSessionMergeReport", "reportSessionMerge: %s", str);
        List listC = ql3.a.c(str.replace(',', '#'), 5120);
        if (listC == null) {
            return false;
        }
        SessionFlowMergeStatStruct sessionFlowMergeStatStruct = new SessionFlowMergeStatStruct();
        sessionFlowMergeStatStruct.f57350d = Process.myPid();
        sessionFlowMergeStatStruct.f57351e = sessionFlowMergeStatStruct.b("PName", ((vg0.c) j1.p().a()).f381488a, true);
        sessionFlowMergeStatStruct.f57352f = ql3.a.e();
        ArrayList arrayList = (ArrayList) listC;
        sessionFlowMergeStatStruct.f57354h = arrayList.size();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            sessionFlowMergeStatStruct.f57353g = i16;
            sessionFlowMergeStatStruct.f57355i = sessionFlowMergeStatStruct.b("DataContent", (String) arrayList.get(i16), false);
            sessionFlowMergeStatStruct.k();
        }
        return true;
    }
}
