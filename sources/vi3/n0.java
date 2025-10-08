package vi3;

/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f382640a;

    /* renamed from: b, reason: collision with root package name */
    public final int f382641b;

    /* renamed from: c, reason: collision with root package name */
    public final String f382642c;

    public n0(int i16, int i17, String str) {
        this.f382640a = i16;
        this.f382641b = i17;
        this.f382642c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f382640a == n0Var.f382640a && this.f382641b == n0Var.f382641b && kotlin.jvm.internal.o.b(this.f382642c, n0Var.f382642c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f382640a) * 31) + Integer.hashCode(this.f382641b)) * 31;
        String str = this.f382642c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "HintData(hintType=" + this.f382640a + ", ctrType=" + this.f382641b + ", value=" + this.f382642c + ')';
    }

    public /* synthetic */ n0(int i16, int i17, String str, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, i17, (i18 & 4) != 0 ? null : str);
    }
}
