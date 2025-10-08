package ni5;

/* loaded from: classes14.dex */
public final class e2 extends c3 implements ki5.l {

    /* renamed from: u */
    public final oh5.g f311647u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(u1 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(signature, "signature");
        this.f311647u = oh5.h.b(oh5.i.f319904e, new d2(this));
    }

    @Override // ki5.l
    public void F(Object obj, Object obj2) throws li5.a {
        ((c2) this.f311647u.getValue()).call(obj, obj2);
    }

    @Override // ki5.m
    public ki5.h b() {
        return (c2) this.f311647u.getValue();
    }

    @Override // ki5.l, ki5.m
    public ki5.k b() {
        return (c2) this.f311647u.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(u1 container, ti5.o1 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        this.f311647u = oh5.h.b(oh5.i.f319904e, new d2(this));
    }
}
