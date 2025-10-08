package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z0 f102603d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102604e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102605f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f102606g;

    /* renamed from: h */
    public final /* synthetic */ IResponse f102607h;

    /* renamed from: i */
    public final /* synthetic */ FinderEmojiListLoader f102608i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, di5.l lVar, IResponse iResponse, FinderEmojiListLoader finderEmojiListLoader) {
        super(0);
        this.f102603d = z0Var;
        this.f102604e = b1Var;
        this.f102605f = q3Var;
        this.f102606g = lVar;
        this.f102607h = iResponse;
        this.f102608i = finderEmojiListLoader;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = this.f102603d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102604e;
        s65.q3 q3Var = this.f102605f;
        z0Var.convertOpToReason(b1Var, q3Var);
        di5.l lVar = this.f102606g;
        if (lVar != null) {
            lVar.invoke(this.f102607h);
        }
        this.f102608i.getDispatcher().g(q3Var);
        return oh5.f0.f319900a;
    }
}
