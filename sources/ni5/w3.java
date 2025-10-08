package ni5;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes11.dex */
public final class w3 implements kotlin.jvm.internal.p {

    /* renamed from: h */
    public static final /* synthetic */ ki5.v[] f311799h = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(w3.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(w3.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* renamed from: d */
    public final kk5.o0 f311800d;

    /* renamed from: e */
    public final c4 f311801e;

    /* renamed from: f */
    public final c4 f311802f;

    /* renamed from: g */
    public final c4 f311803g;

    public w3(kk5.o0 type, di5.a aVar) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f311800d = type;
        c4 c4VarA = null;
        c4 c4Var = aVar instanceof c4 ? (c4) aVar : null;
        if (c4Var != null) {
            c4VarA = c4Var;
        } else if (aVar != null) {
            c4VarA = f4.a(aVar);
        }
        this.f311801e = c4VarA;
        this.f311802f = f4.a(new v3(this));
        this.f311803g = f4.a(new u3(this, aVar));
    }

    public boolean equals(Object obj) {
        if (obj instanceof w3) {
            w3 w3Var = (w3) obj;
            if (kotlin.jvm.internal.o.b(this.f311800d, w3Var.f311800d) && kotlin.jvm.internal.o.b(i(), w3Var.i()) && kotlin.jvm.internal.o.b(h(), w3Var.h())) {
                return true;
            }
        }
        return false;
    }

    public final ki5.e f(kk5.o0 o0Var) {
        kk5.o0 type;
        ti5.j jVarI = o0Var.w0().i();
        if (!(jVarI instanceof ti5.g)) {
            if (jVarI instanceof ti5.e2) {
                return new y3(null, (ti5.e2) jVarI);
            }
            if (jVarI instanceof ti5.d2) {
                throw new oh5.k("An operation is not implemented: Type alias classifiers are not yet supported");
            }
            return null;
        }
        Class clsK = o4.k((ti5.g) jVarI);
        if (clsK == null) {
            return null;
        }
        if (!clsK.isArray()) {
            if (kk5.z2.f(o0Var)) {
                return new k1(clsK);
            }
            Class cls = (Class) zi5.i.f445125b.get(clsK);
            if (cls != null) {
                clsK = cls;
            }
            return new k1(clsK);
        }
        kk5.l2 l2Var = (kk5.l2) ph5.n0.z0(o0Var.u0());
        if (l2Var == null || (type = l2Var.getType()) == null) {
            return new k1(clsK);
        }
        ki5.e eVarF = f(type);
        if (eVarF != null) {
            return new k1(Array.newInstance((Class<?>) ci5.a.b(mi5.b.a(eVarF)), 0).getClass());
        }
        throw new a4("Cannot determine classifier for array element type: " + this);
    }

    public List h() {
        ki5.v vVar = f311799h[1];
        Object objInvoke = this.f311803g.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public int hashCode() {
        int iHashCode = this.f311800d.hashCode() * 31;
        ki5.e eVarI = i();
        return ((iHashCode + (eVarI != null ? eVarI.hashCode() : 0)) * 31) + h().hashCode();
    }

    public ki5.e i() {
        ki5.v vVar = f311799h[0];
        return (ki5.e) this.f311802f.invoke();
    }

    public Type j() {
        c4 c4Var = this.f311801e;
        if (c4Var != null) {
            return (Type) c4Var.invoke();
        }
        return null;
    }

    public String toString() {
        return j4.f311690a.d(this.f311800d);
    }

    public /* synthetic */ w3(kk5.o0 o0Var, di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        this(o0Var, (i16 & 2) != 0 ? null : aVar);
    }
}
