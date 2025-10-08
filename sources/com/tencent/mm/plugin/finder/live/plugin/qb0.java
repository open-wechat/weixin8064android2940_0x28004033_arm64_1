package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class qb0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ xb0 f107970d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f107971e;

    public qb0(xb0 xb0Var, ViewGroup viewGroup) {
        this.f107970d = xb0Var;
        this.f107971e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVideoOrientationPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xb0 xb0Var = this.f107970d;
        ((zd2.v0) xb0Var.P0(zd2.v0.class)).F5 = true;
        ViewGroup viewGroup = this.f107971e;
        if (viewGroup.getAlpha() <= 0.0f || xb0Var.f108981p.getAlpha() <= 0.0f) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVideoOrientationPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (viewGroup.getContext().getResources().getConfiguration().orientation == 1) {
            xb0Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("ACTION_POST_LANDSCAPE", "LANDSCAPE_ACTION_CHANGE_VIDEO");
            ((zd2.v0) xb0Var.P0(zd2.v0.class)).f444138e2 = new xd2.i("EVENT_POST_LANDSCAPE_ACTION", bundle, null);
            xb0Var.R0().onLandscapeAction(((zd2.v0) xb0Var.P0(zd2.v0.class)).X1, ((zd2.v0) xb0Var.P0(zd2.v0.class)).W1, bundle, null);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434319t, ph5.c1.k(new oh5.l("screen_type", "1")), null, null, null, null, false, 124, null);
        } else {
            i.o1(xb0Var, "PORTRAIT_ACTION_CHANGE_VIDEO", null, 2, null);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.f434319t, ph5.c1.k(new oh5.l("screen_type", "2")), null, null, null, null, false, 124, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVideoOrientationPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
