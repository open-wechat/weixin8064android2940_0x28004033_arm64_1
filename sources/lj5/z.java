package lj5;

import nj5.l1;

/* loaded from: classes14.dex */
public final class z implements gk5.e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final z f298494a = new z();

    @Override // gk5.e0
    public kk5.o0 a(l1 proto, String flexibleId, kk5.z0 lowerBound, kk5.z0 upperBound) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(flexibleId, "flexibleId");
        kotlin.jvm.internal.o.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.o.g(upperBound, "upperBound");
        return !kotlin.jvm.internal.o.b(flexibleId, "kotlin.jvm.PlatformType") ? mk5.m.c(mk5.l.f305734s, flexibleId, lowerBound.toString(), upperBound.toString()) : proto.g(qj5.r.f337693g) ? new hj5.k(lowerBound, upperBound) : kk5.r0.a(lowerBound, upperBound);
    }
}
