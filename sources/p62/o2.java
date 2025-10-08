package p62;

/* loaded from: classes5.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public t21.h f325008a;

    public o2(t21.h hVar) {
        this.f325008a = hVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o2) && kotlin.jvm.internal.o.b(this.f325008a, ((o2) obj).f325008a);
    }

    public int hashCode() {
        t21.h hVar = this.f325008a;
        if (hVar == null) {
            return 0;
        }
        return hVar.hashCode();
    }

    public String toString() {
        return "DeviceInfo(device=" + this.f325008a + ')';
    }
}
