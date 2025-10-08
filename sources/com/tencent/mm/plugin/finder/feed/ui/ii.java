package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.u01;

/* loaded from: classes9.dex */
public final class ii extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfFeedLikeListUI f104408d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f104409e;

    /* renamed from: f */
    public final /* synthetic */ boolean f104410f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(FinderSelfFeedLikeListUI finderSelfFeedLikeListUI, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        super(0);
        this.f104408d = finderSelfFeedLikeListUI;
        this.f104409e = n1Var;
        this.f104410f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.protobuf.f fVar = ((g32.k5) this.f104409e).f235537g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFeedLikedListResp");
        LinkedList list = ((u01) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getLikeList(...)");
        int i16 = FinderSelfFeedLikeListUI.C;
        FinderSelfFeedLikeListUI finderSelfFeedLikeListUI = this.f104408d;
        finderSelfFeedLikeListUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelfFeedLikeListUI", "friend list: " + list.size(), null);
        if (this.f104410f && list.size() == 0) {
            TextView textView = finderSelfFeedLikeListUI.f103780r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            textView.setVisibility(0);
            WxRecyclerView wxRecyclerView = finderSelfFeedLikeListUI.f103779q;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            wxRecyclerView.setVisibility(8);
            MMProcessBar mMProcessBar = finderSelfFeedLikeListUI.f103781s;
            if (mMProcessBar == null) {
                kotlin.jvm.internal.o.o("loadingBar");
                throw null;
            }
            mMProcessBar.setVisibility(8);
            TextView textView2 = finderSelfFeedLikeListUI.f103782t;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("retryTips");
                throw null;
            }
            textView2.setVisibility(8);
            View view = finderSelfFeedLikeListUI.f103784v;
            if (view == null) {
                kotlin.jvm.internal.o.o("emptyFooter");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            TextView textView3 = finderSelfFeedLikeListUI.f103780r;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            textView3.setVisibility(8);
            WxRecyclerView wxRecyclerView2 = finderSelfFeedLikeListUI.f103779q;
            if (wxRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            wxRecyclerView2.setVisibility(0);
            MMProcessBar mMProcessBar2 = finderSelfFeedLikeListUI.f103781s;
            if (mMProcessBar2 == null) {
                kotlin.jvm.internal.o.o("loadingBar");
                throw null;
            }
            mMProcessBar2.setVisibility(8);
            TextView textView4 = finderSelfFeedLikeListUI.f103782t;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("retryTips");
                throw null;
            }
            textView4.setVisibility(8);
            View view2 = finderSelfFeedLikeListUI.f103784v;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("emptyFooter");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = finderSelfFeedLikeListUI.f103785w;
            arrayList3.addAll(list);
            com.tencent.mm.plugin.finder.ui.ue ueVar = finderSelfFeedLikeListUI.f103783u;
            ueVar.getClass();
            ueVar.f122161d = arrayList3;
            ueVar.notifyDataSetChanged();
            if (!finderSelfFeedLikeListUI.f103786x) {
                finderSelfFeedLikeListUI.T6();
            }
        }
        return oh5.f0.f319900a;
    }
}
