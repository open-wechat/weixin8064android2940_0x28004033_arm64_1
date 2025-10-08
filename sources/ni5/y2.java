package ni5;

/* loaded from: classes14.dex */
public class y2 extends q3 implements ki5.s {

    /* renamed from: t */
    public final oh5.g f311820t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(u1 container, ti5.o1 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        oh5.i iVar = oh5.i.f319904e;
        this.f311820t = oh5.h.b(iVar, new w2(this));
        oh5.h.b(iVar, new x2(this));
    }

    @Override // ki5.v
    public ki5.q c() {
        return (v2) this.f311820t.getValue();
    }

    @Override // ki5.s
    public Object get() {
        return ((v2) this.f311820t.getValue()).call(new Object[0]);
    }

    @Override // di5.a
    public Object invoke() {
        return get();
    }

    @Override // ni5.q3
    public k3 r() {
        return (v2) this.f311820t.getValue();
    }

    @Override // ki5.v
    public ki5.r c() {
        return (v2) this.f311820t.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(u1 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(signature, "signature");
        oh5.i iVar = oh5.i.f319904e;
        this.f311820t = oh5.h.b(iVar, new w2(this));
        oh5.h.b(iVar, new x2(this));
    }
}
