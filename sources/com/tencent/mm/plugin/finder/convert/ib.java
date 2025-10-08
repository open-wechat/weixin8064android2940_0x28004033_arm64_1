package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class ib extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98000d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98001e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98002f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f98000d = odVar;
        this.f98001e = s0Var;
        this.f98002f = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        od.x0(this.f98000d, this.f98001e, this.f98002f, false, ((Number) obj).longValue(), null, 0, 5, false, 1500L, 0, 1, 692, null);
        return oh5.f0.f319900a;
    }
}
