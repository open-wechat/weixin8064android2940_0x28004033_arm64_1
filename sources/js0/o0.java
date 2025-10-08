package js0;

import android.util.Base64;
import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes6.dex */
public final class o0 extends bv4.w implements zj0.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f283656d = "MicroMsg.MJPublisherReporterFeatureService";

    public void aa(long j16) throws JSONException {
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("State", "Succeed");
        jSONObject.put("TimeCost", j16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m7 m7Var = (m7) l0Var;
        m7Var.Ta("PS_AIGCRequestEvent", wk5.i0.r(string, ",", ";", false));
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = m7Var.da();
        mapDa.put("time_cost", Long.valueOf(j16));
        mapDa.put("view_id", "aigc_request_succeed");
        ((kq1.a) vVar).Qb("aigc_request_succeed", null, mapDa, 6, false);
    }

    public void da(String templateId, int i16, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new o4(m7Var, templateId, null), 3, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((m7) l0Var).da();
        mapDa.put("template_id", templateId);
        mapDa.put("template_position", Integer.valueOf(i16));
        try {
            if (gVar != null) {
                String strEncodeToString = Base64.encodeToString(gVar.f181696a, 2);
                kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
                mapDa.put("template_session_buffer", strEncodeToString);
            } else {
                mapDa.put("template_session_buffer", "");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f283656d, "encodeToString templateSessionBuffer exception: " + e16, null);
            mapDa.put("template_session_buffer", "");
        }
        mapDa.put("template_type", 1);
        mapDa.put("view_id", "mc_template_expose");
        ((kq1.a) vVar).Qb("mc_template_expose", null, mapDa, 6, false);
    }

    public void fa(String templateId, int i16, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new q4(m7Var, templateId, null), 3, null);
        m7 m7Var2 = (m7) l0Var;
        m7Var2.vb(templateId);
        m7Var2.Hb(i16);
        m7Var2.Jb(gVar);
        m7Var2.Qb(1);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = m7Var2.da();
        mapDa.put("view_id", "mc_start_preview");
        ((kq1.a) vVar).Qb("mc_start_preview", null, mapDa, 6, false);
    }

    public void ga() {
        long jB;
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        m7 m7Var = (m7) l0Var;
        Map mapDa = m7Var.da();
        synchronized (m7.class) {
            MJPublisherSessionMetrics mJPublisherSessionMetrics = m7Var.f283626g;
            if (mJPublisherSessionMetrics != null) {
                jB = mJPublisherSessionMetrics.b();
            } else {
                com.tencent.mm.sdk.platformtools.m2.s(m7Var.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
                jB = 0;
            }
        }
        if (jB <= 7) {
            mapDa.put("view_id", "exit_no_operation");
            ((kq1.a) vVar).Qb("exit_no_operation", null, mapDa, 6, false);
        }
        mapDa.put("view_id", "post_out");
        mapDa.put("post_state", "0");
        ((kq1.a) vVar).Qb("post_out", null, mapDa, 6, false);
        m7Var.Ka("UserExit");
        m7Var.Ma("UserExit");
        m7Var.Ia("UserExit");
        m7Var.Ra();
    }

    public void ma(String cancelReason, String cancelMessage, long j16) {
        kotlin.jvm.internal.o.g(cancelReason, "cancelReason");
        kotlin.jvm.internal.o.g(cancelMessage, "cancelMessage");
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new y1(m7Var, cancelReason, cancelMessage, null), 3, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((m7) l0Var).da();
        mapDa.put("record_duration", Long.valueOf(j16));
        mapDa.put("cancel_reason", cancelReason);
        mapDa.put("cancel_message", cancelMessage);
        mapDa.put("view_id", "sc_end_record");
        ((kq1.a) vVar).Qb("sc_end_record", null, mapDa, 6, false);
    }

    public void sa(long j16) {
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        m7 m7Var = (m7) l0Var;
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new d2(m7Var, null), 3, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((m7) l0Var).da();
        mapDa.put("preview_duration", Long.valueOf(j16));
        mapDa.put("view_id", "sc_end_preview");
        ((kq1.a) vVar).Qb("sc_end_preview", null, mapDa, 6, false);
    }

    public void ya(String templateId, long j16, int i16, com.tencent.mm.protobuf.g gVar, int i17, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        String templateTabID = String.valueOf(j16);
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlin.jvm.internal.o.g(templateTabID, "templateTabID");
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new m2(m7Var, templateId, templateTabID, i16, z16, "", z17, !z18, z19, z26, null), 3, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        m7 m7Var2 = (m7) l0Var;
        m7Var2.vb(templateId);
        m7Var2.Mb(String.valueOf(j16));
        m7Var2.Hb(i16);
        if (gVar != null) {
            m7Var2.Jb(gVar);
        }
        m7Var2.Qb(i17);
        m7Var2.Db(z19);
        com.tencent.mm.sdk.platformtools.m2.j(m7Var2.f283623d, "setSelectedTemplateIsAIGC: " + z26, null);
        synchronized (m7.class) {
            m7Var2.f283640x = z26;
        }
        Map mapDa = m7Var2.da();
        mapDa.put("active_click", z16 ? "0" : "1");
        mapDa.put("view_id", "sc_start_preview");
        ((kq1.a) vVar).Qb("sc_start_preview", null, mapDa, 6, false);
    }
}
