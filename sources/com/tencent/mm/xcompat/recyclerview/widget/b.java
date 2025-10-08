package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes14.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f201075a;

    /* renamed from: b, reason: collision with root package name */
    public int f201076b;

    /* renamed from: c, reason: collision with root package name */
    public Object f201077c;

    /* renamed from: d, reason: collision with root package name */
    public int f201078d;

    public b(int i16, int i17, int i18, Object obj) {
        this.f201075a = i16;
        this.f201076b = i17;
        this.f201078d = i18;
        this.f201077c = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        int i16 = this.f201075a;
        if (i16 != bVar.f201075a) {
            return false;
        }
        if (i16 == 8 && Math.abs(this.f201078d - this.f201076b) == 1 && this.f201078d == bVar.f201076b && this.f201076b == bVar.f201078d) {
            return true;
        }
        if (this.f201078d != bVar.f201078d || this.f201076b != bVar.f201076b) {
            return false;
        }
        Object obj2 = this.f201077c;
        if (obj2 != null) {
            if (!obj2.equals(bVar.f201077c)) {
                return false;
            }
        } else if (bVar.f201077c != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.f201075a * 31) + this.f201076b) * 31) + this.f201078d;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Integer.toHexString(System.identityHashCode(this)));
        sb6.append("[");
        int i16 = this.f201075a;
        sb6.append(i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb6.append(",s:");
        sb6.append(this.f201076b);
        sb6.append("c:");
        sb6.append(this.f201078d);
        sb6.append(",p:");
        sb6.append(this.f201077c);
        sb6.append("]");
        return sb6.toString();
    }
}
