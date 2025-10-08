package h3;

import i3.t;
import i3.u;
import i3.v;

/* loaded from: classes12.dex */
public final class n {

    /* renamed from: c, reason: collision with root package name */
    public static final n f258628c = new n(u.b(0), u.b(0), null);

    /* renamed from: a, reason: collision with root package name */
    public final long f258629a;

    /* renamed from: b, reason: collision with root package name */
    public final long f258630b;

    public n(long j16, long j17, kotlin.jvm.internal.i iVar) {
        this.f258629a = j16;
        this.f258630b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return t.a(this.f258629a, nVar.f258629a) && t.a(this.f258630b, nVar.f258630b);
    }

    public int hashCode() {
        v[] vVarArr = t.f266516b;
        return (Long.hashCode(this.f258629a) * 31) + Long.hashCode(this.f258630b);
    }

    public String toString() {
        return "TextIndent(firstLine=" + ((Object) t.d(this.f258629a)) + ", restLine=" + ((Object) t.d(this.f258630b)) + ')';
    }
}
