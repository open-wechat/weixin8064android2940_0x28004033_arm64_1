package qb2;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class xd {

    /* renamed from: a, reason: collision with root package name */
    public final FinderObject f335143a;

    /* renamed from: b, reason: collision with root package name */
    public final long f335144b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f335145c;

    public xd(FinderObject info, long j16, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 2) != 0 ? System.currentTimeMillis() : j16;
        kotlin.jvm.internal.o.g(info, "info");
        this.f335143a = info;
        this.f335144b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xd)) {
            return false;
        }
        xd xdVar = (xd) obj;
        return kotlin.jvm.internal.o.b(this.f335143a, xdVar.f335143a) && this.f335144b == xdVar.f335144b;
    }

    public int hashCode() {
        return (this.f335143a.hashCode() * 31) + Long.hashCode(this.f335144b);
    }

    public String toString() {
        return "LivingStatusInfoCacheItem(info=" + this.f335143a + ", timeStamp=" + this.f335144b + ')';
    }
}
