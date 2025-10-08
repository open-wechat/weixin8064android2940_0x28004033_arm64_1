package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.it3;
import wq4.z91;

/* loaded from: classes.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z91 f106041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f106042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f106043f;

    public b2(z91 z91Var, l3 l3Var, String str) {
        this.f106041d = z91Var;
        this.f106042e = l3Var;
        this.f106043f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$insertMilestoneInfoPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f106041d.getCustom(1);
        if (finderJumpInfo == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$insertMilestoneInfoPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        l3 l3Var = this.f106042e;
        Context context = l3Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        it3 it3Var = new it3();
        it3Var.set(1, Boolean.TRUE);
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429611c = it3Var;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.q1 q1Var = yc2.q1.f434292h2;
        String str = ((zd2.v0) l3Var.P0(zd2.v0.class)).f444185n;
        long j16 = ((zd2.x0) l3Var.P0(zd2.x0.class)).f444317q.getLong(0);
        HashMap map = new HashMap();
        map.put("milestone", this.f106043f);
        p0Var.ge(q1Var, str, j16, map);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$insertMilestoneInfoPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
