package com.tencent.mm.plugin.finder.member.question;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberQAFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import oh5.f0;
import sf2.j5;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s f114419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(1);
        this.f114419d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderMemberQAFeedLoader finderMemberQAFeedLoader;
        RecyclerView recyclerView;
        c2 adapter;
        RecyclerView recyclerView2;
        w wVar;
        IResponse response = (IResponse) obj;
        kotlin.jvm.internal.o.g(response, "response");
        if (response.getErrCode() == 0) {
            s sVar = this.f114419d;
            FinderMemberQAFeedLoader finderMemberQAFeedLoader2 = sVar.f114422f;
            if (finderMemberQAFeedLoader2.f101655g != 0) {
                Iterator it = finderMemberQAFeedLoader2.getDataList().iterator();
                int i16 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    finderMemberQAFeedLoader = sVar.f114422f;
                    if (!zHasNext) {
                        i16 = -1;
                        break;
                    }
                    j5 j5Var = (j5) it.next();
                    if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getFeedObject().getId() == finderMemberQAFeedLoader.f101655g) {
                        break;
                    }
                    i16++;
                }
                if (i16 != -1) {
                    j5 j5Var2 = (j5) finderMemberQAFeedLoader.getDataList().get(i16);
                    kotlin.jvm.internal.o.e(j5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var2;
                    baseFinderFeed.N0(true);
                    baseFinderFeed.Z0(false);
                    baseFinderFeed.O0(false);
                    if (sVar.f114425i != 0 && (wVar = sVar.f114423g) != null) {
                        Object obj2 = finderMemberQAFeedLoader.getDataList().get(i16);
                        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                        MMActivity mMActivity = wVar.f114451i;
                        s sVar2 = wVar.f114447e;
                        sVar2.e(mMActivity, sVar2.c2(), (BaseFinderFeed) obj2, wVar.f114448f, sVar2.f114425i, null, 11);
                    }
                    w wVar2 = sVar.f114423g;
                    if (wVar2 != null && (recyclerView2 = wVar2.a().getRecyclerView()) != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(recyclerView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAPresenter$onAttach$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "Undefined", "scrollToPosition", "(I)V");
                        recyclerView2.Z0(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(recyclerView2, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAPresenter$onAttach$3", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "Undefined", "scrollToPosition", "(I)V");
                    }
                    w wVar3 = sVar.f114423g;
                    if (wVar3 != null && (recyclerView = wVar3.a().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemRangeChanged(i16, 1);
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
