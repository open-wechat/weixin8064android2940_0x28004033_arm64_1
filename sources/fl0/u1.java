package fl0;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class u1 implements rg.e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final u1 f231191a = new u1();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f231192b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f231193c;

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f231194d;

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f231195e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f231196f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f231197g;

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f231198h;

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f231199i;

    /* renamed from: j, reason: collision with root package name */
    public static final oh5.g f231200j;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f231192b = oh5.h.b(iVar, l1.f231106d);
        f231193c = oh5.h.b(iVar, f1.f231054d);
        f231194d = oh5.h.b(iVar, g1.f231061d);
        f231195e = oh5.h.b(iVar, q1.f231152d);
        f231196f = nl.o.j(false, 1, null);
        f231197g = oh5.h.b(iVar, r1.f231164d);
        f231198h = oh5.h.b(iVar, t1.f231182d);
        f231199i = oh5.h.b(iVar, h1.f231072d);
        f231200j = oh5.h.a(m1.f231115d);
    }

    public static final void a(u1 u1Var, di5.a aVar) {
        u1Var.getClass();
        if (System.currentTimeMillis() % 100 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BinderTracker", (String) aVar.invoke(), null);
        }
    }

    public static final Method b(u1 u1Var, Class cls, String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Object next;
        Method methodB;
        u1Var.getClass();
        kotlin.jvm.internal.o.g(cls, "<this>");
        Iterator it = ((ArrayList) li5.f.a(kotlin.jvm.internal.i0.a(cls))).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((ki5.g) next).getName(), str)) {
                break;
            }
        }
        ki5.g gVar = (ki5.g) next;
        if (gVar != null && (methodB = mi5.c.b(gVar)) != null) {
            return methodB;
        }
        if (clsArr == null) {
            Method method = cls.getMethod(str, new Class[0]);
            kotlin.jvm.internal.o.f(method, "getMethod(...)");
            return method;
        }
        Method method2 = cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        kotlin.jvm.internal.o.f(method2, "getMethod(...)");
        return method2;
    }

    public final Map c() {
        return (Map) f231199i.getValue();
    }

    @Override // rg.e2
    public void d() {
        u0 u0VarG = g();
        if (u0VarG.f231188a) {
            u0VarG.c().lock(new k1(u0VarG));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BinderTracker", "dump ProxyCalls: unsupported", null);
        }
        ((x0) f231198h.getValue()).getClass();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BinderTracker", "dump StubCalls: unsupported", null);
    }

    public final boolean e() {
        return ((Boolean) f231192b.getValue()).booleanValue();
    }

    @Override // rg.e2
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BinderTracker", "#clearStats", null);
        u0 u0VarG = g();
        if (u0VarG.f231188a) {
            u0VarG.c().lock(new i1(u0VarG));
        }
        ((x0) f231198h.getValue()).getClass();
    }

    public final u0 g() {
        return (u0) f231197g.getValue();
    }
}
