package com.tencent.matrix.lifecycle.supervisor;

/* loaded from: classes11.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f34297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProcessToken f34298e;

    public v0(z0 z0Var, ProcessToken processToken) {
        this.f34297d = z0Var;
        this.f34298e = processToken;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            di5.q qVar = this.f34297d.f34311e.f34227g;
            if (qVar != null) {
                ProcessToken processToken = this.f34298e;
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.ProcessSupervisor.Service", th6, "", new Object[0]);
        }
    }
}
