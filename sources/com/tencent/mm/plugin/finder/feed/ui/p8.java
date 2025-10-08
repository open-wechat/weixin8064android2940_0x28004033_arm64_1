package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.LinkedList;
import wq4.wk5;

/* loaded from: classes7.dex */
public final class p8 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBizSearchUI f104622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(FinderLiveBizSearchUI finderLiveBizSearchUI) {
        super(3);
        this.f104622d = finderLiveBizSearchUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        wk5 resp = (wk5) obj3;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderLiveBizSearchUI finderLiveBizSearchUI = this.f104622d;
        if (iIntValue == 0 && iIntValue2 == 0) {
            od2.z1 z1Var = finderLiveBizSearchUI.f103554y;
            LinkedList list = resp.getList(0);
            kotlin.jvm.internal.o.f(list, "getList(...)");
            z1Var.getClass();
            int size = z1Var.f318746d.size();
            z1Var.f318746d.addAll(list);
            z1Var.notifyItemRangeInserted(size, list.size());
        }
        WxRefreshLayout wxRefreshLayout = finderLiveBizSearchUI.f103548s;
        if (wxRefreshLayout != null) {
            wxRefreshLayout.f(true);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("refreshLayout");
        throw null;
    }
}
