package w62;

import bv4.m;
import bv4.n0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import yc2.a1;
import yc2.h0;
import yc2.i4;
import zd2.v0;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a */
    public static final c f389175a = new c();

    public static /* synthetic */ void b(c cVar, tb2.e eVar, int i16, int i17, String str, int i18, int i19, Object obj) throws JSONException {
        int i26 = (i19 & 4) != 0 ? -1 : i17;
        if ((i19 & 8) != 0) {
            str = "";
        }
        cVar.a(eVar, i16, i26, str, (i19 & 16) != 0 ? -1 : i18);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject c(w62.c r14, tb2.e r15, int r16, int r17, java.lang.String r18, int r19, java.lang.String r20, int r21, int r22, java.lang.String r23, int r24, int r25, java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w62.c.c(w62.c, tb2.e, int, int, java.lang.String, int, java.lang.String, int, int, java.lang.String, int, int, java.lang.Object):org.json.JSONObject");
    }

    public final void a(tb2.e liveData, int i16, int i17, String extra, int i18) throws JSONException {
        o.g(liveData, "liveData");
        o.g(extra, "extra");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i16);
        if (i17 > 0) {
            jSONObject.put("type", i17);
        }
        if (extra.length() > 0) {
            jSONObject.put("extra", extra);
        }
        if (i18 > 0) {
            jSONObject.put("advertisement_type", i18);
        }
        jSONObject.put("user_type", ((v0) liveData.a(v0.class)).Q ? 1 : 2);
        if (((v0) liveData.a(v0.class)).P) {
            m mVarC = n0.c(h0.class);
            o.f(mVarC, "getService(...)");
            qa.Od((qa) mVarC, i4.W, jSONObject.toString(), null, 4, null);
        } else {
            m mVarC2 = n0.c(h0.class);
            o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            a1 a1Var = a1.f433727e;
            qa.wf(qaVar, 29L, jSONObject.toString(), null, 4, null);
        }
    }
}
