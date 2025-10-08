package nd0;

import android.os.Build;
import android.view.View;

/* loaded from: classes12.dex */
public class w {

    /* renamed from: b */
    public static final /* synthetic */ int f310085b = 0;

    /* renamed from: a */
    public final x f310086a;

    static {
        int i16 = Build.VERSION.SDK_INT;
        (i16 >= 30 ? new p() : i16 >= 29 ? new o() : new n()).a().f310087a.a().f310087a.b().f310087a.c();
    }

    public w(x xVar) {
        this.f310086a = xVar;
    }

    public x a() {
        return this.f310086a;
    }

    public x b() {
        return this.f310086a;
    }

    public x c() {
        return this.f310086a;
    }

    public void d(View view) {
    }

    public void e(x xVar) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return m() == wVar.m() && l() == wVar.l() && f4.c.a(j(), wVar.j()) && f4.c.a(h(), wVar.h());
    }

    public l f(int i16) {
        return l.f310057e;
    }

    public l g() {
        return j();
    }

    public l h() {
        return l.f310057e;
    }

    public int hashCode() {
        return f4.c.b(Boolean.valueOf(m()), Boolean.valueOf(l()), j(), h());
    }

    public l i() {
        return j();
    }

    public l j() {
        return l.f310057e;
    }

    public l k() {
        return j();
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public void n(l[] lVarArr) {
    }

    public void o(l lVar) {
    }

    public void p(x xVar) {
    }

    public void q(l lVar) {
    }
}
