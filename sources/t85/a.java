package t85;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f362391a;

    /* renamed from: b, reason: collision with root package name */
    public final int f362392b;

    public a(int i16, int i17, int i18) {
        this.f362391a = i16;
        this.f362392b = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f362391a == aVar.f362391a && this.f362392b == aVar.f362392b;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f362391a) * 31) + Integer.hashCode(0)) * 31) + Integer.hashCode(this.f362392b);
    }

    public String toString() {
        return "AudioPlayReport(errorCode=" + this.f362391a + ", sourceMode=0, frameCount=" + this.f362392b + ')';
    }
}
