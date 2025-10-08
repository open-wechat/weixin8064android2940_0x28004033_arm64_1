package ni5;

/* loaded from: classes14.dex */
public class c3 extends q3 implements ki5.u {

    /* renamed from: t */
    public final oh5.g f311634t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(u1 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(signature, "signature");
        oh5.i iVar = oh5.i.f319904e;
        this.f311634t = oh5.h.b(iVar, new a3(this));
        oh5.h.b(iVar, new b3(this));
    }

    @Override // ki5.v
    public ki5.q c() {
        return (z2) this.f311634t.getValue();
    }

    @Override // ki5.u
    public Object get(Object obj) {
        return ((z2) this.f311634t.getValue()).call(obj);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // ni5.q3
    public k3 r() {
        return (z2) this.f311634t.getValue();
    }

    @Override // ki5.v
    public ki5.t c() {
        return (z2) this.f311634t.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(u1 container, ti5.o1 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        oh5.i iVar = oh5.i.f319904e;
        this.f311634t = oh5.h.b(iVar, new a3(this));
        oh5.h.b(iVar, new b3(this));
    }
}
