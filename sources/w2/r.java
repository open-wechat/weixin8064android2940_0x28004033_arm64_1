package w2;

/* loaded from: classes12.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f388600a;

    /* renamed from: b, reason: collision with root package name */
    public final long f388601b;

    public r(long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        this.f388600a = j16;
        this.f388601b = j17;
        if (!(!i3.u.c(j16))) {
            throw new IllegalArgumentException("width cannot be TextUnit.Unspecified".toString());
        }
        if (!(!i3.u.c(j17))) {
            throw new IllegalArgumentException("height cannot be TextUnit.Unspecified".toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return i3.t.a(this.f388600a, rVar.f388600a) && i3.t.a(this.f388601b, rVar.f388601b);
    }

    public int hashCode() {
        i3.v[] vVarArr = i3.t.f266516b;
        return (((Long.hashCode(this.f388600a) * 31) + Long.hashCode(this.f388601b)) * 31) + Integer.hashCode(4);
    }

    public String toString() {
        return "Placeholder(width=" + ((Object) i3.t.d(this.f388600a)) + ", height=" + ((Object) i3.t.d(this.f388601b)) + ", placeholderVerticalAlign=" + ((Object) "Center") + ')';
    }
}
