package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.an0;
import wq4.jp1;
import wq4.x36;

/* loaded from: classes2.dex */
public final class z2 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ n3 f353517a;

    /* renamed from: b */
    public final /* synthetic */ an0 f353518b;

    public z2(n3 n3Var, an0 an0Var) {
        this.f353517a = n3Var;
        this.f353518b = an0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        x36 x36Var;
        kotlin.jvm.internal.o.g(view, "view");
        n3 n3Var = this.f353517a;
        v42.e eVar = (v42.e) n3Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        int integer = 0;
        if (z16) {
            n3Var.f353157o = kc.c();
            BaseFinderFeed baseFinderFeed = n3Var.f369882d.f369889h;
            if (baseFinderFeed != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 2);
                jSONObject.put("value", 1);
                jSONObject.put("strValue", n3Var.f353161s);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string2);
            }
            if (n3Var.A) {
                n3Var.A = false;
                w0 w0Var = (w0) n3Var.A3(w0.class);
                if (w0Var != null) {
                    an0 an0Var = this.f353518b;
                    if (an0Var != null && (x36Var = (x36) an0Var.getCustom(2)) != null) {
                        integer = x36Var.getInteger(1);
                    }
                    w0Var.M3(2L, integer * 1000, "{productid:" + n3Var.f353161s + '}');
                    return;
                }
                return;
            }
            return;
        }
        long jC = kc.c() - n3Var.f353157o;
        yc2.r1 r1Var = yc2.r1.f434451q2;
        oh5.l[] lVarArr = new oh5.l[3];
        BaseFinderFeed baseFinderFeed2 = n3Var.f369882d.f369889h;
        if (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        lVarArr[1] = new oh5.l("exp_time", String.valueOf(jC));
        String str = n3Var.f353161s;
        if (str == null) {
            str = "";
        }
        lVarArr[2] = new oh5.l("productid", str);
        u3Var.c(al2VarQ3, r1Var, ph5.c1.h(lVarArr));
        BaseFinderFeed baseFinderFeed3 = n3Var.f369882d.f369889h;
        if (baseFinderFeed3 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedActionType", 89);
            jSONObject2.put("feedActionSubType", 2);
            jSONObject2.put("value", jC);
            jSONObject2.put("strValue", n3Var.f353161s);
            String string3 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed3, string3);
        }
    }
}
