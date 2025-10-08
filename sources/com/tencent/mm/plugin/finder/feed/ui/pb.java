package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class pb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f104625d;

    /* renamed from: e */
    public final /* synthetic */ FinderLivePostSelectContactUI f104626e;

    public pb(View view, FinderLivePostSelectContactUI finderLivePostSelectContactUI) {
        this.f104625d = view;
        this.f104626e = finderLivePostSelectContactUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f104625d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSelectContactUI$initView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSelectContactUI$initView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FinderLivePostSelectContactUI finderLivePostSelectContactUI = this.f104626e;
        this.f104625d.setOnClickListener(new ob(finderLivePostSelectContactUI));
        int i16 = FinderLivePostSelectContactUI.P;
        finderLivePostSelectContactUI.N = finderLivePostSelectContactUI.f193532r.getLayoutParams().height;
        finderLivePostSelectContactUI.n7();
    }
}
