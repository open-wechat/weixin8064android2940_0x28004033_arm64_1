package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class t8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v8 f102487d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102488e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102489f;

    /* renamed from: g */
    public final /* synthetic */ FinderTimelineFeedLoader f102490g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102491h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102492i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(v8 v8Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderTimelineFeedLoader finderTimelineFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102487d = v8Var;
        this.f102488e = b1Var;
        this.f102489f = q3Var;
        this.f102490g = finderTimelineFeedLoader;
        this.f102491h = lVar;
        this.f102492i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        v8 v8Var = this.f102487d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102488e;
        s65.q3 q3Var = this.f102489f;
        v8Var.convertOpToReason(b1Var, q3Var);
        com.tencent.mm.plugin.finder.feed.model.internal.j0.f(this.f102490g.getDispatcher(), q3Var, false, 2, null);
        di5.l lVar = this.f102491h;
        if (lVar != null) {
            lVar.invoke(this.f102492i);
        }
        return oh5.f0.f319900a;
    }
}
