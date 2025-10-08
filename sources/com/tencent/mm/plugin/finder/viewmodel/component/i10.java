package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class i10 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f126604d;

    /* renamed from: e */
    public final /* synthetic */ boolean f126605e;

    /* renamed from: f */
    public final /* synthetic */ pp2.xa f126606f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i10(BaseFinderFeed baseFinderFeed, boolean z16, pp2.xa xaVar) {
        super(0);
        this.f126604d = baseFinderFeed;
        this.f126605e = z16;
        this.f126606f = xaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        k32.z zVar = k32.z.f286074e;
        BaseFinderFeed baseFinderFeed = this.f126604d;
        zVar.v(baseFinderFeed.getItemId(), baseFinderFeed.getFeedObject().getObjectNonceId(), this.f126605e, this.f126606f);
        return oh5.f0.f319900a;
    }
}
