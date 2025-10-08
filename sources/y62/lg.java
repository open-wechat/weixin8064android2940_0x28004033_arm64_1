package y62;

import android.util.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class lg implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sg f431186a;

    public lg(sg sgVar) {
        this.f431186a = sgVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) throws JSONException {
        sg sgVar = this.f431186a;
        try {
            com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "[liteAppStoreCallBack] actionName = " + str + ", " + obj, null);
            if (kotlin.jvm.internal.o.b(str, sgVar.f431696n)) {
                kotlinx.coroutines.q2 q2Var = sgVar.f431703u;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                sg.N3(sgVar);
                return false;
            }
            if (kotlin.jvm.internal.o.b(str, sgVar.f431698p)) {
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject == null) {
                    return false;
                }
                sg.O3(sgVar, jSONObject);
                return false;
            }
            if (kotlin.jvm.internal.o.b(str, sgVar.f431699q)) {
                JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject2 == null) {
                    return false;
                }
                String strOptString = ((JSONObject) obj).optString("giftId");
                boolean zQ3 = sg.Q3(sgVar, jSONObject2);
                if ((strOptString == null || strOptString.length() == 0) || !zQ3) {
                    return false;
                }
                sgVar.f431706x = new oh5.l(Long.valueOf(j16), Integer.valueOf(i16));
                return true;
            }
            if (kotlin.jvm.internal.o.b(str, sgVar.f431700r)) {
                JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject3 == null) {
                    return false;
                }
                sg.P3(sgVar, jSONObject3);
                return false;
            }
            if (!kotlin.jvm.internal.o.b(str, sgVar.f431701s)) {
                return false;
            }
            JSONObject jSONObject4 = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject4 == null) {
                return false;
            }
            String strOptString2 = jSONObject4.optString("liveId");
            JSONObject jSONObject5 = new JSONObject();
            byte[] bArr = ((zd2.x0) sgVar.business(zd2.x0.class)).f444314n;
            if (kotlin.jvm.internal.o.b(strOptString2, ah0.v.t(((zd2.x0) sgVar.business(zd2.x0.class)).f444317q.getLong(0))) && bArr != null) {
                jSONObject5.put("liveCookies", Base64.encodeToString(bArr, 2));
            }
            String string = jSONObject5.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "[getLiveCookies] json = ".concat(string), null);
            com.tencent.mm.plugin.lite.s sVar = sgVar.f431704v;
            if (sVar == null) {
                return false;
            }
            sVar.c(j16, i16, string);
            return false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "liteApp err: " + e16.getMessage(), null);
            return false;
        }
    }
}
