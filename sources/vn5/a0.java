package vn5;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public final class a0 extends AtomicBoolean implements rn5.s {

    /* renamed from: d */
    public final c0 f385099d;

    /* renamed from: e */
    public final wn5.o f385100e;

    public a0(c0 c0Var, wn5.o oVar) {
        this.f385099d = c0Var;
        this.f385100e = oVar;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385099d.f385110d.f394052e;
    }

    @Override // rn5.s
    public void c() {
        if (compareAndSet(false, true)) {
            wn5.o oVar = this.f385100e;
            c0 c0Var = this.f385099d;
            if (oVar.f394052e) {
                return;
            }
            synchronized (oVar) {
                List list = oVar.f394051d;
                if (!oVar.f394052e && list != null) {
                    boolean zRemove = list.remove(c0Var);
                    if (zRemove) {
                        c0Var.c();
                    }
                }
            }
        }
    }
}
