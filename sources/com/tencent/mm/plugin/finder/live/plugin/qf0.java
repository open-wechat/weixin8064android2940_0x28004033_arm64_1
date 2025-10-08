package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class qf0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uf0 f107983d;

    public qf0(uf0 uf0Var) {
        this.f107983d = uf0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.jd((yc2.p0) mVarC, 8, null, 0, 6, null);
        uf0 uf0Var = this.f107983d;
        zx2 zx2VarU3 = ((zd2.v0) uf0Var.P0(zd2.v0.class)).U3();
        if (zx2VarU3 != null) {
            uf0Var.u1(false, zx2VarU3);
        }
        uf0Var.t1();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
