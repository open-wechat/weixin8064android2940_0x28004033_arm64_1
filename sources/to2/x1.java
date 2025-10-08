package to2;

import wq4.tr0;

/* loaded from: classes2.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f366412a;

    /* renamed from: b, reason: collision with root package name */
    public tr0 f366413b = new tr0();

    public x1(int i16) {
        this.f366412a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x1) && this.f366412a == ((x1) obj).f366412a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f366412a);
    }

    public String toString() {
        return "Cache(tabType=" + this.f366412a + ')';
    }
}
