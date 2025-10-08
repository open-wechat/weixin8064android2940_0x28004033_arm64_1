package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f78836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ConsumeWCCoinResult f78837e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, ConsumeWCCoinResult consumeWCCoinResult) {
        super(1);
        this.f78836d = jVar;
        this.f78837e = consumeWCCoinResult;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b it = (ge4.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j jVar = this.f78836d;
        m2.j(jVar.TAG, oa.b.SUCCESS, null);
        j.k(this.f78837e, jVar, String.valueOf(it.f237819a));
        return f0.f319900a;
    }
}
