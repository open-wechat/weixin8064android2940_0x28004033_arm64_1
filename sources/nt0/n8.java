package nt0;

/* loaded from: classes9.dex */
public final class n8 {

    /* renamed from: b */
    public static volatile n8 f314346b;

    /* renamed from: a */
    public final e f314347a = new e();

    public n8() {
        com.tencent.mm.modelbase.u2.f66714o = new m8(this);
    }

    public static boolean a() {
        return rg0.j1.a();
    }

    public static e b() {
        return d().f314347a;
    }

    public static l7 c() {
        com.tencent.mm.app.n7 n7Var = com.tencent.mm.app.n7.f50963f;
        if (n7Var.f50972e == null) {
            n7Var.f50972e = com.tencent.mm.booter.b.d();
        }
        return n7Var.f50972e;
    }

    public static n8 d() {
        if (f314346b == null) {
            synchronized (n8.class) {
                if (f314346b == null) {
                    f314346b = new n8();
                }
            }
        }
        return f314346b;
    }

    public static com.tencent.mm.modelbase.s1 e() {
        rg0.j1.i();
        return rg0.j1.n().f345592b;
    }

    public static w7 f() {
        com.tencent.mm.app.n7 n7Var = com.tencent.mm.app.n7.f50963f;
        return ((ur.c1) bv4.n0.c(ur.c1.class)).aa();
    }

    public static com.tencent.mm.storage.n2 g() {
        rg0.j1.i();
        return rg0.j1.u().f345454a;
    }

    public static boolean h() {
        return rg0.j1.b().n();
    }

    public static void i() {
        rg0.m.o();
    }
}
