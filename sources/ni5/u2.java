package ni5;

import java.io.IOException;
import java.lang.reflect.Type;

/* loaded from: classes14.dex */
public final class u2 implements ki5.o {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f311777h = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(u2.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(u2.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* renamed from: d, reason: collision with root package name */
    public final k0 f311778d;

    /* renamed from: e, reason: collision with root package name */
    public final int f311779e;

    /* renamed from: f, reason: collision with root package name */
    public final ki5.n f311780f;

    /* renamed from: g, reason: collision with root package name */
    public final c4 f311781g;

    public u2(k0 callable, int i16, ki5.n kind, di5.a computeDescriptor) {
        kotlin.jvm.internal.o.g(callable, "callable");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(computeDescriptor, "computeDescriptor");
        this.f311778d = callable;
        this.f311779e = i16;
        this.f311780f = kind;
        this.f311781g = f4.a(computeDescriptor);
        f4.a(new s2(this));
    }

    public static final Type f(u2 u2Var, Type... typeArr) {
        u2Var.getClass();
        int length = typeArr.length;
        if (length != 0) {
            return length != 1 ? new r2(typeArr) : (Type) ph5.z.g0(typeArr);
        }
        throw new ci5.b("Expected at least 1 type for compound type");
    }

    public boolean equals(Object obj) {
        if (obj instanceof u2) {
            u2 u2Var = (u2) obj;
            if (kotlin.jvm.internal.o.b(this.f311778d, u2Var.f311778d)) {
                if (this.f311779e == u2Var.f311779e) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getName() {
        ti5.x0 x0VarH = h();
        ti5.x0 x0Var = x0VarH instanceof ti5.l2 ? (ti5.l2) x0VarH : null;
        if (x0Var == null || ((wi5.s1) x0Var).e().h0()) {
            return null;
        }
        sj5.g name = ((wi5.v) x0Var).getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        if (name.f356878e) {
            return null;
        }
        return name.h();
    }

    public final ti5.l1 h() {
        ki5.v vVar = f311777h[0];
        Object objInvoke = this.f311781g.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return (ti5.l1) objInvoke;
    }

    public int hashCode() {
        return (this.f311778d.hashCode() * 31) + Integer.hashCode(this.f311779e);
    }

    public ki5.w i() {
        kk5.o0 type = h().getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        return new w3(type, new t2(this));
    }

    public boolean j() {
        ti5.l1 l1VarH = h();
        ti5.l2 l2Var = l1VarH instanceof ti5.l2 ? (ti5.l2) l1VarH : null;
        if (l2Var != null) {
            return ak5.f.a(l2Var);
        }
        return false;
    }

    public boolean k() {
        ti5.l1 l1VarH = h();
        return (l1VarH instanceof ti5.l2) && ((wi5.s1) ((ti5.l2) l1VarH)).f392421p != null;
    }

    public String toString() throws IOException {
        String strB;
        j4 j4Var = j4.f311690a;
        StringBuilder sb6 = new StringBuilder();
        int iOrdinal = this.f311780f.ordinal();
        if (iOrdinal == 0) {
            sb6.append("instance parameter");
        } else if (iOrdinal == 1) {
            sb6.append("extension receiver parameter");
        } else if (iOrdinal == 2) {
            sb6.append("parameter #" + this.f311779e + ' ' + getName());
        }
        sb6.append(" of ");
        ti5.d dVarL = this.f311778d.l();
        if (dVarL instanceof ti5.o1) {
            strB = j4Var.c((ti5.o1) dVarL);
        } else {
            if (!(dVarL instanceof ti5.n0)) {
                throw new IllegalStateException(("Illegal callable: " + dVarL).toString());
            }
            strB = j4Var.b((ti5.n0) dVarL);
        }
        sb6.append(strB);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
