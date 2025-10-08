package ni5;

/* loaded from: classes11.dex */
public final class y3 implements ki5.x, l1 {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f311821g = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(y3.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};

    /* renamed from: d, reason: collision with root package name */
    public final ti5.e2 f311822d;

    /* renamed from: e, reason: collision with root package name */
    public final c4 f311823e;

    /* renamed from: f, reason: collision with root package name */
    public final z3 f311824f;

    public y3(z3 z3Var, ti5.e2 descriptor) {
        Class cls;
        k1 k1VarC;
        Object objD;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        this.f311822d = descriptor;
        this.f311823e = f4.a(new x3(this));
        if (z3Var == null) {
            ti5.m mVarE = descriptor.e();
            kotlin.jvm.internal.o.f(mVarE, "getContainingDeclaration(...)");
            if (mVarE instanceof ti5.g) {
                objD = c((ti5.g) mVarE);
            } else {
                if (!(mVarE instanceof ti5.d)) {
                    throw new a4("Unknown type parameter container: " + mVarE);
                }
                ti5.m mVarE2 = ((ti5.d) mVarE).e();
                kotlin.jvm.internal.o.f(mVarE2, "getContainingDeclaration(...)");
                if (mVarE2 instanceof ti5.g) {
                    k1VarC = c((ti5.g) mVarE2);
                } else {
                    ik5.a0 a0Var = mVarE instanceof ik5.a0 ? (ik5.a0) mVarE : null;
                    if (a0Var == null) {
                        throw new a4("Non-class callable descriptor must be deserialized: " + mVarE);
                    }
                    ik5.z zVarX = a0Var.X();
                    lj5.b0 b0Var = zVarX instanceof lj5.b0 ? (lj5.b0) zVarX : null;
                    Object obj = b0Var != null ? b0Var.f298412d : null;
                    yi5.g gVar = obj instanceof yi5.g ? (yi5.g) obj : null;
                    if (gVar == null || (cls = gVar.f437112a) == null) {
                        throw new a4("Container of deserialized member is not resolved: " + a0Var);
                    }
                    ki5.d dVarA = kotlin.jvm.internal.i0.a(cls);
                    kotlin.jvm.internal.o.e(dVarA, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    k1VarC = (k1) dVarA;
                }
                objD = mVarE.D(new j(k1VarC), oh5.f0.f319900a);
            }
            kotlin.jvm.internal.o.d(objD);
            z3Var = (z3) objD;
        }
        this.f311824f = z3Var;
    }

    public String b() {
        String strH = this.f311822d.getName().h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        return strH;
    }

    public final k1 c(ti5.g gVar) {
        Class clsK = o4.k(gVar);
        k1 k1Var = (k1) (clsK != null ? kotlin.jvm.internal.i0.a(clsK) : null);
        if (k1Var != null) {
            return k1Var;
        }
        throw new a4("Type parameter container is not resolved: " + gVar.e());
    }

    public boolean equals(Object obj) {
        if (obj instanceof y3) {
            y3 y3Var = (y3) obj;
            if (kotlin.jvm.internal.o.b(this.f311824f, y3Var.f311824f) && kotlin.jvm.internal.o.b(b(), y3Var.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // ni5.l1
    public ti5.j h() {
        return this.f311822d;
    }

    public int hashCode() {
        return (this.f311824f.hashCode() * 31) + b().hashCode();
    }

    public String toString() {
        ki5.a0 a0Var;
        StringBuilder sb6 = new StringBuilder();
        int iOrdinal = this.f311822d.r().ordinal();
        if (iOrdinal == 0) {
            a0Var = ki5.a0.f290478d;
        } else if (iOrdinal == 1) {
            a0Var = ki5.a0.f290479e;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            a0Var = ki5.a0.f290480f;
        }
        int iOrdinal2 = a0Var.ordinal();
        if (iOrdinal2 == 1) {
            sb6.append("in ");
        } else if (iOrdinal2 == 2) {
            sb6.append("out ");
        }
        sb6.append(b());
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
