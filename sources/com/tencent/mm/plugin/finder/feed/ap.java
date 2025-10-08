package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class ap extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f100426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(gp gpVar) {
        super(1);
        this.f100426d = gpVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        tp tpVar = this.f100426d.f100977u;
        if (tpVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = tpVar.f103245g;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setEnableRefresh(false);
            refreshLoadMoreLayout.setLimitTopRequest(-1);
            refreshLoadMoreLayout.setRefreshTargetY(-1);
            refreshLoadMoreLayout.setDamping(0.0f);
            refreshLoadMoreLayout.animate().cancel();
            refreshLoadMoreLayout.setTranslationY(0.0f);
            refreshLoadMoreLayout.getRecyclerView().setTranslationY(0.0f);
        }
        return oh5.f0.f319900a;
    }
}
