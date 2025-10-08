package ec2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wk5.i0;
import yc2.p0;
import yc2.q3;
import zd2.x6;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a */
    public static final r f220444a = new r();

    public static /* synthetic */ void b(r rVar, int i16, String str, String str2, int i17, Object obj) throws JSONException {
        if ((i17 & 2) != 0) {
            str = null;
        }
        if ((i17 & 4) != 0) {
            str2 = null;
        }
        rVar.a(i16, str, str2);
    }

    public final void a(int i16, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", i16);
        if (i16 == 4 || i16 == 5) {
            jSONObject.put("stream_id", str != null ? str : "");
        } else if (i16 != 6) {
            x6 x6Var = (x6) nc.f334681a.i(x6.class);
            jSONObject.put("stream_id", x6Var != null ? x6Var.A3() : "");
        } else {
            jSONObject.put("stream_id", str == null ? "" : str);
            jSONObject.put("last_stream_id", str2 != null ? str2 : "");
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m2.j("LiveMicIntercomUtil", "reportMultiStream json: " + jSONObject, null);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434389v1, strR, 0L, null, null, null, null, null, 252, null);
    }
}
