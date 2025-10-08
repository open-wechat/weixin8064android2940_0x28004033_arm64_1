package com.tencent.matrix.lifecycle.supervisor;

import android.os.Binder;

/* loaded from: classes11.dex */
public final class z0 extends i {

    /* renamed from: e */
    public final /* synthetic */ SupervisorService f34311e;

    public z0(SupervisorService supervisorService) {
        this.f34311e = supervisorService;
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void C3(ProcessToken token) {
        kotlin.jvm.internal.o.g(token, "token");
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "onProcessRescuedFromKill: supervisor was disabled", new Object[0]);
        } else {
            this.f34311e.f34224d.post(new v0(this, token));
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void C9(ProcessToken token) {
        kotlin.jvm.internal.o.g(token, "token");
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "onProcessKillCanceled: supervisor was disabled", new Object[0]);
        } else {
            this.f34311e.f34224d.post(new t0(this, token));
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void G2(String scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "onSceneChanged: supervisor was disabled", new Object[0]);
        } else {
            boolean z16 = SupervisorService.f34218i;
            SupervisorService.f34220n = scene;
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void Jd(ProcessToken token) {
        kotlin.jvm.internal.o.g(token, "token");
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "onProcessKilled: supervisor was disabled", new Object[0]);
        } else {
            this.f34311e.f34224d.post(new u0(this, token));
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void Je(ProcessToken token) {
        kotlin.jvm.internal.o.g(token, "token");
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "onStateChanged: supervisor was disabled", new Object[0]);
        } else {
            this.f34311e.f34224d.post(new w0(this, token));
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public String a3() {
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var == null || true != j0Var.f34257a) {
            vi.j.b("Matrix.ProcessSupervisor.Service", "getRecentScene: supervisor was disabled", new Object[0]);
            return "";
        }
        boolean z16 = SupervisorService.f34218i;
        return SupervisorService.f34220n;
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void v6(ProcessToken[] tokens, g subordinateProxy) {
        kotlin.jvm.internal.o.g(tokens, "tokens");
        kotlin.jvm.internal.o.g(subordinateProxy, "subordinateProxy");
        int callingPid = Binder.getCallingPid();
        vi.j.c("Matrix.ProcessSupervisor.Service", "registerSubordinate: tokens(" + tokens.length + ") pid(" + callingPid + ')', new Object[0]);
        d0.f34247k.getClass();
        j0 j0Var = d0.f34240d;
        if (j0Var != null && true == j0Var.f34257a) {
            this.f34311e.f34224d.post(new y0(this, tokens, subordinateProxy, callingPid));
            return;
        }
        vi.j.b("Matrix.ProcessSupervisor.Service", "registerSubordinate[" + callingPid + "]: supervisor was disabled", new Object[0]);
    }
}
