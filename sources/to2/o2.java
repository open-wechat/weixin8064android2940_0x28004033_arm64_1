package to2;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f366323a;

    /* renamed from: b, reason: collision with root package name */
    public final long f366324b;

    public o2(ArrayList data, long j16, int i16, kotlin.jvm.internal.i iVar) {
        data = (i16 & 1) != 0 ? new ArrayList() : data;
        kotlin.jvm.internal.o.g(data, "data");
        this.f366323a = data;
        this.f366324b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return kotlin.jvm.internal.o.b(this.f366323a, o2Var.f366323a) && this.f366324b == o2Var.f366324b;
    }

    public int hashCode() {
        return (this.f366323a.hashCode() * 31) + Long.hashCode(this.f366324b);
    }

    public String toString() {
        return "SubTabCache(data=" + this.f366323a + ", timestamp=" + this.f366324b + ')';
    }
}
