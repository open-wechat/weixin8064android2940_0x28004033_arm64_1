package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.g11;

/* loaded from: classes9.dex */
public final class ea extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f104207d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveHistoryUI f104208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(m82.h hVar, Continuation continuation, FinderLiveHistoryUI finderLiveHistoryUI) {
        super(2, continuation);
        this.f104207d = hVar;
        this.f104208e = finderLiveHistoryUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ea(this.f104207d, continuation, this.f104208e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ea eaVar = (ea) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        eaVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g11 g11Var = (g11) ((m82.i) this.f104207d).f303345b;
        StringBuilder sb6 = new StringBuilder("#loadMoreData success total_count=");
        sb6.append(g11Var.getInteger(6));
        sb6.append(" live_info.size=");
        LinkedList list = g11Var.getList(1);
        sb6.append(list != null ? new Integer(list.size()) : null);
        sb6.append(" continue_flag=");
        sb6.append(g11Var.getInteger(3));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveHistoryUI", sb6.toString(), null);
        FinderLiveHistoryUI finderLiveHistoryUI = this.f104208e;
        List list2 = finderLiveHistoryUI.f103585v;
        LinkedList list3 = g11Var.getList(1);
        kotlin.jvm.internal.o.f(list3, "getLive_info(...)");
        ((ArrayList) list2).addAll(list3);
        ca caVar = finderLiveHistoryUI.f103588y;
        if (caVar != null) {
            caVar.notifyItemRangeInserted(((ArrayList) finderLiveHistoryUI.f103585v).size() - g11Var.getList(1).size(), g11Var.getList(1).size());
        }
        finderLiveHistoryUI.f103584u = g11Var.getByteString(2);
        if (g11Var.getInteger(3) == 1) {
            FinderRefreshLayout finderRefreshLayout = finderLiveHistoryUI.f103586w;
            if (finderRefreshLayout != null) {
                finderRefreshLayout.f(true);
            }
        } else {
            FinderRefreshLayout finderRefreshLayout2 = finderLiveHistoryUI.f103586w;
            if (finderRefreshLayout2 != null) {
                finderRefreshLayout2.h();
            }
        }
        return oh5.f0.f319900a;
    }
}
