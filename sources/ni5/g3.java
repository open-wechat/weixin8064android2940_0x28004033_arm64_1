package ni5;

/* loaded from: classes14.dex */
public class g3 extends q3 implements di5.p {

    /* renamed from: t */
    public final oh5.g f311671t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(u1 container, ti5.o1 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        oh5.i iVar = oh5.i.f319904e;
        this.f311671t = oh5.h.b(iVar, new e3(this));
        oh5.h.b(iVar, new f3(this));
    }

    @Override // ki5.v
    public ki5.q c() {
        return (d3) this.f311671t.getValue();
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d3) this.f311671t.getValue()).call(obj, obj2);
    }

    @Override // ni5.q3
    public k3 r() {
        return (d3) this.f311671t.getValue();
    }
}
