package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class j3 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ n3 f353036a;

    public j3(n3 n3Var) {
        this.f353036a = n3Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        n3 n3Var = this.f353036a;
        v42.e eVar = (v42.e) n3Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        if (z16) {
            BaseFinderFeed baseFinderFeed = n3Var.f369882d.f369889h;
            if (baseFinderFeed != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 5);
                jSONObject.put("value", 1);
                jSONObject.put("strValue", n3Var.f353161s);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string);
                return;
            }
            return;
        }
        long jC = kc.c() - n3Var.f353156n;
        BaseFinderFeed baseFinderFeed2 = n3Var.f369882d.f369889h;
        if (baseFinderFeed2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedActionType", 89);
            jSONObject2.put("feedActionSubType", 5);
            jSONObject2.put("value", jC);
            jSONObject2.put("strValue", n3Var.f353161s);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed2, string2);
        }
    }
}
