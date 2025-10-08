package b03;

import bv4.n0;
import com.tencent.mm.feature.finder.live.b3;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import f12.a1;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import rb2.q0;
import s00.x0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/z;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class z extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppJsapiGetLiveInfo", "invoke appId:" + str + ",data:" + jSONObject, null);
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString("anchor");
        x0 x0Var = (x0) n0.c(x0.class);
        kotlin.jvm.internal.o.d(strOptString);
        y yVar = new y(this);
        ((v4) x0Var).getClass();
        qa qaVar = (qa) n0.c(qa.class);
        b3 b3Var = new b3(yVar);
        ((a1) qaVar).getClass();
        new q0(strOptString, b3Var).j();
    }
}
