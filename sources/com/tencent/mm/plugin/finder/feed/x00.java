package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class x00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y00 f105177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f105178e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f105179f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUIContract$RelativeLoader f105180g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f105181h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f105182i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x00(y00 y00Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderTopicTimelineUIContract$RelativeLoader finderTopicTimelineUIContract$RelativeLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f105177d = y00Var;
        this.f105178e = b1Var;
        this.f105179f = q3Var;
        this.f105180g = finderTopicTimelineUIContract$RelativeLoader;
        this.f105181h = lVar;
        this.f105182i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        y00 y00Var = this.f105177d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f105178e;
        s65.q3 q3Var = this.f105179f;
        y00Var.convertOpToReason(b1Var, q3Var);
        this.f105180g.getDispatcher().g(q3Var);
        di5.l lVar = this.f105181h;
        if (lVar != null) {
            lVar.invoke(this.f105182i);
        }
        return oh5.f0.f319900a;
    }
}
