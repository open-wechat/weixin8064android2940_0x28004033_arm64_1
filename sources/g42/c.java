package g42;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f236009a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f236010b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f236011c;

    /* renamed from: d, reason: collision with root package name */
    public final int f236012d;

    /* renamed from: e, reason: collision with root package name */
    public final long f236013e;

    /* renamed from: f, reason: collision with root package name */
    public final int f236014f;

    public c(int i16, boolean z16, boolean z17, int i17, long j16, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? 0 : i16;
        z16 = (i19 & 2) != 0 ? false : z16;
        z17 = (i19 & 4) != 0 ? false : z17;
        i17 = (i19 & 8) != 0 ? 0 : i17;
        j16 = (i19 & 16) != 0 ? 0L : j16;
        i18 = (i19 & 32) != 0 ? 0 : i18;
        this.f236009a = i16;
        this.f236010b = z16;
        this.f236011c = z17;
        this.f236012d = i17;
        this.f236013e = j16;
        this.f236014f = i18;
    }

    public final int a() {
        return this.f236012d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f236009a == cVar.f236009a && this.f236010b == cVar.f236010b && this.f236011c == cVar.f236011c && this.f236012d == cVar.f236012d && this.f236013e == cVar.f236013e && this.f236014f == cVar.f236014f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f236009a) * 31) + Boolean.hashCode(this.f236010b)) * 31) + Boolean.hashCode(this.f236011c)) * 31) + Integer.hashCode(this.f236012d)) * 31) + Long.hashCode(this.f236013e)) * 31) + Integer.hashCode(this.f236014f);
    }

    public String toString() {
        return "FinderFeedFlowExtra(clickAvatarType=" + this.f236009a + ", isLiving=" + this.f236010b + ", ifFsPlayer=" + this.f236011c + ", clickCommentReason=" + this.f236012d + ", commentId=" + this.f236013e + ", columnId=" + this.f236014f + ')';
    }
}
