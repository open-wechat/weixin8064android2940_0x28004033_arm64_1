package x25;

/* loaded from: classes.dex */
public final class i extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final String f419595b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f419596c;

    /* renamed from: d, reason: collision with root package name */
    public final long f419597d;

    public /* synthetic */ i(String str, boolean z16, long j16, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? false : z16, (i16 & 4) != 0 ? 0L : j16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f419595b, iVar.f419595b) && this.f419596c == iVar.f419596c && this.f419597d == iVar.f419597d;
    }

    public int hashCode() {
        return (((this.f419595b.hashCode() * 31) + Boolean.hashCode(this.f419596c)) * 31) + Long.hashCode(this.f419597d);
    }

    public String toString() {
        return "CreateGroupStartChattingAction(username=" + this.f419595b + ", afterCreateGroup=" + this.f419596c + ", exitType=" + this.f419597d + ')';
    }

    public i(String username, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f419595b = username;
        this.f419596c = z16;
        this.f419597d = j16;
    }
}
