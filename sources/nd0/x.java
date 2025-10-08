package nd0;

import android.os.Build;
import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class x {

    /* renamed from: a */
    public final w f310087a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i16 = v.f310084r;
        } else {
            int i17 = w.f310085b;
        }
    }

    public x(WindowInsets windowInsets) {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 30) {
            this.f310087a = new v(this, windowInsets);
            return;
        }
        if (i16 >= 29) {
            this.f310087a = new u(this, windowInsets);
        } else if (i16 >= 28) {
            this.f310087a = new t(this, windowInsets);
        } else {
            this.f310087a = new s(this, windowInsets);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        return f4.c.a(this.f310087a, ((x) obj).f310087a);
    }

    public int hashCode() {
        w wVar = this.f310087a;
        if (wVar == null) {
            return 0;
        }
        return wVar.hashCode();
    }

    public x(x xVar) {
        if (xVar != null) {
            w wVar = xVar.f310087a;
            int i16 = Build.VERSION.SDK_INT;
            if (i16 >= 30 && (wVar instanceof v)) {
                this.f310087a = new v(this, (v) wVar);
            } else if (i16 >= 29 && (wVar instanceof u)) {
                this.f310087a = new u(this, (u) wVar);
            } else if (i16 >= 28 && (wVar instanceof t)) {
                this.f310087a = new t(this, (t) wVar);
            } else if (wVar instanceof s) {
                this.f310087a = new s(this, (s) wVar);
            } else if (wVar instanceof r) {
                this.f310087a = new r(this, (r) wVar);
            } else {
                this.f310087a = new w(this);
            }
            wVar.e(this);
            return;
        }
        this.f310087a = new w(this);
    }
}
