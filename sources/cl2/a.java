package cl2;

import wq4.vx0;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f24661a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24662b;

    /* renamed from: c, reason: collision with root package name */
    public vx0 f24663c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24664d;

    public a(int i16, String name, vx0 page, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(page, "page");
        this.f24661a = i16;
        this.f24662b = name;
        this.f24663c = page;
        this.f24664d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24661a == aVar.f24661a && kotlin.jvm.internal.o.b(this.f24662b, aVar.f24662b) && kotlin.jvm.internal.o.b(this.f24663c, aVar.f24663c) && this.f24664d == aVar.f24664d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f24661a) * 31) + this.f24662b.hashCode()) * 31) + this.f24663c.hashCode()) * 31) + Boolean.hashCode(this.f24664d);
    }

    public String toString() {
        return "CachePage(type=" + this.f24661a + ", name=" + this.f24662b + ", page=" + this.f24663c + ", read=" + this.f24664d + ')';
    }
}
