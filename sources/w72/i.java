package w72;

import android.view.View;
import com.tencent.mm.plugin.finder.assist.u3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import s65.n0;
import wq4.al2;
import wq4.jp1;
import yc2.r1;

/* loaded from: classes2.dex */
public final class i extends n0 {

    /* renamed from: a */
    public final /* synthetic */ m f389548a;

    /* renamed from: b */
    public final /* synthetic */ int f389549b;

    public i(m mVar, int i16) {
        this.f389548a = mVar;
        this.f389549b = i16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        String str;
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(view, "view");
        m mVar = this.f389548a;
        v42.e eVar = (v42.e) mVar.f389527a.b(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        u3 u3Var = u3.f97096a;
        if (z16) {
            mVar.f389558c = kc.c();
            BaseFinderFeed baseFinderFeed = mVar.f389527a.f369889h;
            if (baseFinderFeed != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 1);
                jSONObject.put("value", 1);
                jSONObject.put("strValue", mVar.f389559d);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string2);
                return;
            }
            return;
        }
        long jC = kc.c() - mVar.f389558c;
        r1 r1Var = r1.f434442n2;
        oh5.l[] lVarArr = new oh5.l[4];
        BaseFinderFeed baseFinderFeed2 = mVar.f389527a.f369889h;
        if (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            str = "toString(...)";
            string = "";
        } else {
            str = "toString(...)";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        lVarArr[1] = new oh5.l("exp_time", String.valueOf(jC));
        String str2 = mVar.f389559d;
        if (str2 == null) {
            str2 = "";
        }
        lVarArr[2] = new oh5.l("productid", str2);
        lVarArr[3] = new oh5.l("com_label_type", String.valueOf(this.f389549b));
        u3Var.c(al2VarQ3, r1Var, c1.h(lVarArr));
        BaseFinderFeed baseFinderFeed3 = mVar.f389527a.f369889h;
        if (baseFinderFeed3 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedActionType", 89);
            jSONObject2.put("feedActionSubType", 1);
            jSONObject2.put("value", jC);
            jSONObject2.put("strValue", mVar.f389559d);
            String string3 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string3, str);
            u3Var.a(al2VarQ3, baseFinderFeed3, string3);
        }
    }
}
