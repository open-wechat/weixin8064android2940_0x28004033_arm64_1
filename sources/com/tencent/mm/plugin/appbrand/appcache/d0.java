package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j8 f71103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j8 j8Var) {
        super(2);
        this.f71103d = j8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        l8 l8Var = (l8) this.f71103d.f179437g;
        if (l8Var != null) {
            long j16 = jLongValue > jLongValue2 ? jLongValue2 : jLongValue;
            l8Var.d(this.f71103d.f(), new WxaPkgLoadProgress(fi5.d.b((j16 / jLongValue2) * 100.0f), j16, jLongValue2));
        }
        return oh5.f0.f319900a;
    }
}
