package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ag f128189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f128190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderPostRefFeedCommentEvent f128191f;

    public wf(ag agVar, FinderItem finderItem, FinderPostRefFeedCommentEvent finderPostRefFeedCommentEvent) {
        this.f128189d = agVar;
        this.f128190e = finderItem;
        this.f128191f = finderPostRefFeedCommentEvent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedShareDescToCommentUIC$showRefFeedCommentPostTips$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ag agVar = this.f128189d;
        kotlinx.coroutines.l.d(agVar.getMainScope(), null, null, new vf(agVar, this.f128190e, this.f128191f, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedShareDescToCommentUIC$showRefFeedCommentPostTips$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
