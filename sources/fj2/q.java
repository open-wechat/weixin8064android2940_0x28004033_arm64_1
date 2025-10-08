package fj2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f229767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f229768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j16, g0 g0Var) {
        super(1);
        this.f229767d = j16;
        this.f229768e = g0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dj2.m it = (dj2.m) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long j16 = it.W1;
        long j17 = this.f229767d;
        boolean z16 = j16 == j17;
        if (z16) {
            m2.j(this.f229768e.f229743h, "cancel remove waiting feed:".concat(ah0.v.t(j17)), null);
        }
        return Boolean.valueOf(z16);
    }
}
