package gj5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk5.c2;
import kk5.x2;
import ti5.j2;
import ti5.s1;
import ti5.s2;
import ti5.u1;
import ti5.v2;
import ti5.y2;

/* loaded from: classes14.dex */
public final class r extends wi5.s implements ej5.c {
    public final m1 A;
    public final ui5.k B;
    public final jk5.x C;

    /* renamed from: n, reason: collision with root package name */
    public final fj5.l f247673n;

    /* renamed from: o, reason: collision with root package name */
    public final jj5.g f247674o;

    /* renamed from: p, reason: collision with root package name */
    public final ti5.g f247675p;

    /* renamed from: q, reason: collision with root package name */
    public final fj5.l f247676q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f247677r;

    /* renamed from: s, reason: collision with root package name */
    public final ti5.h f247678s;

    /* renamed from: t, reason: collision with root package name */
    public final ti5.t0 f247679t;

    /* renamed from: u, reason: collision with root package name */
    public final y2 f247680u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f247681v;

    /* renamed from: w, reason: collision with root package name */
    public final m f247682w;

    /* renamed from: x, reason: collision with root package name */
    public final e0 f247683x;

    /* renamed from: y, reason: collision with root package name */
    public final u1 f247684y;

    /* renamed from: z, reason: collision with root package name */
    public final dk5.m f247685z;

