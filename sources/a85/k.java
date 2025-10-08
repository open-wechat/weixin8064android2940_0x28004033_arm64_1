package a85;

/* loaded from: classes5.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f1605a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1606b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1607c;

    public k(int i16, int i17, int i18) {
        this.f1605a = i16;
        this.f1606b = i17;
        this.f1607c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f1605a == kVar.f1605a && this.f1606b == kVar.f1606b && this.f1607c == kVar.f1607c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f1605a) * 31) + Integer.hashCode(this.f1606b)) * 31) + Integer.hashCode(this.f1607c);
    }

    public String toString() {
        return "ExptParam(useMutexInHWDec=" + this.f1605a + ", useSafeQuit=" + this.f1606b + ", renderHandlerClose=" + this.f1607c + ')';
    }

    public /* synthetic */ k(int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        this((i19 & 1) != 0 ? 0 : i16, (i19 & 2) != 0 ? 0 : i17, (i19 & 4) != 0 ? 0 : i18);
    }
}
