package ht4;

import android.os.Looper;
import com.tencent.mm.storage.o3;

/* loaded from: classes7.dex */
public abstract class y0 {

    /* renamed from: c, reason: collision with root package name */
    public final t0 f264851c = new v0(this);

    public void a(x0 x0Var) {
        if (x0Var != null) {
            this.f264851c.a(x0Var, Looper.getMainLooper());
        }
    }

    public void b(int i16, y0 y0Var, Object obj) {
        w0 w0Var = new w0(this, i16, y0Var, obj, null);
        t0 t0Var = this.f264851c;
        t0Var.d(w0Var);
        t0Var.c();
    }

    public boolean c() {
        return this instanceof o3;
    }

    public void d(w0 w0Var) {
    }

    public void e(x0 x0Var) {
        if (x0Var != null) {
            this.f264851c.j(x0Var);
        }
    }

    public abstract boolean f();
}
