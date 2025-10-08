package a85;

/* loaded from: classes5.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f1622a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1623b;

    public p(int i16, int i17, long j16, int i18) {
        this.f1622a = i17;
        this.f1623b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        pVar.getClass();
        return this.f1622a == pVar.f1622a && this.f1623b == pVar.f1623b;
    }

    public int hashCode() {
        return (((((Integer.hashCode(0) * 31) + Integer.hashCode(this.f1622a)) * 31) + Long.hashCode(this.f1623b)) * 31) + Integer.hashCode(0);
    }

    public String toString() {
        return "QueueInputResult(offset=0, size=" + this.f1622a + ", pts=" + this.f1623b + ", flag=0)";
    }
}
