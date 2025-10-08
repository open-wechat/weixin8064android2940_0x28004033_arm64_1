package v41;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1451;
    private static final String NAME = "selectGroupMembers";

    /* renamed from: g, reason: collision with root package name */
    public final int f378291g = je.a.a(this);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C(v41.y r21, androidx.appcompat.app.AppCompatActivity r22, int r23, java.lang.String r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v41.y.C(v41.y, androidx.appcompat.app.AppCompatActivity, int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        m2.j("Luggage.JsApiSelectGroupMembers", "selectGroupMembers data: " + jSONObject, null);
        if (t8Var == null) {
            m2.s("Luggage.JsApiSelectGroupMembers", "selectGroupMembers fail, env is null", null);
            return;
        }
        Context f139119d = t8Var.getF139119d();
        if (f139119d == null) {
            m2.s("Luggage.JsApiSelectGroupMembers", "selectGroupMembers fail, context is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        if (jSONObject == null) {
            m2.s("Luggage.JsApiSelectGroupMembers", "selectGroupMembers fail, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str2, jSONObject3));
            return;
        }
        if (!(f139119d instanceof AppCompatActivity)) {
            m2.s("Luggage.JsApiSelectGroupMembers", "selectGroupMembers fail, context isn't AppCompatActivity", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str5 = z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i16, u(str2, jSONObject4));
            return;
        }
        int iOptInt = jSONObject.optInt("maxSelectCount", -1);
        wg0.a aVarI1 = t8Var.getRuntime().i1(g21.c.class);
        kotlin.jvm.internal.o.d(aVarI1);
        String strD = ((g) ((g21.c) aVarI1)).d();
        wg0.a aVarI12 = t8Var.getRuntime().i1(g21.c.class);
        kotlin.jvm.internal.o.d(aVarI12);
        int i17 = ((g) ((g21.c) aVarI12)).f378228g;
        boolean z16 = i17 == 3 || i17 == 4;
        String string = f139119d.getString(R.string.mei);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        kotlinx.coroutines.l.d(y0.b(), null, null, new x(z16, this, f139119d, iOptInt, strD, string, t8Var, i16, null), 3, null);
    }
}
