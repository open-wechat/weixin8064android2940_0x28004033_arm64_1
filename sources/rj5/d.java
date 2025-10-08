package rj5;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class d extends f {

    /* renamed from: a, reason: collision with root package name */
    public final String f346663a;

    /* renamed from: b, reason: collision with root package name */
    public final String f346664b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String name, String desc) {
        super(null);
        o.g(name, "name");
        o.g(desc, "desc");
        this.f346663a = name;
        this.f346664b = desc;
    }

    @Override // rj5.f
    public String a() {
        return this.f346663a + ':' + this.f346664b;
    }

    @Override // rj5.f
    public String b() {
        return this.f346664b;
    }

    @Override // rj5.f
    public String c() {
        return this.f346663a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f346663a, dVar.f346663a) && o.b(this.f346664b, dVar.f346664b);
    }

    public int hashCode() {
        return (this.f346663a.hashCode() * 31) + this.f346664b.hashCode();
    }
}
