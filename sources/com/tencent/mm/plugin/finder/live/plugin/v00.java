package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v00 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x00 f108605d;

    public v00(x00 x00Var) {
        this.f108605d = x00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGameTipsPlugin$setClickJumpGameTogetherHalf$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x00 x00Var = this.f108605d;
        x00Var.u1();
        if (((zd2.v0) x00Var.P0(zd2.v0.class)).Q) {
            aj0.c.e(x00Var.R0(), aj0.b.f3825v2, null, 2, null);
        } else {
            aj0.c.e(x00Var.R0(), aj0.b.f3810s2, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGameTipsPlugin$setClickJumpGameTogetherHalf$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
