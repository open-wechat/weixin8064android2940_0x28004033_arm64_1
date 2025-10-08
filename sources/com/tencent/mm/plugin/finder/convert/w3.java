package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;

/* loaded from: classes2.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f99141d;

    /* renamed from: e */
    public final /* synthetic */ f4 f99142e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(c75.s0 s0Var, f4 f4Var) {
        super(1);
        this.f99141d = s0Var;
        this.f99142e = f4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        tn2.n nVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = this.f99141d.f20435i;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderFeedComment");
        ((sf2.y0) obj2).f355673u = zBooleanValue;
        if (!zBooleanValue) {
            CommentDrawerContract.NPresenter nPresenter = this.f99142e.f97744e;
            com.tencent.mm.plugin.finder.feed.b7 b7Var = nPresenter instanceof com.tencent.mm.plugin.finder.feed.b7 ? (com.tencent.mm.plugin.finder.feed.b7) nPresenter : null;
            if (b7Var != null && (nVar = b7Var.f100482o) != null) {
                nVar.s().y(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
