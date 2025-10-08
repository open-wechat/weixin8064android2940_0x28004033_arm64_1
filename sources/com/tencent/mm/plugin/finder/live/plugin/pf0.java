package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class pf0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uf0 f107846d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f107847e;

    public pf0(uf0 uf0Var, ViewGroup viewGroup) {
        this.f107846d = uf0Var;
        this.f107847e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.jd((yc2.p0) mVarC, 2, null, 0, 6, null);
        uf0 uf0Var = this.f107846d;
        zx2 zx2VarU3 = ((zd2.v0) uf0Var.P0(zd2.v0.class)).U3();
        if (zx2VarU3 != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.F(true, zx2VarU3)) {
                uf0Var.t1();
                Context context = this.f107847e.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                k4Var.f3(context, zx2VarU3, new of0(uf0Var, zx2VarU3));
            } else {
                uf0.s1(uf0Var, zx2VarU3, true);
                uf0Var.u1(true, zx2VarU3);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
