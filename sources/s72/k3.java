package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class k3 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n3 f353076a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f353077b;

    public k3(n3 n3Var, kotlin.jvm.internal.g0 g0Var) {
        this.f353076a = n3Var;
        this.f353077b = g0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        n3 n3Var = this.f353076a;
        v42.e eVar = (v42.e) n3Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        kotlin.jvm.internal.g0 g0Var = this.f353077b;
        if (z16) {
            g0Var.f292780d = kc.c();
            BaseFinderFeed baseFinderFeed = n3Var.f369882d.f369889h;
            if (baseFinderFeed != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 301);
                jSONObject.put("value", 1);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string);
                return;
            }
            return;
        }
        long jC = kc.c() - g0Var.f292780d;
        BaseFinderFeed baseFinderFeed2 = n3Var.f369882d.f369889h;
        if (baseFinderFeed2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedActionType", 89);
            jSONObject2.put("feedActionSubType", 301);
            jSONObject2.put("value", jC);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed2, string2);
        }
    }
}
