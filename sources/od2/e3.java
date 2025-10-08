package od2;

import wq4.kr1;

/* loaded from: classes3.dex */
public final class e3 {

    /* renamed from: a, reason: collision with root package name */
    public final kr1 f318100a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f318101b;

    public e3(kr1 item, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f318100a = item;
        this.f318101b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) obj;
        return kotlin.jvm.internal.o.b(this.f318100a, e3Var.f318100a) && this.f318101b == e3Var.f318101b;
    }

    public int hashCode() {
        return (this.f318100a.hashCode() * 31) + Boolean.hashCode(this.f318101b);
    }

    public String toString() {
        return "selectItem(item=" + this.f318100a + ", isCheck=" + this.f318101b + ')';
    }
}
