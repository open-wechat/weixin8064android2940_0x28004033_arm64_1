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
public final class f0 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ j0 f352935a;

    public f0(j0 j0Var) {
        this.f352935a = j0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(view, "view");
        j0 j0Var = this.f352935a;
        v42.e eVar = (v42.e) j0Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        if (z16) {
            j0Var.f353026i = kc.c();
            BaseFinderFeed baseFinderFeed = j0Var.f369882d.f369889h;
            if (baseFinderFeed != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 101);
                jSONObject.put("value", 1);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string2);
                return;
            }
            return;
        }
        long jC = kc.c() - j0Var.f353026i;
        yc2.r1 r1Var = yc2.r1.f434457s2;
        oh5.l[] lVarArr = new oh5.l[3];
        BaseFinderFeed baseFinderFeed2 = j0Var.f369882d.f369889h;
        if (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        lVarArr[1] = new oh5.l("comment_msg_cnt", String.valueOf(j0Var.f353029o));
        lVarArr[2] = new oh5.l("exp_time", String.valueOf(jC));
        u3Var.c(al2VarQ3, r1Var, ph5.c1.h(lVarArr));
        BaseFinderFeed baseFinderFeed3 = j0Var.f369882d.f369889h;
        if (baseFinderFeed3 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedActionType", 89);
            jSONObject2.put("feedActionSubType", 101);
            jSONObject2.put("value", jC);
            String string3 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed3, string3);
        }
    }
}
