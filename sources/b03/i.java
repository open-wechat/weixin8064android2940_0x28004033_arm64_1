package b03;

import android.content.Context;
import b32.a1;
import bv4.n0;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/i;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class i extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString("toUsername");
        int iOptInt = jSONObject.optInt("sourceType", 0);
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        kotlin.jvm.internal.o.d(strOptString);
        a1Var.j(contextC, strOptString, iOptInt);
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
