package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k0 f34166d;

    public j0(k0 k0Var) {
        this.f34166d = k0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        vi.j.c(this.f34166d.f34168d.f34173e, "run check task", new Object[0]);
        if (!this.f34166d.f34168d.a()) {
            this.f34166d.f34168d.f34172d = 0;
            return;
        }
        l0 l0Var = this.f34166d.f34168d;
        if (l0Var.f34175g != -1) {
            int i16 = l0Var.f34172d;
            l0Var.f34172d = i16 + 1;
            l0 l0Var2 = this.f34166d.f34168d;
            if (i16 >= l0Var2.f34175g) {
                vi.j.c(l0Var2.f34173e, "paused polling check", new Object[0]);
                return;
            }
        }
        long jA = this.f34166d.f34168d.c().a();
        vi.j.c(this.f34166d.f34168d.f34173e, "need recheck: next " + jA, new Object[0]);
        this.f34166d.f34168d.d().postDelayed(this, jA);
    }
}
