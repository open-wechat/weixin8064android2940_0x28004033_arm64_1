package sj5;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.b1;
import ph5.d0;
import ph5.q1;
import ph5.z;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f356888a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final c f356889b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f356890c;

    /* renamed from: d, reason: collision with root package name */
    public static final c f356891d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f356892e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f356893f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f356894g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f356895h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f356896i;

    /* renamed from: j, reason: collision with root package name */
    public static final b f356897j;

    /* renamed from: k, reason: collision with root package name */
    public static final b f356898k;

    /* renamed from: l, reason: collision with root package name */
    public static final b f356899l;

    /* renamed from: m, reason: collision with root package name */
    public static final b f356900m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f356901n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f356902o;

    /* renamed from: p, reason: collision with root package name */
    public static final Set f356903p;

    /* renamed from: q, reason: collision with root package name */
    public static final Set f356904q;

    /* renamed from: r, reason: collision with root package name */
    public static final b f356905r;

    /* renamed from: s, reason: collision with root package name */
    public static final b f356906s;

    /* renamed from: t, reason: collision with root package name */
    public static final b f356907t;

    /* renamed from: u, reason: collision with root package name */
    public static final b f356908u;

    static {
        c cVar = new c("kotlin");
        f356889b = cVar;
        c cVarC = cVar.c(g.k("reflect"));
        f356890c = cVarC;
        c cVarC2 = cVar.c(g.k("collections"));
        f356891d = cVarC2;
        c cVarC3 = cVar.c(g.k("ranges"));
        f356892e = cVarC3;
        cVar.c(g.k("jvm")).c(g.k("internal"));
        c cVarC4 = cVar.c(g.k("annotation"));
        f356893f = cVarC4;
        c cVarC5 = cVar.c(g.k("internal"));
        cVarC5.c(g.k("ir"));
        c cVarC6 = cVar.c(g.k("coroutines"));
        f356894g = cVarC6;
        f356895h = cVar.c(g.k("enums"));
        cVar.c(g.k("contracts"));
        cVar.c(g.k("concurrent"));
        cVar.c(g.k("test"));
        z.y0(new c[]{cVar, cVarC2, cVarC3, cVarC4, cVarC, cVarC5, cVarC6});
        k.a("Nothing");
        k.a("Unit");
        k.a("Any");
        k.a("Enum");
        k.a("Annotation");
        f356896i = k.a("Array");
        b bVarA = k.a("Boolean");
        b bVarA2 = k.a("Char");
        b bVarA3 = k.a("Byte");
        b bVarA4 = k.a("Short");
        b bVarA5 = k.a("Int");
        b bVarA6 = k.a("Long");
        b bVarA7 = k.a("Float");
        b bVarA8 = k.a("Double");
        f356897j = k.g(bVarA3);
        f356898k = k.g(bVarA4);
        f356899l = k.g(bVarA5);
        f356900m = k.g(bVarA6);
        k.a("CharSequence");
        f356901n = k.a("String");
        k.a("Throwable");
        k.a("Cloneable");
        k.f("KProperty");
        k.f("KMutableProperty");
        k.f("KProperty0");
        k.f("KMutableProperty0");
        k.f("KProperty1");
        k.f("KMutableProperty1");
        k.f("KProperty2");
        k.f("KMutableProperty2");
        f356902o = k.f("KFunction");
        k.f("KClass");
        k.f("KCallable");
        k.f("KType");
        k.a("Comparable");
        k.a("Number");
        k.a("Function");
        Set setY0 = z.y0(new b[]{bVarA, bVarA2, bVarA3, bVarA4, bVarA5, bVarA6, bVarA7, bVarA8});
        f356903p = setY0;
        int iC = b1.c(d0.q(setY0, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Object obj : setY0) {
            g gVarJ = ((b) obj).j();
            o.f(gVarJ, "getShortClassName(...)");
            linkedHashMap.put(obj, k.d(gVarJ));
        }
        k.c(linkedHashMap);
        Set setY02 = z.y0(new b[]{f356897j, f356898k, f356899l, f356900m});
        f356904q = setY02;
        int iC2 = b1.c(d0.q(setY02, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC2 >= 16 ? iC2 : 16);
        for (Object obj2 : setY02) {
            g gVarJ2 = ((b) obj2).j();
            o.f(gVarJ2, "getShortClassName(...)");
            linkedHashMap2.put(obj2, k.d(gVarJ2));
        }
        k.c(linkedHashMap2);
        q1.h(q1.g(f356903p, f356904q), f356901n);
        c cVar2 = f356894g;
        g gVarK = g.k("Continuation");
        if (cVar2 == null) {
            b.a(3);
            throw null;
        }
        c.j(gVarK);
        k.b("Iterator");
        k.b("Iterable");
        k.b("Collection");
        k.b("List");
        k.b("ListIterator");
        k.b("Set");
        b bVarB = k.b("Map");
        k.b("MutableIterator");
        k.b("CharIterator");
        k.b("MutableIterable");
        k.b("MutableCollection");
        f356905r = k.b("MutableList");
        k.b("MutableListIterator");
        f356906s = k.b("MutableSet");
        b bVarB2 = k.b("MutableMap");
        f356907t = bVarB2;
        bVarB.d(g.k("Entry"));
        bVarB2.d(g.k("MutableEntry"));
        k.a("Result");
        k.e("IntRange");
        k.e("LongRange");
        k.e("CharRange");
        c cVar3 = f356893f;
        g gVarK2 = g.k("AnnotationRetention");
        if (cVar3 == null) {
            b.a(3);
            throw null;
        }
        c.j(gVarK2);
        c.j(g.k("AnnotationTarget"));
        k.a("DeprecationLevel");
        f356908u = new b(f356895h, g.k("EnumEntries"));
    }
}
