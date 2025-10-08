package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConsumeWCCoinResult f78838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f78839e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ConsumeWCCoinResult consumeWCCoinResult, j jVar) {
        super(1);
        this.f78838d = consumeWCCoinResult;
        this.f78839e = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a it = (ge4.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int iOrdinal = it.f237818a.ordinal();
        j jVar = this.f78839e;
        ConsumeWCCoinResult consumeWCCoinResult = this.f78838d;
        if (iOrdinal == 0) {
            j.h(consumeWCCoinResult, jVar);
        } else if (iOrdinal == 1) {
            j.i(consumeWCCoinResult, jVar);
        } else if (iOrdinal == 2) {
            j.j(consumeWCCoinResult, jVar);
        }
        return f0.f319900a;
    }
}
