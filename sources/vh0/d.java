package vh0;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f381649a;

    public d(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this.f381649a = (i17 & 1) != 0 ? 0 : i16;
    }

    public final int a() {
        return this.f381649a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f381649a == ((d) obj).f381649a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f381649a);
    }

    public String toString() {
        return "LiveConfig(micWaveThresHolder=" + this.f381649a + ')';
    }
}
