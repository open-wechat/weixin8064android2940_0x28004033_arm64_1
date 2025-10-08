package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class fa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WxRecyclerAdapter f100850d;

    /* renamed from: e */
    public final /* synthetic */ la f100851e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(WxRecyclerAdapter wxRecyclerAdapter, la laVar) {
        super(0);
        this.f100850d = wxRecyclerAdapter;
        this.f100851e = laVar;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f100850d;
        if (wxRecyclerAdapter != null) {
            la laVar = this.f100851e;
            c75.w info = laVar.f101413p;
            kotlin.jvm.internal.o.g(info, "info");
            if (!wxRecyclerAdapter.f20414m.contains(info)) {
                c75.n0.J(wxRecyclerAdapter, laVar.f101413p, false, 2, null);
            }
            a20 a20Var = a20.f118939a;
            com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.Presenter", "[checkNoMoreFooter] EMPTY_FOOTER_IGNORE_CHECK=false", null);
            j1 j1Var = laVar.f103192f;
            RefreshLoadMoreLayout refreshLoadMoreLayout = j1Var != null ? j1Var.f101166n : null;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setEnableLoadMore(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
