package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.qb1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class e6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n6 f106473d;

    public e6(n6 n6Var) {
        this.f106473d = n6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$likeIconChangeToApplaud$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        h0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sub_action", 2);
        pp2.qa.L6(h0Var, yc2.i4.S, jSONObject.toString(), null, 4, null);
        n6 n6Var = this.f106473d;
        n6Var.D = false;
        View view2 = n6Var.f107523u;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$likeIconChangeToApplaud$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$likeIconChangeToApplaud$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = n6Var.f107525w;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$likeIconChangeToApplaud$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$likeIconChangeToApplaud$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ah0.v.V(new d6(n6Var, true));
        md2.k4 k4Var = md2.k4.f304092a;
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new md2.t2(null), 2, null);
        n6Var.f107523u.setOnClickListener(null);
        xa1 xa1Var = new xa1();
        qb1 qb1Var = new qb1();
        qb1Var.set(0, 1);
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(qb1Var.toByteArray()));
        xa1Var.set(1, 20041);
        xa1Var.set(2, md2.j4.f304079a.m());
        new i62.m0(xa1Var, n6Var.S0(), null, null).j();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$likeIconChangeToApplaud$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
