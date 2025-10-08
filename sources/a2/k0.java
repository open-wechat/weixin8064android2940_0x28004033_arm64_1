package a2;

/* loaded from: classes12.dex */
public final class k0 extends m0 {

    /* renamed from: a, reason: collision with root package name */
    public final z1.g f735a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(z1.g rect) {
        super(null);
        kotlin.jvm.internal.o.g(rect, "rect");
        this.f735a = rect;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k0) {
            return kotlin.jvm.internal.o.b(this.f735a, ((k0) obj).f735a);
        }
        return false;
    }

    public int hashCode() {
        return this.f735a.hashCode();
    }
}
