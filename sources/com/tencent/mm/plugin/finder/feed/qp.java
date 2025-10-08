package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class qp extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tp f102996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp(tp tpVar) {
        super(1);
        this.f102996d = tpVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        tp tpVar = this.f102996d;
        gp gpVar = tpVar.f103244f;
        pp ppVar = new pp(tpVar);
        gpVar.getClass();
        gpVar.n().setInitDone(ppVar);
        BaseFeedLoader.requestInit$default(gpVar.n(), false, 1, null);
        RefreshLoadMoreLayout refreshLoadMoreLayout = tpVar.f103245g;
        if (refreshLoadMoreLayout != null) {
            RefreshLoadMoreLayout.T(refreshLoadMoreLayout, 0, false, null, 7, null);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }
}
