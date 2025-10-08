package xh4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import yt4.e1;
import yt4.g0;
import yt4.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/x;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class x extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String str2;
        g0 g0Var;
        f0 f0Var;
        m2.j("MicroMsg.LiteAppJsApiRequestSystemCapabilityAuthorization", "handleMsg params: " + jSONObject, null);
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("capability", -1)) : null;
        Integer numValueOf2 = jSONObject != null ? Integer.valueOf(jSONObject.optInt("authScene", -1)) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            str2 = "android.permission.ACCESS_FINE_LOCATION";
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            str2 = "android.permission.READ_EXTERNAL_STORAGE";
        } else {
            if (numValueOf == null || numValueOf.intValue() != 11) {
                m2.e("MicroMsg.LiteAppJsApiRequestSystemCapabilityAuthorization", "capability error: " + numValueOf, null);
                this.f134946e.b("capability error");
                return;
            }
            str2 = "android.permission.CAMERA";
        }
        String str3 = str2;
        if (numValueOf2 != null && numValueOf2.intValue() == 10) {
            g0Var = g0.f439607r;
        } else {
            if (numValueOf2 == null || numValueOf2.intValue() != 11) {
                m2.e("MicroMsg.LiteAppJsApiRequestSystemCapabilityAuthorization", "authScene error: " + numValueOf2, null);
                this.f134946e.b("authScene error");
                return;
            }
            g0Var = g0.f439608s;
        }
        Context contextC = c();
        Activity activity = contextC instanceof Activity ? (Activity) contextC : null;
        if (activity != null) {
            ((e1) ((n0) bv4.n0.c(n0.class))).vb(activity, g0Var.f439616d, str3, g0Var.f439617e, new w(activity, str3, this));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.LiteAppJsApiRequestSystemCapabilityAuthorization", "context as? Activity = null", null);
            this.f134946e.b("env error");
        }
    }
}
