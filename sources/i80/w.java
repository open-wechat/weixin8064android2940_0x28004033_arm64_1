package i80;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f268243a;

    /* renamed from: b, reason: collision with root package name */
    public final String f268244b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f268245c;

    public w(boolean z16, String str, boolean z17) {
        this.f268243a = z16;
        this.f268244b = str;
        this.f268245c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f268243a == wVar.f268243a && kotlin.jvm.internal.o.b(this.f268244b, wVar.f268244b) && this.f268245c == wVar.f268245c;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f268243a) * 31;
        String str = this.f268244b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f268245c);
    }

    public String toString() {
        return "VerifyMsg(isSend=" + this.f268243a + ", content=" + this.f268244b + ", hasImg=" + this.f268245c + ')';
    }
}
