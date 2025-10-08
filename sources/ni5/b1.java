package ni5;

import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kk5.o0 f311624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f311625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k1 f311626f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(kk5.o0 o0Var, f1 f1Var, k1 k1Var) {
        super(0);
        this.f311624d = o0Var;
        this.f311625e = f1Var;
        this.f311626f = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        ti5.j jVarI = this.f311624d.w0().i();
        if (!(jVarI instanceof ti5.g)) {
            throw new a4("Supertype not a class: " + jVarI);
        }
        Class clsK = o4.k((ti5.g) jVarI);
        f1 f1Var = this.f311625e;
        if (clsK == null) {
            throw new a4("Unsupported superclass of " + f1Var + ": " + jVarI);
        }
        k1 k1Var = this.f311626f;
        boolean zB = kotlin.jvm.internal.o.b(k1Var.f311700e.getSuperclass(), clsK);
        Class cls = k1Var.f311700e;
        if (zB) {
            Type genericSuperclass = cls.getGenericSuperclass();
            kotlin.jvm.internal.o.d(genericSuperclass);
            return genericSuperclass;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.o.f(interfaces, "getInterfaces(...)");
        int iS = ph5.z.S(interfaces, clsK);
        if (iS >= 0) {
            Type type = cls.getGenericInterfaces()[iS];
            kotlin.jvm.internal.o.d(type);
            return type;
        }
        throw new a4("No superclass of " + f1Var + " in Java reflection for " + jVarI);
    }
}
