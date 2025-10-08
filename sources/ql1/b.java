package ql1;

import com.tencent.mm.pointers.PString;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final PString f337987a;

    /* renamed from: b, reason: collision with root package name */
    public final PString f337988b;

    public b(PString digestStr, PString digestUser) {
        kotlin.jvm.internal.o.g(digestStr, "digestStr");
        kotlin.jvm.internal.o.g(digestUser, "digestUser");
        this.f337987a = digestStr;
        this.f337988b = digestUser;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f337987a, bVar.f337987a) && kotlin.jvm.internal.o.b(this.f337988b, bVar.f337988b);
    }

    public int hashCode() {
        return (this.f337987a.hashCode() * 31) + this.f337988b.hashCode();
    }

    public String toString() {
        return "DigestData(digestStr=" + this.f337987a + ", digestUser=" + this.f337988b + ')';
    }
}
