package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c6 f110407d;

    /* renamed from: e */
    public final /* synthetic */ String f110408e;

    public y5(c6 c6Var, String str) {
        this.f110407d = c6Var;
        this.f110408e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveExtendReadingEditWidget$checkEnableAdd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c6 c6Var = this.f110407d;
        int i16 = c6Var.M;
        int i17 = 1;
        if (i16 != 1 && i16 == 2) {
            i17 = 4;
        }
        String link = this.f110408e;
        x5 x5Var = new x5(link, c6Var);
        kotlin.jvm.internal.o.g(link, "link");
        ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.plugin.finder.assist.w3(link, i17, null, x5Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveExtendReadingEditWidget$checkEnableAdd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
