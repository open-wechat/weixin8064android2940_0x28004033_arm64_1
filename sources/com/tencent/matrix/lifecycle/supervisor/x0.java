package com.tencent.matrix.lifecycle.supervisor;

import android.os.IBinder;
import com.tencent.matrix.lifecycle.supervisor.SupervisorService;

/* loaded from: classes11.dex */
public final class x0 implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ y0 f34303d;

    public x0(ProcessToken processToken, y0 y0Var) {
        this.f34303d = y0Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        y0 y0Var = this.f34303d;
        try {
            ProcessToken processTokenB = y0Var.f34305d.f34311e.f34225e.b(y0Var.f34308g);
            boolean zRemove = y0Var.f34305d.f34311e.b().remove(processTokenB);
            v vVar = v.f34296f;
            p pVarC = vVar.c();
            pVarC.getClass();
            boolean zB = SupervisorService.RemoteProcessLifecycleProxy.Companion.b(processTokenB);
            p pVarC2 = vVar.c();
            boolean z16 = true;
            pVarC2.b(pVarC2.c(), new k(y0Var.f34305d.a3(), processTokenB.f34206f, processTokenB.f34205e, (zRemove || zB) ? false : true));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(y0Var.f34308g);
            sb6.append('-');
            sb6.append(processTokenB);
            sb6.append(" was dead. is LRU kill? ");
            if (zRemove || zB) {
                z16 = false;
            }
            sb6.append(z16);
            vi.j.c("Matrix.ProcessSupervisor.Service", sb6.toString(), new Object[0]);
        } catch (Throwable th6) {
            vi.j.d("Matrix.ProcessSupervisor.Service", th6, "", new Object[0]);
        }
    }
}
