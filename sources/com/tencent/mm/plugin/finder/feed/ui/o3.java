package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFriendLikeTimelineUI f104580d;

    public o3(FinderFriendLikeTimelineUI finderFriendLikeTimelineUI) {
        this.f104580d = finderFriendLikeTimelineUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeTimelineUI$initOnCreate$2$3$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFriendLikeTimelineUI.b7(this.f104580d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeTimelineUI$initOnCreate$2$3$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
