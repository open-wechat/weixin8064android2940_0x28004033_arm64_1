package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLoaderFeedUI f104855d;

    public wd(FinderLoaderFeedUI finderLoaderFeedUI) {
        this.f104855d = finderLoaderFeedUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLoaderFeedUI finderLoaderFeedUI = this.f104855d;
        com.tencent.mm.ui.vd.f(finderLoaderFeedUI.getTaskId(), new vd(finderLoaderFeedUI));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
