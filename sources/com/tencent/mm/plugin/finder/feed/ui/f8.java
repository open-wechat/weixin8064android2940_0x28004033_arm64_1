package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.LinkedList;
import wq4.ec3;

/* loaded from: classes7.dex */
public final class f8 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBizListUI f104253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(FinderLiveBizListUI finderLiveBizListUI) {
        super(3);
        this.f104253d = finderLiveBizListUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ec3 resp = (ec3) obj3;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderLiveBizListUI finderLiveBizListUI = this.f104253d;
        od2.z1 z1Var = finderLiveBizListUI.f103543w;
        LinkedList list = resp.getList(0);
        kotlin.jvm.internal.o.f(list, "getList(...)");
        z1Var.getClass();
        int size = z1Var.f318746d.size();
        z1Var.f318746d.addAll(list);
        z1Var.notifyItemRangeInserted(size, list.size());
        WxRefreshLayout wxRefreshLayout = finderLiveBizListUI.f103539s;
        if (wxRefreshLayout != null) {
            wxRefreshLayout.f(true);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("refreshLayout");
        throw null;
    }
}
