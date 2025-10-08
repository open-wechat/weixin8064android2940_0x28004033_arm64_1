package com.tencent.mm.plugin.finder.feed;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e00 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f100750d;

    public e00(i00 i00Var) {
        this.f100750d = i00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback$getHeaderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i00 i00Var = this.f100750d;
        if (i00Var.F == 9) {
            View view2 = i00Var.f101105y;
            kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView");
            ((FinderQQMusicFollowHeaderView) view2).b();
        } else {
            KeyEvent.Callback callback = i00Var.f101105y;
            kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.music.IFinderFollowTopicHeaderView");
            ((FinderFollowTopicHeaderView) ((tf2.k0) callback)).F();
        }
        fk2.k2.f230402a.C(i00Var.f101159d, false, 6);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback$getHeaderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
