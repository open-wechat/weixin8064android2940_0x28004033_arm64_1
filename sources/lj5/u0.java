package lj5;

/* loaded from: classes5.dex */
public final class u0 {

    /* renamed from: b */
    public static final t0 f298483b = new t0(null);

    /* renamed from: a */
    public final String f298484a;

    public u0(String str, kotlin.jvm.internal.i iVar) {
        this.f298484a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0) && kotlin.jvm.internal.o.b(this.f298484a, ((u0) obj).f298484a);
    }

    public int hashCode() {
        return this.f298484a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f298484a + ')';
    }
}
