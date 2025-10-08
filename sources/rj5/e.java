package rj5;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class e extends f {

    /* renamed from: a, reason: collision with root package name */
    public final String f346665a;

    /* renamed from: b, reason: collision with root package name */
    public final String f346666b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String name, String desc) {
        super(null);
        o.g(name, "name");
        o.g(desc, "desc");
        this.f346665a = name;
        this.f346666b = desc;
    }

    @Override // rj5.f
    public String a() {
        return this.f346665a + this.f346666b;
    }

    @Override // rj5.f
    public String b() {
        return this.f346666b;
    }

    @Override // rj5.f
    public String c() {
        return this.f346665a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f346665a, eVar.f346665a) && o.b(this.f346666b, eVar.f346666b);
    }

    public int hashCode() {
        return (this.f346665a.hashCode() * 31) + this.f346666b.hashCode();
    }
}
