package com.tencent.mm.plugin.finder.feed;

import wq4.qp0;

/* loaded from: classes2.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f101398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(b7 b7Var, String str) {
        super(2);
        this.f101397d = b7Var;
        this.f101398e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        qp0 resp = (qp0) obj2;
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new k5(this.f101397d, this.f101398e, jLongValue, resp));
        return oh5.f0.f319900a;
    }
}
