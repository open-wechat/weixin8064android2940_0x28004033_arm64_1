package com.tencent.mm.feature.performance;

import java.util.Map;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f63659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63660e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Long l16, long j16) {
        super(1);
        this.f63659d = l16;
        this.f63660e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map it = (Map) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.put("uid-collect-ratio", Long.valueOf(fi5.d.c((this.f63659d.longValue() * 100.0f) / this.f63660e)));
        return oh5.f0.f319900a;
    }
}
