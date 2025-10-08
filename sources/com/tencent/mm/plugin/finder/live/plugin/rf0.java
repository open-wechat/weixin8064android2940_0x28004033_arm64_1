package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class rf0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uf0 f108096d;

    /* renamed from: e */
    public final /* synthetic */ Activity f108097e;

    public rf0(uf0 uf0Var, Activity activity) {
        this.f108096d = uf0Var;
        this.f108097e = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.jd((yc2.p0) mVarC, 9, null, 0, 6, null);
        uf0 uf0Var = this.f108096d;
        qb2.dd ddVarV0 = uf0Var.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).q(this.f108097e, false);
        }
        zx2 zx2VarU3 = ((zd2.v0) uf0Var.P0(zd2.v0.class)).U3();
        if (zx2VarU3 != null) {
            uf0Var.u1(false, zx2VarU3);
        }
        uf0Var.t1();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
