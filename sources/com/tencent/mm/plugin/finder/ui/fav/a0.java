package com.tencent.mm.plugin.finder.ui.fav;

import com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sf2.j5;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMixAllFeedLoader f121472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f121473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(FinderMixAllFeedLoader finderMixAllFeedLoader, d0 d0Var) {
        super(1);
        this.f121472d = finderMixAllFeedLoader;
        this.f121473e = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList arrayList;
        IResponse resp = (IResponse) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderMixAllFeedLoader finderMixAllFeedLoader = this.f121472d;
        String f116508d = finderMixAllFeedLoader.getF116508d();
        StringBuilder sb6 = new StringBuilder("GlobalMixFavPresenter fetch End,resp incrementList size=");
        List incrementList = resp.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        sb6.append(" id=");
        List incrementList2 = resp.getIncrementList();
        if (incrementList2 != null) {
            arrayList = new ArrayList(ph5.d0.q(incrementList2, 10));
            Iterator it = incrementList2.iterator();
            while (it.hasNext()) {
                arrayList.add(ah0.v.t(((j5) it.next()).getItemId()));
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        sb6.append(";loader dataList=");
        sb6.append(finderMixAllFeedLoader.getDataList().hashCode());
        sb6.append(",size=");
        sb6.append(finderMixAllFeedLoader.getDataList().size());
        sb6.append(";presenter dataList(");
        d0 d0Var = this.f121473e;
        sb6.append(d0Var.c().hashCode());
        sb6.append(") size=");
        sb6.append(d0Var.c().size());
        sb6.append(",dataList=");
        ArrayList arrayListC = d0Var.c();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayListC, 10));
        Iterator it5 = arrayListC.iterator();
        while (it5.hasNext()) {
            arrayList2.add(ah0.v.t(((j5) it5.next()).getItemId()));
        }
        sb6.append(arrayList2);
        sb6.append('!');
        m2.j(f116508d, sb6.toString(), null);
        if ((resp instanceof com.tencent.mm.plugin.finder.feed.model.j5 ? (com.tencent.mm.plugin.finder.feed.model.j5) resp : null) != null) {
            d0Var.e().e().E(!resp.getHasMore());
            d0Var.e().f();
            if (d0Var.c().isEmpty()) {
                d0Var.e().k();
            }
        }
        return oh5.f0.f319900a;
    }
}
