package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorCommentManagerUI f104354d;

    public h7(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI) {
        this.f104354d = finderLiveAnchorCommentManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorCommentManagerUI$initPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f104354d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorCommentManagerUI$initPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
