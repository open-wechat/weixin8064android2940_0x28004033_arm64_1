package g72;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ae2.k f236540a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f236541b;

    public b(ae2.k reverbType, boolean z16) {
        kotlin.jvm.internal.o.g(reverbType, "reverbType");
        this.f236540a = reverbType;
        this.f236541b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f236540a == bVar.f236540a && this.f236541b == bVar.f236541b;
    }

    public int hashCode() {
        return (this.f236540a.hashCode() * 31) + Boolean.hashCode(this.f236541b);
    }

    public String toString() {
        return "ReverberationItemData(reverbType=" + this.f236540a + ", selected=" + this.f236541b + ')';
    }
}
