package s72;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import pp2.qa;
import wq4.jp1;
import wq4.v85;

/* loaded from: classes2.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v3 f353252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v85 f353253e;

    public q3(v3 v3Var, v85 v85Var) {
        this.f353252d = v3Var;
        this.f353253e = v85Var;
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingRecommendController$renderCoupon$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_PARAMS_DO_ACTION", 18);
        v3 v3Var = this.f353252d;
        c75.s0 s0Var = v3Var.f369882d.f369890i;
        if (s0Var == null || (view2 = s0Var.itemView) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingRecommendController$renderCoupon$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        v42.g gVar = (v42.g) v3Var.B3(v42.g.class);
        if (gVar != null) {
            ((v32.o) gVar).M3(view2, intent);
        }
        String string2 = this.f353253e.getString(0);
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        v3Var.getClass();
        HashMap map = new HashMap();
        BaseFinderFeed baseFinderFeed = v3Var.f369882d.f369889h;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null && (string = Long.valueOf(liveInfo.getLong(0)).toString()) != null) {
            str = string;
        }
        map.put("liveid", str);
        map.put("guide_bar_txt", string2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.K2, map, null, null, null, null, false, 124, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingRecommendController$renderCoupon$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
