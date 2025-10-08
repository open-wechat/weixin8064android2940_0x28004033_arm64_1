package p62;

import org.json.JSONObject;
import x52.nl;

/* loaded from: classes3.dex */
public final class r3 {

    /* renamed from: a */
    public static final r3 f325098a = new r3();

    public final void a(int i16, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        nl nlVar = nl.f420402a;
        jSONObject.put("msg_style", ((Number) ((o32.g) ((oh5.n) nl.f420424c5).getValue()).p()).intValue() == 0 ? 2 : 1);
        jSONObject.put("msg_id", str == null ? "" : str);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftAllNotifyReportHelper", "[report] json: " + jSONObject, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.I1, strR, 0L, null, null, null, null, null, 252, null);
    }
}
