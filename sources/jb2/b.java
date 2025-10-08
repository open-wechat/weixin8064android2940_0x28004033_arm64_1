package jb2;

import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a */
    public static final b f279031a = new b();

    public final void a(int i16, long j16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", i16);
        if (j16 > 0 && i16 == 4) {
            jSONObject.put("intercom_duration", j16);
        }
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m2.j("LiveMicIntercomUtil", "reportMicIntercomLive json: " + jSONObject, null);
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434383t1, strR, 0L, null, null, null, null, null, 252, null);
    }
}
