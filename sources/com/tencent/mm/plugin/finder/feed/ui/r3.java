package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class r3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFriendLikeTimelineUI f104680d;

    public r3(FinderFriendLikeTimelineUI finderFriendLikeTimelineUI) {
        this.f104680d = finderFriendLikeTimelineUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeTimelineUI$initOnCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderFriendLikeTimelineUI.B;
        FinderFriendLikeTimelineUI finderFriendLikeTimelineUI = this.f104680d;
        finderFriendLikeTimelineUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) finderFriendLikeTimelineUI, 1, false);
        i1Var.f198461i = s3.f104711d;
        i1Var.f198469q = new t3(finderFriendLikeTimelineUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeTimelineUI$initOnCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
