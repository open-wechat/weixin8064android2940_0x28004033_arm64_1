package wd1;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b2 f390577d;

    /* renamed from: e */
    public final /* synthetic */ b0 f390578e;

    public a0(b0 b0Var, b2 b2Var) {
        this.f390578e = b0Var;
        this.f390577d = b2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f390578e;
        b0Var.f390581f.removeView(b0Var.f390579d);
        c0 c0Var = b0Var.f390581f;
        c0Var.f390606t = true;
        Iterator it = ((t0.d) c0Var.f390604r).iterator();
        while (it.hasNext()) {
            ((c2) it.next()).a(b0Var.f390580e);
        }
        c0 c0Var2 = b0Var.f390581f;
        c0Var2.f390606t = false;
        if (!((t0.d) c0Var2.f390605s).isEmpty()) {
            c0 c0Var3 = b0Var.f390581f;
            ((t0.d) c0Var3.f390604r).removeAll(c0Var3.f390605s);
            ((t0.d) b0Var.f390581f.f390605s).clear();
        }
        b2 b2Var = this.f390577d;
        if (b2Var != null) {
            b2Var.m();
        }
    }
}
