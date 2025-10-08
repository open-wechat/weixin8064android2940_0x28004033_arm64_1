package qb2;

import wq4.pg1;

/* loaded from: classes3.dex */
public final class l4 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final pg1 f334585d;

    /* renamed from: e, reason: collision with root package name */
    public final long f334586e;

    public l4(pg1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f334585d = info;
        this.f334586e = (info.getInteger(3) * 1000) + nt0.kc.c();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        l4 other = (l4) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.j(this.f334586e, other.f334586e);
    }
}
