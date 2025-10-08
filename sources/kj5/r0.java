package kj5;

import java.util.Map;

/* loaded from: classes14.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k f290776a = new k(n.f290764e, null, false, false, 8, null);

    /* renamed from: b, reason: collision with root package name */
    public static final k f290777b;

    /* renamed from: c, reason: collision with root package name */
    public static final k f290778c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f290779d;

    static {
        n nVar = n.f290765f;
        f290777b = new k(nVar, null, false, false, 8, null);
        f290778c = new k(nVar, null, true, false, 8, null);
        lj5.a1 a1Var = lj5.a1.f298408a;
        String strF = a1Var.f("Object");
        String strE = a1Var.e("Predicate");
        String strE2 = a1Var.e("Function");
        String strE3 = a1Var.e("Consumer");
        String strE4 = a1Var.e("BiFunction");
        String strE5 = a1Var.e("BiConsumer");
        String strE6 = a1Var.e("UnaryOperator");
        String strG = a1Var.g("stream/Stream");
        String strG2 = a1Var.g("Optional");
        b1 b1Var = new b1();
        new a1(b1Var, a1Var.g("Iterator")).a("forEachRemaining", new p(strE3));
        new a1(b1Var, a1Var.f("Iterable")).a("spliterator", new v(a1Var));
        a1 a1Var2 = new a1(b1Var, a1Var.g("Collection"));
        a1Var2.a("removeIf", new w(strE));
        a1Var2.a("stream", new x(strG));
        a1Var2.a("parallelStream", new y(strG));
        new a1(b1Var, a1Var.g("List")).a("replaceAll", new z(strE6));
        a1 a1Var3 = new a1(b1Var, a1Var.g("Map"));
        a1Var3.a("forEach", new a0(strE5));
        a1Var3.a("putIfAbsent", new b0(strF));
        a1Var3.a("replace", new c0(strF));
        a1Var3.a("replace", new d0(strF));
        a1Var3.a("replaceAll", new e0(strE4));
        a1Var3.a("compute", new f0(strF, strE4));
        a1Var3.a("computeIfAbsent", new g0(strF, strE2));
        a1Var3.a("computeIfPresent", new h0(strF, strE4));
        a1Var3.a("merge", new i0(strF, strE4));
        a1 a1Var4 = new a1(b1Var, strG2);
        a1Var4.a("empty", new j0(strG2));
        a1Var4.a("of", new k0(strF, strG2));
        a1Var4.a("ofNullable", new l0(strF, strG2));
        a1Var4.a("get", new m0(strF));
        a1Var4.a("ifPresent", new n0(strE3));
        new a1(b1Var, a1Var.f("ref/Reference")).a("get", new o0(strF));
        new a1(b1Var, strE).a("test", new p0(strF));
        new a1(b1Var, a1Var.e("BiPredicate")).a("test", new q0(strF));
        new a1(b1Var, strE3).a("accept", new q(strF));
        new a1(b1Var, strE5).a("accept", new r(strF));
        new a1(b1Var, strE2).a("apply", new s(strF));
        new a1(b1Var, strE4).a("apply", new t(strF));
        new a1(b1Var, a1Var.e("Supplier")).a("get", new u(strF));
        f290779d = b1Var.f290712a;
    }
}
