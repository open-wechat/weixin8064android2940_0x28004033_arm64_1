package b03;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/g;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class g extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        oh5.l lVar;
        m2.j("LiteAppJsApiLiveCustomBusiness", "invoke appId:" + str + ",data:" + jSONObject, null);
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        if (jSONObject.optInt("type") == 4) {
            String strOptString = jSONObject.optString("themeId");
            if (strOptString == null || strOptString.length() == 0) {
                lVar = new oh5.l(Boolean.FALSE, "themId is error: " + strOptString);
            } else {
                Intent intent = new Intent();
                bc.n nVar = (bc.n) n0.c(bc.n.class);
                Context contextC = c();
                kotlin.jvm.internal.o.f(contextC, "getContext(...)");
                if (strOptString == null) {
                    strOptString = "";
                }
                ((v00.s) nVar).fa(contextC, intent, strOptString);
                lVar = new oh5.l(Boolean.TRUE, "");
            }
        } else {
            lVar = new oh5.l(Boolean.FALSE, "unknown type");
        }
        if (((Boolean) lVar.f319907d).booleanValue()) {
            this.f134947f.b();
        } else {
            this.f134947f.a((String) lVar.f319908e);
        }
    }
}
