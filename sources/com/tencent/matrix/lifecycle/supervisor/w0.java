package com.tencent.matrix.lifecycle.supervisor;

import com.tencent.matrix.lifecycle.supervisor.SupervisorService;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f34299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProcessToken f34300e;

    public w0(z0 z0Var, ProcessToken processToken) {
        this.f34299d = z0Var;
        this.f34300e = processToken;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onStateChanged: ");
        ProcessToken processToken = this.f34300e;
        sb6.append(processToken.f34207g);
        sb6.append(' ');
        boolean z16 = processToken.f34208h;
        sb6.append(z16);
        sb6.append(' ');
        String str = processToken.f34206f;
        sb6.append(str);
        vi.j.c("Matrix.ProcessSupervisor.Service", sb6.toString(), new Object[0]);
        SupervisorService.RemoteProcessLifecycleProxy.Companion.a(processToken).onStateChanged(z16);
        z0 z0Var = this.f34299d;
        z0Var.getClass();
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "onProcessStateChanged: supervisor was disabled", new Object[0]);
            return;
        }
        if (kotlin.jvm.internal.o.b("ExplicitBackgroundOwner", processToken.f34207g)) {
            SupervisorService supervisorService = z0Var.f34311e;
            int i16 = processToken.f34205e;
            if (!z16) {
                boolean z17 = SupervisorService.f34218i;
                supervisorService.b().remove(processToken);
                vi.j.c("Matrix.ProcessSupervisor.Service", "FOREGROUND: [" + i16 + '-' + str + "] <- [" + supervisorService.b().size() + ']' + SupervisorService.a(supervisorService, supervisorService.b()), new Object[0]);
                return;
            }
            boolean z18 = SupervisorService.f34218i;
            ConcurrentLinkedQueue concurrentLinkedQueueB = supervisorService.b();
            concurrentLinkedQueueB.remove(processToken);
            concurrentLinkedQueueB.add(processToken);
            vi.j.c("Matrix.ProcessSupervisor.Service", "BACKGROUND: [" + i16 + '-' + str + "] -> [" + supervisorService.b().size() + ']' + SupervisorService.a(supervisorService, supervisorService.b()), new Object[0]);
        }
    }
}
