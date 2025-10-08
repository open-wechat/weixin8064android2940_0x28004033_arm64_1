package ni5;

import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* loaded from: classes14.dex */
public abstract class q3 extends k0 implements ki5.v {

    /* renamed from: s */
    public static final Object f311750s = new Object();

    /* renamed from: m */
    public final u1 f311751m;

    /* renamed from: n */
    public final String f311752n;

    /* renamed from: o */
    public final String f311753o;

    /* renamed from: p */
    public final Object f311754p;

    /* renamed from: q */
    public final oh5.g f311755q;

    /* renamed from: r */
    public final c4 f311756r;

    public q3(u1 u1Var, String str, String str2, ti5.o1 o1Var, Object obj) {
        this.f311751m = u1Var;
        this.f311752n = str;
        this.f311753o = str2;
        this.f311754p = obj;
        this.f311755q = oh5.h.b(oh5.i.f319904e, new p3(this));
        this.f311756r = new c4(o1Var, new o3(this));
    }

    public boolean equals(Object obj) {
        q3 q3VarC = o4.c(obj);
        return q3VarC != null && kotlin.jvm.internal.o.b(this.f311751m, q3VarC.f311751m) && kotlin.jvm.internal.o.b(this.f311752n, q3VarC.f311752n) && kotlin.jvm.internal.o.b(this.f311753o, q3VarC.f311753o) && kotlin.jvm.internal.o.b(this.f311754p, q3VarC.f311754p);
    }

    @Override // ki5.c
    public String getName() {
        return this.f311752n;
    }

    public int hashCode() {
        return (((this.f311751m.hashCode() * 31) + this.f311752n.hashCode()) * 31) + this.f311753o.hashCode();
    }

    @Override // ni5.k0
    public oi5.k i() {
        return r().i();
    }

    @Override // ki5.c
    public boolean isSuspend() {
        return false;
    }

    @Override // ni5.k0
    public u1 j() {
        return this.f311751m;
    }

    @Override // ni5.k0
    public oi5.k k() {
        r().getClass();
        return null;
    }

    @Override // ni5.k0
    public boolean o() {
        return !kotlin.jvm.internal.o.b(this.f311754p, kotlin.jvm.internal.e.NO_RECEIVER);
    }

    public final Member p() {
        if (!l().S()) {
            return null;
        }
        y yVarB = k4.f311706a.b(l());
        if (yVarB instanceof w) {
            w wVar = (w) yVarB;
            qj5.j jVar = wVar.f311792c;
            if ((jVar.f337642e & 16) == 16) {
                qj5.g gVar = jVar.f337647m;
                int i16 = gVar.f337628e;
                if ((i16 & 1) == 1) {
                    if ((i16 & 2) == 2) {
                        int i17 = gVar.f337629f;
                        pj5.g gVar2 = wVar.f311793d;
                        return this.f311751m.j(gVar2.getString(i17), gVar2.getString(gVar.f337630g));
                    }
                }
                return null;
            }
        }
        return (Field) this.f311755q.getValue();
    }

    @Override // ni5.k0
    /* renamed from: q */
    public ti5.o1 l() {
        Object objInvoke = this.f311756r.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "invoke(...)");
        return (ti5.o1) objInvoke;
    }

    public abstract k3 r();

    public String toString() {
        return j4.f311690a.c(l());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q3(u1 container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q3(u1 container, ti5.o1 descriptor) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        String strH = descriptor.getName().h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        this(container, strH, k4.f311706a.b(descriptor).a(), descriptor, kotlin.jvm.internal.e.NO_RECEIVER);
    }
}
