package vh0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f381644a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f381645b;

    /* renamed from: c, reason: collision with root package name */
    public String f381646c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f381647d;

    public b(int i16, boolean z16, String decryptString, boolean z17) {
        kotlin.jvm.internal.o.g(decryptString, "decryptString");
        this.f381644a = i16;
        this.f381645b = z16;
        this.f381646c = decryptString;
        this.f381647d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f381644a == bVar.f381644a && this.f381645b == bVar.f381645b && kotlin.jvm.internal.o.b(this.f381646c, bVar.f381646c) && this.f381647d == bVar.f381647d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f381644a) * 31) + Boolean.hashCode(this.f381645b)) * 31) + this.f381646c.hashCode()) * 31) + Boolean.hashCode(this.f381647d);
    }

    public String toString() {
        return "key:" + this.f381644a + ",haveDecrypt:" + this.f381645b + ",decryptString:" + this.f381646c + ",havePlay:" + this.f381647d;
    }
}