    static {
        ph5.z.y0(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    public /* synthetic */ r(fj5.l lVar, ti5.m mVar, jj5.g gVar, ti5.g gVar2, int i16, kotlin.jvm.internal.i iVar) {
        this(lVar, mVar, gVar, (i16 & 8) != 0 ? null : gVar2);
    }

    @Override // wi5.e, ti5.g
    public dk5.s A() {
        return this.f247685z;
    }

    @Override // wi5.s0
    public dk5.s N(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        u1 u1Var = this.f247684y;
        u1Var.getClass();
        ak5.f.j(u1Var.f364919a);
        return (e0) ((dk5.s) jk5.b0.a(u1Var.f364922d, u1Var, u1.f364918f[0]));
    }

    @Override // ti5.g
    public Collection P() {
        return (List) ((jk5.o) this.f247683x.f247596q).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Collection, ph5.p0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    @Override // ti5.g
    public Collection R() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class[] clsArr;
        ti5.t0 t0Var = ti5.t0.f364910f;
        ?? arrayList = ph5.p0.f327427d;
        if (this.f247679t != t0Var) {
            return arrayList;
        }
        hj5.a aVarA = hj5.b.a(x2.f291227e, false, false, null, 7, null);
        Class clazz = ((zi5.x) this.f247674o).f445152a;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        zi5.c cVar = zi5.d.f445113a;
        if (cVar == null) {
            try {
                cVar = new zi5.c(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
            } catch (NoSuchMethodException unused) {
                cVar = new zi5.c(null, null, null, null);
            }
            zi5.d.f445113a = cVar;
        }
        Method method = cVar.f445109b;
        if (method == null) {
            clsArr = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr != null) {
            arrayList = new ArrayList(clsArr.length);
            for (Class cls : clsArr) {
                arrayList.add(new zi5.z(cls));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ti5.j jVarI = this.f247676q.f229904e.e((jj5.j) it.next(), aVarA).w0().i();
            ti5.g gVar = jVarI instanceof ti5.g ? (ti5.g) jVarI : null;
            if (gVar != null) {
                arrayList2.add(gVar);
            }
        }
        return ph5.n0.D0(arrayList2, new o());
    }

    @Override // ti5.g
    public j2 b0() {
        return null;
    }

    @Override // ti5.r0
    public boolean d0() {
        return false;
    }

    @Override // ti5.g, ti5.r0
    public ti5.t0 f() {
        return this.f247679t;
    }

    @Override // ti5.g
    public boolean f0() {
        return false;
    }

    @Override // ti5.j
    public c2 g() {
        return this.f247682w;
    }

    @Override // ti5.g
    public boolean g0() {
        return false;
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        return this.B;
    }

    @Override // ti5.g, ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 g0Var = ti5.f0.f364865a;
        y2 y2Var = this.f247680u;
        if (kotlin.jvm.internal.o.b(y2Var, g0Var)) {
            Class<?> declaringClass = ((zi5.x) this.f247674o).f445152a.getDeclaringClass();
            if ((declaringClass != null ? new zi5.x(declaringClass) : null) == null) {
                ti5.g0 g0Var2 = cj5.d0.f24264a;
                kotlin.jvm.internal.o.d(g0Var2);
                return g0Var2;
            }
        }
        return cj5.h1.a(y2Var);
    }

    @Override // ti5.g
    public boolean isInline() {
        return false;
    }

    @Override // ti5.g
    public ti5.h j() {
        return this.f247678s;
    }

    @Override // ti5.g
    public boolean j0() {
        return false;
    }

    @Override // ti5.r0
    public boolean k0() {
        return false;
    }

    @Override // ti5.g, ti5.k
    public List l() {
        return (List) ((jk5.o) this.C).invoke();
    }

    @Override // ti5.g
    public dk5.s m0() {
        return this.A;
    }

    @Override // ti5.k
    public boolean q() {
        return this.f247681v;
    }

    @Override // ti5.g
    public ti5.f t() {
        return null;
    }

    @Override // ti5.g
    public boolean t0() {
        return false;
    }

    public String toString() {
        return "Lazy Java class " + ak5.f.h(this);
    }

    @Override // wi5.e, ti5.g
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public e0 B() {
        dk5.s sVarB = super.B();
        kotlin.jvm.internal.o.e(sVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (e0) sVarB;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(fj5.l outerContext, ti5.m containingDeclaration, jj5.g jClass, ti5.g gVar) {
        ti5.t0 t0VarA;
        kotlin.jvm.internal.o.g(outerContext, "outerContext");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(jClass, "jClass");
        fj5.d dVar = outerContext.f229900a;
        zi5.x xVar = (zi5.x) jClass;
        super(dVar.f229866a, containingDeclaration, xVar.f(), ((yi5.m) dVar.f229875j).a(jClass), false);
        this.f247673n = outerContext;
        this.f247674o = jClass;
        this.f247675p = gVar;
        fj5.l lVarA = fj5.c.a(outerContext, this, jClass, 0, 4, null);
        this.f247676q = lVarA;
        fj5.d dVar2 = lVarA.f229900a;
        ((dj5.m) dVar2.f229872g).getClass();
        this.f247677r = oh5.h.a(new p(this));
        boolean zH = xVar.h();
        Class cls = xVar.f445152a;
        this.f247678s = zH ? ti5.h.f364888h : cls.isInterface() ? ti5.h.f364885e : xVar.i() ? ti5.h.f364886f : ti5.h.f364884d;
        if (xVar.h() || xVar.i()) {
            t0VarA = ti5.t0.f364909e;
        } else {
            t0VarA = ti5.t0.f364908d.a(xVar.k(), xVar.k() || Modifier.isAbstract(cls.getModifiers()) || cls.isInterface(), !Modifier.isFinal(cls.getModifiers()));
        }
        this.f247679t = t0VarA;
        int modifiers = cls.getModifiers();
        this.f247680u = Modifier.isPublic(modifiers) ? v2.f364924c : Modifier.isPrivate(modifiers) ? s2.f364907c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? xi5.c.f424048c : xi5.b.f424047c : xi5.a.f424046c;
        Class<?> declaringClass = cls.getDeclaringClass();
        this.f247681v = ((declaringClass != null ? new zi5.x(declaringClass) : null) == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
        this.f247682w = new m(this);
        e0 e0Var = new e0(lVarA, this, jClass, gVar != null, null);
        this.f247683x = e0Var;
        s1 s1Var = u1.f364917e;
        lk5.l lVar = ((lk5.v) dVar2.f229886u).f298640c;
        q qVar = new q(this);
        jk5.c0 c0Var = dVar2.f229866a;
        this.f247684y = s1Var.a(this, c0Var, lVar, qVar);
        this.f247685z = new dk5.m(e0Var);
        this.A = new m1(lVarA, jClass, this);
        this.B = fj5.i.a(lVarA, jClass);
        this.C = ((jk5.u) c0Var).b(new n(this));
    }
}
