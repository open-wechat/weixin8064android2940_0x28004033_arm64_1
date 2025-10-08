package uc2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import md2.t4;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a */
    public static final s f372115a = new s();

    public final void a(t4 report, long j16) throws JSONException {
        kotlin.jvm.internal.o.g(report, "report");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", report.f304218d);
        jSONObject.put("remind_amount", j16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m2.j("QuotaReportUtil", "reportExpose json: " + jSONObject, null);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.B1, strR, 0L, null, null, null, null, null, 252, null);
    }

    public final void b(t4 report, long j16) throws JSONException {
        kotlin.jvm.internal.o.g(report, "report");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", report.f304218d);
        jSONObject.put("total_amount", j16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m2.j("QuotaReportUtil", "reportExpose json: " + jSONObject, null);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.B1, strR, 0L, null, null, null, null, null, 252, null);
    }
}
