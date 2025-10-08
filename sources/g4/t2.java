package g4;

import android.os.Build;
import android.view.View;

/* loaded from: classes12.dex */
public class t2 {

    /* renamed from: b */
    public static final /* synthetic */ int f235950b = 0;

    /* renamed from: a */
    public final v2 f235951a;

    static {
        int i16 = Build.VERSION.SDK_INT;
        (i16 >= 30 ? new m2() : i16 >= 29 ? new l2() : new k2()).b().f235962a.a().f235962a.b().f235962a.c();
    }

    public t2(v2 v2Var) {
        this.f235951a = v2Var;
    }

    public v2 a() {
        return this.f235951a;
    }

    public v2 b() {
        return this.f235951a;
    }

    public v2 c() {
        return this.f235951a;
    }

    public void d(View view) {
    }

    public void e(v2 v2Var) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) obj;
        return o() == t2Var.o() && n() == t2Var.n() && f4.c.a(l(), t2Var.l()) && f4.c.a(j(), t2Var.j()) && f4.c.a(f(), t2Var.f());
    }

    public p f() {
        return null;
    }

    public x3.d g(int i16) {
        return x3.d.f419667e;
    }

    public x3.d h(int i16) {
        if ((i16 & 8) == 0) {
            return x3.d.f419667e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public int hashCode() {
        return f4.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), l(), j(), f());
    }

    public x3.d i() {
        return l();
    }

    public x3.d j() {
        return x3.d.f419667e;
    }

    public x3.d k() {
        return l();
    }

    public x3.d l() {
        return x3.d.f419667e;
    }

    public x3.d m() {
        return l();
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i16) {
        return true;
    }

    public void q(x3.d[] dVarArr) {
    }

    public void r(x3.d dVar) {
    }

    public void s(v2 v2Var) {
    }

    public void t(x3.d dVar) {
    }
}
