package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderWxSettingUI f104972d;

    public zl(FinderWxSettingUI finderWxSettingUI) {
        this.f104972d = finderWxSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderWxSettingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        j0Var.getClass();
        FinderWxSettingUI context = this.f104972d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.assist.j0.Ta(j0Var, context, null, 1, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderWxSettingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
