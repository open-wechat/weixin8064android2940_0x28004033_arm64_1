package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ts0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117344d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117344d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.profile.filter.q hVar;
        LinkedList list;
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117344d;
        if (finderProfileFeedUIC.f116524x == null) {
            ts0 collectionInfoList = finderProfileFeedUIC.getFeedLoader().getCollectionInfoList();
            if ((collectionInfoList == null || (list = collectionInfoList.getList(0)) == null || !(list.isEmpty() ^ true)) ? false : true) {
                AppCompatActivity activity = finderProfileFeedUIC.getActivity();
                ts0 collectionInfoList2 = finderProfileFeedUIC.getFeedLoader().getCollectionInfoList();
                kotlin.jvm.internal.o.d(collectionInfoList2);
                com.tencent.mm.plugin.finder.profile.filter.a aVar = new com.tencent.mm.plugin.finder.profile.filter.a(collectionInfoList2);
                String username = finderProfileFeedUIC.getUsername();
                kotlin.jvm.internal.o.d(username);
                hVar = new com.tencent.mm.plugin.finder.profile.filter.b(activity, aVar, username);
            } else {
                AppCompatActivity activity2 = finderProfileFeedUIC.getActivity();
                ArrayList<vr2> topicFilterList = finderProfileFeedUIC.getFeedLoader().getTopicFilterList();
                String username2 = finderProfileFeedUIC.getUsername();
                kotlin.jvm.internal.o.d(username2);
                hVar = new com.tencent.mm.plugin.finder.profile.filter.h(activity2, topicFilterList, username2, 0, 8, null);
            }
            finderProfileFeedUIC.f116524x = hVar;
        }
        com.tencent.mm.plugin.finder.profile.filter.q qVar = finderProfileFeedUIC.f116524x;
        com.tencent.mm.plugin.finder.profile.filter.h hVar2 = qVar instanceof com.tencent.mm.plugin.finder.profile.filter.h ? (com.tencent.mm.plugin.finder.profile.filter.h) qVar : null;
        if (hVar2 != null) {
            hVar2.f116447f = new s5(finderProfileFeedUIC);
        }
        com.tencent.mm.plugin.finder.profile.filter.q qVar2 = finderProfileFeedUIC.f116524x;
        if ((qVar2 != null ? qVar2.getView() : null) == null) {
            com.tencent.mm.plugin.finder.profile.filter.q qVar3 = finderProfileFeedUIC.f116524x;
            if (qVar3 != null && qVar3.hasData()) {
                androidx.recyclerview.widget.c2 adapter = finderProfileFeedUIC.getRecyclerView().getAdapter();
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (wxRecyclerAdapter != null) {
                    finderProfileFeedUIC.initFilterView(wxRecyclerAdapter);
                }
            }
        }
        com.tencent.mm.plugin.finder.profile.filter.q qVar4 = finderProfileFeedUIC.f116524x;
        if (qVar4 != null) {
            qVar4.i();
        }
        return oh5.f0.f319900a;
    }
}
