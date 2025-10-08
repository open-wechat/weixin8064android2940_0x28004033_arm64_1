package cl2;

import g32.r6;
import wq4.c61;
import wq4.ws2;

/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f24673a;

    /* renamed from: b, reason: collision with root package name */
    public r6 f24674b;

    /* renamed from: c, reason: collision with root package name */
    public ws2 f24675c;

    /* renamed from: d, reason: collision with root package name */
    public c61 f24676d;

    public f0(long j16, r6 r6Var, ws2 ws2Var, c61 c61Var, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? System.currentTimeMillis() : j16;
        r6Var = (i16 & 2) != 0 ? null : r6Var;
        ws2Var = (i16 & 4) != 0 ? null : ws2Var;
        c61Var = (i16 & 8) != 0 ? null : c61Var;
        this.f24673a = j16;
        this.f24674b = r6Var;
        this.f24675c = ws2Var;
        this.f24676d = c61Var;
    }

    public final r6 a() {
        return this.f24674b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f24673a == f0Var.f24673a && kotlin.jvm.internal.o.b(this.f24674b, f0Var.f24674b) && kotlin.jvm.internal.o.b(this.f24675c, f0Var.f24675c) && kotlin.jvm.internal.o.b(this.f24676d, f0Var.f24676d);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f24673a) * 31;
        r6 r6Var = this.f24674b;
        int iHashCode2 = (iHashCode + (r6Var == null ? 0 : r6Var.hashCode())) * 31;
        ws2 ws2Var = this.f24675c;
        int iHashCode3 = (iHashCode2 + (ws2Var == null ? 0 : ws2Var.hashCode())) * 31;
        c61 c61Var = this.f24676d;
        return iHashCode3 + (c61Var != null ? c61Var.hashCode() : 0);
    }

    public String toString() {
        return "CacheData(cacheTime=" + this.f24673a + ", userPage=" + this.f24674b + ", pageHeader=" + this.f24675c + ", homePage=" + this.f24676d + ')';
    }
}
