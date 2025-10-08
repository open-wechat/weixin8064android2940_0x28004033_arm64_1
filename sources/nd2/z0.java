package nd2;

/* loaded from: classes3.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f310263a;

    /* renamed from: b, reason: collision with root package name */
    public final String f310264b;

    public z0(String giftId, String name) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        kotlin.jvm.internal.o.g(name, "name");
        this.f310263a = giftId;
        this.f310264b = name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return kotlin.jvm.internal.o.b(this.f310263a, z0Var.f310263a) && kotlin.jvm.internal.o.b(this.f310264b, z0Var.f310264b);
    }

    public int hashCode() {
        return (this.f310263a.hashCode() * 31) + this.f310264b.hashCode();
    }

    public String toString() {
        return "GiftInfo(giftId=" + this.f310263a + ", name=" + this.f310264b + ')';
    }
}
