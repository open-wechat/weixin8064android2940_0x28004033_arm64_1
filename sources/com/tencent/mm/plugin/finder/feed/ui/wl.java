package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileShowUI f104864d;

    public wl(FinderWxProfileShowUI finderWxProfileShowUI) {
        this.f104864d = finderWxProfileShowUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderWxProfileShowUI$onCreate$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderWxProfileShowUI finderWxProfileShowUI = this.f104864d;
        finderWxProfileShowUI.setResult(-1);
        finderWxProfileShowUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderWxProfileShowUI$onCreate$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
