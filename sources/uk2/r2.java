package uk2;

import org.json.JSONObject;
import pp2.qa;
import yc2.i4;
import zd2.c6;

/* loaded from: classes3.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public static final r2 f373824a = new r2();

    public final void a(tb2.e buContext, boolean z16) {
        int i16;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        JSONObject jSONObject = new JSONObject();
        if (z16) {
            yc2.p2[] p2VarArr = yc2.p2.f434243d;
            i16 = 11;
        } else {
            yc2.p2[] p2VarArr2 = yc2.p2.f434243d;
            i16 = 12;
        }
        jSONObject.put("type", i16);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        jSONObject.put("sessionid", yc2.h0.f433913i.f433959n);
        jSONObject.put("appid", ((c6) buContext.a(c6.class)).A);
        long j16 = ((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0);
        if (j16 < 0) {
            jSONObject.put("liveid", "");
        } else {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            jSONObject.put("liveid", fx1.b.s(j16));
        }
        ux1.i iVar = ux1.o.f376758a;
        jSONObject.put("clickid", ux1.o.f376774q);
        ux1.o.f376774q = "";
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.f434010o, jSONObject.toString(), null, 4, null);
    }
}
