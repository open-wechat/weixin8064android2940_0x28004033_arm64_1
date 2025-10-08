package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class g extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f352964a;

    public g(k kVar) {
        this.f352964a = kVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(view, "view");
        k kVar = this.f352964a;
        v42.e eVar = (v42.e) kVar.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        if (z16) {
            kVar.f353051g = kc.c();
            BaseFinderFeed baseFinderFeed = kVar.f369882d.f369889h;
            if (baseFinderFeed != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 201);
                jSONObject.put("value", 1);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string2);
            }
            if (kVar.f353058q) {
                kVar.f353058q = false;
                w0 w0Var = (w0) kVar.A3(w0.class);
                if (w0Var != null) {
                    w0Var.M3(5L, 0L, "");
                    return;
                }
                return;
            }
            return;
        }
        long jC = kc.c() - kVar.f353051g;
        yc2.r1 r1Var = yc2.r1.f434460t2;
        oh5.l[] lVarArr = new oh5.l[2];
        BaseFinderFeed baseFinderFeed2 = kVar.f369882d.f369889h;
        if (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        lVarArr[1] = new oh5.l("exp_time", String.valueOf(jC));
        u3Var.c(al2VarQ3, r1Var, ph5.c1.h(lVarArr));
        BaseFinderFeed baseFinderFeed3 = kVar.f369882d.f369889h;
        if (baseFinderFeed3 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedActionType", 89);
            jSONObject2.put("feedActionSubType", 201);
            jSONObject2.put("value", jC);
            String string3 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed3, string3);
        }
    }
}
