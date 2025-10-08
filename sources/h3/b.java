package h3;

import a2.r;
import a2.y;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements l {

    /* renamed from: b */
    public final long f258607b;

    public b(long j16, kotlin.jvm.internal.i iVar) {
        this.f258607b = j16;
        if (!(j16 != y.f777j)) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextDrawStyle.Unspecified instead.".toString());
        }
    }

    @Override // h3.l
    public long a() {
        return this.f258607b;
    }

    @Override // h3.l
    public l b(l lVar) {
        return i.a(this, lVar);
    }

    @Override // h3.l
    public l c(di5.a other) {
        o.g(other, "other");
        return !o.b(this, j.f258622b) ? this : (l) other.invoke();
    }

    @Override // h3.l
    public r d() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && y.c(this.f258607b, ((b) obj).f258607b);
    }

    public int hashCode() {
        int i16 = y.f778k;
        return Long.hashCode(this.f258607b);
    }

    public String toString() {
        return "ColorStyle(value=" + ((Object) y.i(this.f258607b)) + ')';
    }
}
