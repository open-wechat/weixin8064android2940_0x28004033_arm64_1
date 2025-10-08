package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u3 f113185d;

    public t3(u3 u3Var) {
        this.f113185d = u3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorCameraOptionWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.U, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_FINDER_LIVE_CAMERA_OPT_SCENE", 1);
        u3 u3Var = this.f113185d;
        u3Var.f113262e.statusChange(aj0.b.Y2, bundle);
        xc2.e eVar = xc2.e.f422337a;
        xc2.e.b(eVar, u3Var.f113268n, false, false, 6, null);
        xc2.e.b(eVar, u3Var.f113269o, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorCameraOptionWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
