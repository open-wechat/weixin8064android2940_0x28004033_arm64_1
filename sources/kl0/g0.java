package kl0;

import fl0.h3;
import fl0.i3;
import fl0.k3;
import java.util.List;

/* loaded from: classes11.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f291257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f291258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f291259f;

    public g0(k0 k0Var, List list, long j16) {
        this.f291257d = k0Var;
        this.f291258e = list;
        this.f291259f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listDa = this.f291257d.da();
        k0 k0Var = this.f291257d;
        List<au0.l0> list = this.f291258e;
        long j16 = this.f291259f;
        synchronized (listDa) {
            for (au0.i0 i0Var : k0Var.da()) {
                for (au0.l0 l0Var : list) {
                    long j17 = j16 - l0Var.f9221c;
                    ((h3) i0Var).getClass();
                    if (k3.f231097a.a()) {
                        k3.f231099c.lock(new i3(l0Var, j17));
                    }
                }
            }
        }
    }
}
