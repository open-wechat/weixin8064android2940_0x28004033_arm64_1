package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;

/* loaded from: classes2.dex */
public final class w6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f99164d;

    /* renamed from: e */
    public final /* synthetic */ a7 f99165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(c75.s0 s0Var, a7 a7Var) {
        super(1);
        this.f99164d = s0Var;
        this.f99165e = a7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        tn2.n nVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = this.f99164d.f20435i;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderFeedComment");
        ((sf2.y0) obj2).f355672t = zBooleanValue;
        if (!zBooleanValue) {
            CommentDrawerContract.NPresenter nPresenter = this.f99165e.f97350e;
            com.tencent.mm.plugin.finder.feed.b7 b7Var = nPresenter instanceof com.tencent.mm.plugin.finder.feed.b7 ? (com.tencent.mm.plugin.finder.feed.b7) nPresenter : null;
            if (b7Var != null && (nVar = b7Var.f100482o) != null) {
                nVar.s().y(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
