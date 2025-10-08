package cc2;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class c7 {

    /* renamed from: a, reason: collision with root package name */
    public static final c7 f22139a = new c7();

    public static void a(c7 c7Var, int i16, int i17, Integer num, int i18, Object obj) throws JSONException {
        if ((i18 & 4) != 0) {
            num = -1;
        }
        c7Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", i16);
        jSONObject.put("type", i17);
        if (num == null || num.intValue() != -1) {
            jSONObject.put("userType", num);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
    }

    public static /* synthetic */ void d(c7 c7Var, int i16, int i17, int i18, int i19, Integer num, int i26, Object obj) throws JSONException {
        if ((i26 & 16) != 0) {
            num = null;
        }
        c7Var.b(i16, i17, i18, i19, num);
    }

    public final void b(int i16, int i17, int i18, int i19, Integer num) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", i16);
        jSONObject.put("type", i17);
        jSONObject.put("sub_element", i18);
        jSONObject.put("sub_type", i19);
        if (num != null) {
            jSONObject.put(oa.b.SOURCE, num.intValue());
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.J1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void c(int i16, int i17, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", i16);
        jSONObject.put("type", i17);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.J1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
