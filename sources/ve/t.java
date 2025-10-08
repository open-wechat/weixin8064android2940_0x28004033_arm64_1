package ve;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f381218a;

    /* renamed from: b, reason: collision with root package name */
    public final long f381219b;

    /* renamed from: c, reason: collision with root package name */
    public final long f381220c;

    /* renamed from: d, reason: collision with root package name */
    public final String f381221d;

    public t(String name, long j16, long j17, String permission) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(permission, "permission");
        this.f381218a = name;
        this.f381219b = j16;
        this.f381220c = j17;
        this.f381221d = permission;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f381218a);
        sb6.append(":[0x");
        wk5.a.a(16);
        String string = Long.toString(this.f381219b, 16);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", 0x");
        wk5.a.a(16);
        String string2 = Long.toString(this.f381220c, 16);
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        sb6.append(string2);
        sb6.append("), ");
        sb6.append(this.f381221d);
        return sb6.toString();
    }
}
