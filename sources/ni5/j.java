package ni5;

/* loaded from: classes14.dex */
public class j extends wi5.x {

    /* renamed from: a, reason: collision with root package name */
    public final u1 f311684a;

    public j(u1 container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f311684a = container;
    }

    @Override // ti5.o
    public Object a(ti5.o1 descriptor, Object obj) {
        oh5.f0 data = (oh5.f0) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(data, "data");
        int i16 = (descriptor.Y() != null ? 1 : 0) + (descriptor.a0() != null ? 1 : 0);
        boolean zX = descriptor.x();
        u1 u1Var = this.f311684a;
        if (zX) {
            if (i16 == 0) {
                return new b2(u1Var, descriptor);
            }
            if (i16 == 1) {
                return new e2(u1Var, descriptor);
            }
            if (i16 == 2) {
                return new h2(u1Var, descriptor);
            }
        } else {
            if (i16 == 0) {
                return new y2(u1Var, descriptor);
            }
            if (i16 == 1) {
                return new c3(u1Var, descriptor);
            }
            if (i16 == 2) {
                return new g3(u1Var, descriptor);
            }
        }
        throw new a4("Unsupported property: " + descriptor);
    }

    @Override // ti5.o
    public Object m(ti5.n0 descriptor, Object obj) {
        oh5.f0 data = (oh5.f0) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(data, "data");
        return new y1(this.f311684a, descriptor);
    }
}
