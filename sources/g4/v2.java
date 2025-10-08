package g4;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class v2 {

    /* renamed from: a */
    public final t2 f235962a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i16 = s2.f235946q;
        } else {
            int i17 = t2.f235950b;
        }
    }

    public v2(WindowInsets windowInsets) {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 30) {
            this.f235962a = new s2(this, windowInsets);
            return;
        }
        if (i16 >= 29) {
            this.f235962a = new r2(this, windowInsets);
        } else if (i16 >= 28) {
            this.f235962a = new q2(this, windowInsets);
        } else {
            this.f235962a = new p2(this, windowInsets);
        }
    }

    public static v2 h(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        v2 v2Var = new v2(windowInsets);
        if (view != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.b(view)) {
                v2 v2VarA = e1.a(view);
                t2 t2Var = v2Var.f235962a;
                t2Var.s(v2VarA);
                t2Var.d(view.getRootView());
            }
        }
        return v2Var;
    }

    public x3.d a(int i16) {
        return this.f235962a.g(i16);
    }

    public int b() {
        return this.f235962a.l().f419671d;
    }

    public int c() {
        return this.f235962a.l().f419668a;
    }

    public int d() {
        return this.f235962a.l().f419670c;
    }

    public int e() {
        return this.f235962a.l().f419669b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        return f4.c.a(this.f235962a, ((v2) obj).f235962a);
    }

    public v2 f(int i16, int i17, int i18, int i19) {
        int i26 = Build.VERSION.SDK_INT;
        n2 m2Var = i26 >= 30 ? new m2(this) : i26 >= 29 ? new l2(this) : new k2(this);
        m2Var.d(x3.d.a(i16, i17, i18, i19));
        return m2Var.b();
    }

    public WindowInsets g() {
        t2 t2Var = this.f235962a;
        if (t2Var instanceof o2) {
            return ((o2) t2Var).f235929c;
        }
        return null;
    }

    public int hashCode() {
        t2 t2Var = this.f235962a;
        if (t2Var == null) {
            return 0;
        }
        return t2Var.hashCode();
    }

    public v2(v2 v2Var) {
        if (v2Var != null) {
            t2 t2Var = v2Var.f235962a;
            int i16 = Build.VERSION.SDK_INT;
            if (i16 >= 30 && (t2Var instanceof s2)) {
                this.f235962a = new s2(this, (s2) t2Var);
            } else if (i16 >= 29 && (t2Var instanceof r2)) {
                this.f235962a = new r2(this, (r2) t2Var);
            } else if (i16 >= 28 && (t2Var instanceof q2)) {
                this.f235962a = new q2(this, (q2) t2Var);
            } else if (t2Var instanceof p2) {
                this.f235962a = new p2(this, (p2) t2Var);
            } else if (t2Var instanceof o2) {
                this.f235962a = new o2(this, (o2) t2Var);
            } else {
                this.f235962a = new t2(this);
            }
            t2Var.e(this);
            return;
        }
        this.f235962a = new t2(this);
    }
}
