package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class l00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m00 f101381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f101382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f101383f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUIContract$Loader f101384g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f101385h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f101386i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l00(m00 m00Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderTopicTimelineUIContract$Loader finderTopicTimelineUIContract$Loader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f101381d = m00Var;
        this.f101382e = b1Var;
        this.f101383f = q3Var;
        this.f101384g = finderTopicTimelineUIContract$Loader;
        this.f101385h = lVar;
        this.f101386i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        m00 m00Var = this.f101381d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f101382e;
        s65.q3 q3Var = this.f101383f;
        m00Var.convertOpToReason(b1Var, q3Var);
        this.f101384g.getDispatcher().g(q3Var);
        di5.l lVar = this.f101385h;
        if (lVar != null) {
            lVar.invoke(this.f101386i);
        }
        return oh5.f0.f319900a;
    }
}
