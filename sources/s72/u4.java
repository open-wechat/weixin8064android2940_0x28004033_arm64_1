package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class u4 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ x4 f353377a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.g0 f353378b;

    public u4(x4 x4Var, kotlin.jvm.internal.g0 g0Var) {
        this.f353377a = x4Var;
        this.f353378b = g0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        x4 x4Var = this.f353377a;
        v42.e eVar = (v42.e) x4Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        kotlin.jvm.internal.g0 g0Var = this.f353378b;
        if (z16) {
            g0Var.f292780d = kc.c();
            BaseFinderFeed baseFinderFeed = x4Var.f369882d.f369889h;
            if (baseFinderFeed != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 351);
                jSONObject.put("value", 1);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string);
                return;
            }
            return;
        }
        long jC = kc.c() - g0Var.f292780d;
        BaseFinderFeed baseFinderFeed2 = x4Var.f369882d.f369889h;
        if (baseFinderFeed2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedActionType", 89);
            jSONObject2.put("feedActionSubType", 351);
            jSONObject2.put("value", jC);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed2, string2);
        }
    }
}
