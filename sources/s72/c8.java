package s72;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.pa;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k9;
import pp2.qa;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class c8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l8 f352862d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f352863e;

    /* renamed from: f */
    public final /* synthetic */ sf2.f1 f352864f;

    public c8(l8 l8Var, c75.s0 s0Var, sf2.f1 f1Var) {
        this.f352862d = l8Var;
        this.f352863e = s0Var;
        this.f352864f = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        k9 k9VarWc;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController$onFocusFeedCenter$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f352862d;
        v42.e eVar = (v42.e) l8Var.B3(v42.e.class);
        if (eVar != null) {
            c75.s0 s0Var = this.f352863e;
            sf2.f1 f1Var = this.f352864f;
            kotlin.jvm.internal.o.d(view);
            ((v32.l) eVar).T3("7", s0Var, f1Var, view, 1);
        }
        l8Var.getClass();
        Context context = this.f352863e.f20431e;
        al2 al2VarJ3 = (context == null || (k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context)) == null) ? null : ((jz) k9VarWc).J3();
        HashMap map = new HashMap();
        sf2.f1 f1Var2 = this.f352864f;
        jp1 liveInfo = f1Var2.getFeedObject().getLiveInfo();
        map.put("liveid", ah0.v.t(liveInfo != null ? liveInfo.getLong(0) : 0L));
        map.put("feedid", ah0.v.t(f1Var2.getFeedObject().getFeedObject().getId()));
        map.put("delay_time", String.valueOf(0L));
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.P2, map, al2VarJ3 != null ? al2VarJ3.getString(1) : null, al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)).toString() : null, f1Var2.c0(), null, false, 96, null);
        BaseFinderFeed baseFinderFeed = l8Var.f369882d.f369889h;
        if (baseFinderFeed != null) {
            com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedActionType", 88);
            jSONObject.put("feedActionSubType", 501);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            u3Var.a(al2VarJ3, baseFinderFeed, string);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveShareBtnController$onFocusFeedCenter$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
