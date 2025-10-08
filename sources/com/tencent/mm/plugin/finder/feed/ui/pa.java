package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class pa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMentionsUI f104624d;

    public pa(FinderLiveMentionsUI finderLiveMentionsUI) {
        this.f104624d = finderLiveMentionsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveMentionsUI$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveMentionsUI finderLiveMentionsUI = this.f104624d;
        if (!finderLiveMentionsUI.isFinishing()) {
            finderLiveMentionsUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMentionsUI$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
