package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m2 f102266d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102267e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102268f;

    /* renamed from: g */
    public final /* synthetic */ FinderFriendLikeLoader f102269g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102270h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102271i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(m2 m2Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderFriendLikeLoader finderFriendLikeLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102266d = m2Var;
        this.f102267e = b1Var;
        this.f102268f = q3Var;
        this.f102269g = finderFriendLikeLoader;
        this.f102270h = lVar;
        this.f102271i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        m2 m2Var = this.f102266d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102267e;
        s65.q3 q3Var = this.f102268f;
        m2Var.convertOpToReason(b1Var, q3Var);
        FinderFriendLikeLoader finderFriendLikeLoader = this.f102269g;
        finderFriendLikeLoader.getDispatcher().a();
        finderFriendLikeLoader.getDispatcher().g(q3Var);
        di5.l lVar = this.f102270h;
        if (lVar != null) {
            lVar.invoke(this.f102271i);
        }
        return oh5.f0.f319900a;
    }
}
