package com.tencent.matrix.lifecycle.supervisor;

import com.tencent.matrix.lifecycle.supervisor.SupervisorService;

/* loaded from: classes11.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f34289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProcessToken f34290e;

    public u0(z0 z0Var, ProcessToken processToken) {
        this.f34289d = z0Var;
        this.f34290e = processToken;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProcessToken processToken = this.f34290e;
        z0 z0Var = this.f34289d;
        try {
            di5.q qVar = z0Var.f34311e.f34227g;
            if (qVar != null) {
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.ProcessSupervisor.Service", th6, "", new Object[0]);
        }
        SupervisorService supervisorService = z0Var.f34311e;
        boolean z16 = SupervisorService.f34218i;
        supervisorService.b().remove(processToken);
        SupervisorService.RemoteProcessLifecycleProxy.Companion.b(processToken);
        StringBuilder sb6 = new StringBuilder("KILL: [");
        sb6.append(processToken.f34205e);
        sb6.append('-');
        sb6.append(processToken.f34206f);
        sb6.append("] X [");
        sb6.append(z0Var.f34311e.b().size());
        sb6.append(']');
        SupervisorService supervisorService2 = z0Var.f34311e;
        sb6.append(SupervisorService.a(supervisorService2, supervisorService2.b()));
        vi.j.c("Matrix.ProcessSupervisor.Service", sb6.toString(), new Object[0]);
    }
}
