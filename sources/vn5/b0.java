package vn5;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public final class b0 extends AtomicBoolean implements rn5.s {

    /* renamed from: d */
    public final c0 f385102d;

    /* renamed from: e */
    public final co5.c f385103e;

    public b0(c0 c0Var, co5.c cVar) {
        this.f385102d = c0Var;
        this.f385103e = cVar;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385102d.f385110d.f394052e;
    }

    @Override // rn5.s
    public void c() {
        if (compareAndSet(false, true)) {
            this.f385103e.e(this.f385102d);
        }
    }
}
