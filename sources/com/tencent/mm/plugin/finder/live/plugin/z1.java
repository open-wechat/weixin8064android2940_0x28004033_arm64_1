package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.it3;

/* loaded from: classes.dex */
public final class z1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.w6 f109197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f109198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f109199f;

    public z1(wq4.w6 w6Var, l3 l3Var, FinderJumpInfo finderJumpInfo) {
        this.f109197d = w6Var;
        this.f109198e = l3Var;
        this.f109199f = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$insertCommonInfoPanel$1$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wq4.w6 w6Var = this.f109197d;
        int integer = w6Var.getInteger(0);
        yc2.q1 q1Var = integer != 1 ? integer != 2 ? null : yc2.q1.f434289g2 : yc2.q1.f434286f2;
        l3 l3Var = this.f109198e;
        if (q1Var != null) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).ae(q1Var, ((zd2.v0) l3Var.P0(zd2.v0.class)).f444185n, ((zd2.x0) l3Var.P0(zd2.x0.class)).f444317q.getLong(0), w6Var.getString(1));
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Context context = l3Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderJumpInfo jumpInfo = this.f109199f;
        kotlin.jvm.internal.o.f(jumpInfo, "$jumpInfo");
        it3 it3Var = new it3();
        it3Var.set(1, Boolean.TRUE);
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(jumpInfo);
        l0Var.f429611c = it3Var;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$insertCommonInfoPanel$1$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
