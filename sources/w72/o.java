package w72;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import pp2.qa;
import wq4.jp1;
import wq4.v85;
import yc2.h0;
import yc2.q1;

/* loaded from: classes2.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f389567d;

    /* renamed from: e */
    public final /* synthetic */ v85 f389568e;

    public o(q qVar, v85 v85Var) {
        this.f389567d = qVar;
        this.f389568e = v85Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        View view2;
        FinderItem feedObject;
        jp1 liveInfo;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/exp/LiveExpTwelveItem$renderCoupon$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_PARAMS_DO_ACTION", 18);
        q qVar = this.f389567d;
        u42.g gVar = qVar.f389527a;
        s0 s0Var = gVar.f369890i;
        if (s0Var == null || (view2 = s0Var.itemView) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpTwelveItem$renderCoupon$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        v42.g gVar2 = (v42.g) gVar.b(v42.g.class);
        if (gVar2 != null) {
            ((v32.o) gVar2).M3(view2, intent);
        }
        String string2 = this.f389568e.getString(0);
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        qVar.getClass();
        HashMap map = new HashMap();
        BaseFinderFeed baseFinderFeed = qVar.f389527a.f369889h;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null && (string = Long.valueOf(liveInfo.getLong(0)).toString()) != null) {
            str = string;
        }
        map.put("liveid", str);
        map.put("guide_bar_txt", string2);
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, q1.K2, map, null, null, null, null, false, 124, null);
        qVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpTwelveItem$renderCoupon$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
