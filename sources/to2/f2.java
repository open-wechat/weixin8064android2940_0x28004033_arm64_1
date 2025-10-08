package to2;

/* loaded from: classes2.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public int f366214a;

    /* renamed from: b, reason: collision with root package name */
    public int f366215b;

    /* renamed from: c, reason: collision with root package name */
    public int f366216c;

    public f2(int i16, int i17, int i18) {
        this.f366214a = i16;
        this.f366215b = i17;
        this.f366216c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return this.f366214a == f2Var.f366214a && this.f366215b == f2Var.f366215b && this.f366216c == f2Var.f366216c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f366214a) * 31) + Integer.hashCode(this.f366215b)) * 31) + Integer.hashCode(this.f366216c);
    }

    public String toString() {
        return "EndStateCache(completePlayCnt=" + this.f366214a + ", completePlayCntInThisPlay=" + this.f366215b + ", maxProgress=" + this.f366216c + ')';
    }
}
