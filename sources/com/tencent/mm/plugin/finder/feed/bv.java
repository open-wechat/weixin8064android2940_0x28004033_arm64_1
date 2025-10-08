package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class bv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f100556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yx f100557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(WxRecyclerAdapter wxRecyclerAdapter, yx yxVar) {
        super(0);
        this.f100556d = wxRecyclerAdapter;
        this.f100557e = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f100556d;
        if (wxRecyclerAdapter != null) {
            yx yxVar = this.f100557e;
            c75.w info = yxVar.f105342y0;
            kotlin.jvm.internal.o.g(info, "info");
            if (!wxRecyclerAdapter.f20414m.contains(info)) {
                c75.n0.J(wxRecyclerAdapter, yxVar.f105342y0, false, 2, null);
            }
            a20 a20Var = a20.f118939a;
            com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "[checkNoMoreFooter] EMPTY_FOOTER_IGNORE_CHECK=false", null);
            or orVar = yxVar.f105318m;
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = orVar != null ? ((gz) orVar).g() : null;
            if (refreshLoadMoreLayoutG != null) {
                refreshLoadMoreLayoutG.setCanLoadMore(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
