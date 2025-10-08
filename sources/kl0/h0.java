package kl0;

import fl0.h3;
import fl0.i3;
import fl0.k3;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f291261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ au0.l0 f291262e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f291263f;

    public h0(k0 k0Var, au0.l0 l0Var, long j16) {
        this.f291261d = k0Var;
        this.f291262e = l0Var;
        this.f291263f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listDa = this.f291261d.da();
        k0 k0Var = this.f291261d;
        au0.l0 req = this.f291262e;
        long j16 = this.f291263f;
        synchronized (listDa) {
            Iterator it = k0Var.da().iterator();
            while (it.hasNext()) {
                ((h3) ((au0.i0) it.next())).getClass();
                kotlin.jvm.internal.o.g(req, "req");
                if (k3.f231097a.a()) {
                    k3.f231099c.lock(new i3(req, j16));
                }
            }
        }
    }
}
