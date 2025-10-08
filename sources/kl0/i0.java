package kl0;

import fl0.h3;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f291264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ au0.l0 f291265e;

    public i0(k0 k0Var, au0.l0 l0Var) {
        this.f291264d = k0Var;
        this.f291265e = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listDa = this.f291264d.da();
        k0 k0Var = this.f291264d;
        au0.l0 req = this.f291265e;
        synchronized (listDa) {
            Iterator it = k0Var.da().iterator();
            while (it.hasNext()) {
                ((h3) ((au0.i0) it.next())).getClass();
                kotlin.jvm.internal.o.g(req, "req");
            }
        }
    }
}
