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
import wq4.vn3;
import yc2.h0;
import yc2.q1;

/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f389569d;

    /* renamed from: e */
    public final /* synthetic */ vn3 f389570e;

    public p(q qVar, vn3 vn3Var) {
        this.f389569d = qVar;
        this.f389570e = vn3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        View view2;
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/exp/LiveExpTwelveItem$renderProducts$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_PARAMS_DO_ACTION", 17);
        q qVar = this.f389569d;
        u42.g gVar = qVar.f389527a;
        s0 s0Var = gVar.f369890i;
        if (s0Var == null || (view2 = s0Var.itemView) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpTwelveItem$renderProducts$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        v42.g gVar2 = (v42.g) gVar.b(v42.g.class);
        if (gVar2 != null) {
            ((v32.o) gVar2).M3(view2, intent);
        }
        qVar.getClass();
        HashMap map = new HashMap();
        BaseFinderFeed baseFinderFeed = qVar.f389527a.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        map.put("liveid", string);
        vn3 vn3Var = this.f389570e;
        map.put("guide_bar_type", String.valueOf(vn3Var.getInteger(3)));
        String string2 = vn3Var.getString(1);
        map.put("guide_bar_txt", string2 != null ? string2 : "");
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, q1.J2, map, null, null, null, null, false, 124, null);
        qVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpTwelveItem$renderProducts$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
