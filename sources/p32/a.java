package p32;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f324076a;

    /* renamed from: b, reason: collision with root package name */
    public final String f324077b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f324078c;

    /* renamed from: d, reason: collision with root package name */
    public Object f324079d;

    public a(Object obj, String name, di5.a aVar) {
        o.g(name, "name");
        this.f324076a = obj;
        this.f324077b = name;
        this.f324078c = aVar;
    }

    @Override // p32.e
    public void a() {
    }

    public void b() {
    }

    public Object c() {
        Object obj = this.f324079d;
        return obj == null ? this.f324076a : obj;
    }

    public String toString() {
        return "name " + this.f324077b + " value " + this.f324079d + " dummyValue " + this.f324076a;
    }
}
