package d95;

/* loaded from: classes5.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f209340a;

    /* renamed from: b, reason: collision with root package name */
    public final long f209341b;

    public o(int i16, int i17, long j16, int i18) {
        this.f209340a = i17;
        this.f209341b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        oVar.getClass();
        return this.f209340a == oVar.f209340a && this.f209341b == oVar.f209341b;
    }

    public int hashCode() {
        return (((((Integer.hashCode(0) * 31) + Integer.hashCode(this.f209340a)) * 31) + Long.hashCode(this.f209341b)) * 31) + Integer.hashCode(0);
    }

    public String toString() {
        return "QueueInputResult(offset=0, size=" + this.f209340a + ", pts=" + this.f209341b + ", flag=0)";
    }
}
