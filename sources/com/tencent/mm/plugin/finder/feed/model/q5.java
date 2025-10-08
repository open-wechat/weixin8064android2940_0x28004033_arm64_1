package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r5 f102414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f102416f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderPoiFeedLoader f102417g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f102418h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f102419i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(r5 r5Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderPoiFeedLoader finderPoiFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102414d = r5Var;
        this.f102415e = b1Var;
        this.f102416f = q3Var;
        this.f102417g = finderPoiFeedLoader;
        this.f102418h = lVar;
        this.f102419i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        r5 r5Var = this.f102414d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102415e;
        s65.q3 q3Var = this.f102416f;
        r5Var.convertOpToReason(b1Var, q3Var);
        this.f102417g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102418h;
        if (lVar != null) {
            lVar.invoke(this.f102419i);
        }
        return oh5.f0.f319900a;
    }
}
