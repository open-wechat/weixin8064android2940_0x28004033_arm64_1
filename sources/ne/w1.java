package ne;

import java.util.List;

/* loaded from: classes5.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f310686a;

    /* renamed from: b, reason: collision with root package name */
    public final long f310687b;

    /* renamed from: c, reason: collision with root package name */
    public final String f310688c;

    /* renamed from: d, reason: collision with root package name */
    public final List f310689d;

    public w1(boolean z16, long j16, String str, List pathWhiteList) {
        kotlin.jvm.internal.o.g(pathWhiteList, "pathWhiteList");
        this.f310686a = z16;
        this.f310687b = j16;
        this.f310688c = str;
        this.f310689d = pathWhiteList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return this.f310686a == w1Var.f310686a && this.f310687b == w1Var.f310687b && kotlin.jvm.internal.o.b(this.f310688c, w1Var.f310688c) && kotlin.jvm.internal.o.b(this.f310689d, w1Var.f310689d);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f310686a) * 31) + Long.hashCode(this.f310687b)) * 31;
        String str = this.f310688c;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f310689d.hashCode();
    }

    public String toString() {
        return "SkylineExptParam(isEnabled=" + this.f310686a + ", exptGroupId=" + this.f310687b + ", exptParam=" + this.f310688c + ", pathWhiteList=" + this.f310689d + ')';
    }

    public /* synthetic */ w1(boolean z16, long j16, String str, List list, int i16, kotlin.jvm.internal.i iVar) {
        this(z16, (i16 & 2) != 0 ? 0L : j16, (i16 & 4) != 0 ? null : str, (i16 & 8) != 0 ? ph5.p0.f327427d : list);
    }
}
