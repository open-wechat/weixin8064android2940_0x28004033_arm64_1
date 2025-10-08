package com.tencent.matrix.lifecycle.supervisor;

import android.content.Context;
import android.os.Process;
import com.tencent.matrix.lifecycle.supervisor.SupervisorService;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f34305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProcessToken[] f34306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f34307f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f34308g;

    public y0(z0 z0Var, ProcessToken[] processTokenArr, g gVar, int i16) {
        this.f34305d = z0Var;
        this.f34306e = processTokenArr;
        this.f34307f = gVar;
        this.f34308g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        z0 z0Var = this.f34305d;
        StringBuilder sb6 = new StringBuilder("supervisor called register, tokens(");
        ProcessToken[] processTokenArr = this.f34306e;
        sb6.append(processTokenArr.length);
        sb6.append("): ");
        String string = Arrays.toString(processTokenArr);
        kotlin.jvm.internal.o.f(string, "java.util.Arrays.toString(this)");
        sb6.append(string);
        vi.j.c("Matrix.ProcessSupervisor.Service", sb6.toString(), new Object[0]);
        try {
            ProcessToken token = (ProcessToken) ph5.z.J(processTokenArr);
            SupervisorService supervisorService = z0Var.f34311e;
            SupervisorService supervisorService2 = z0Var.f34311e;
            r0 r0Var = supervisorService.f34225e;
            r0Var.getClass();
            kotlin.jvm.internal.o.g(token, "token");
            String str = token.f34206f;
            int i17 = token.f34205e;
            ((ConcurrentHashMap) r0Var.f34282a.getValue()).put(Integer.valueOf(i17), token);
            ((ConcurrentHashMap) r0Var.f34283b.getValue()).put(str, token);
            p pVarC = v.f34296f.c();
            g subordinate = this.f34307f;
            pVarC.getClass();
            kotlin.jvm.internal.o.g(subordinate, "subordinate");
            ConcurrentLinkedQueue concurrentLinkedQueueB = supervisorService2.b();
            concurrentLinkedQueueB.remove(token);
            concurrentLinkedQueueB.add(token);
            vi.j.c("Matrix.ProcessSupervisor.Service", "CREATED: [" + i17 + '-' + str + "] -> [" + supervisorService2.b().size() + ']' + SupervisorService.a(supervisorService2, supervisorService2.b()), new Object[0]);
            token.f34204d.linkToDeath(new x0(token, this), 0);
        } catch (Throwable th6) {
            vi.j.d("Matrix.ProcessSupervisor.Service", th6, "", new Object[0]);
        }
        int length = processTokenArr.length;
        int i18 = 0;
        while (true) {
            i16 = this.f34308g;
            if (i18 >= length) {
                break;
            }
            ProcessToken processToken = processTokenArr[i18];
            StringBuilder sb7 = new StringBuilder("register[");
            sb7.append(i16);
            sb7.append("]: ");
            sb7.append(processToken.f34206f);
            sb7.append(", ");
            sb7.append(processToken.f34207g);
            sb7.append(", ");
            boolean z16 = processToken.f34208h;
            sb7.append(z16);
            vi.j.c("Matrix.ProcessSupervisor.Service", sb7.toString(), new Object[0]);
            SupervisorService.RemoteProcessLifecycleProxy.Companion.a(processToken).onStateChanged(z16);
            i18++;
        }
        if (z0Var.f34311e.f34225e.a()) {
            vi.j.c("Matrix.ProcessSupervisor.Service", "stateRegister[" + i16 + "]: no other process registered, ignore state changes", new Object[0]);
            return;
        }
        c cVar = DispatcherStateOwner.Companion;
        Context applicationContext = z0Var.f34311e.getApplicationContext();
        kotlin.jvm.internal.o.f(applicationContext, "applicationContext");
        int iMyPid = Process.myPid();
        String strB = vi.m.b(applicationContext);
        kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(context)");
        ProcessToken processToken2 = new ProcessToken(iMyPid, strB, "", false);
        String scene = z0Var.a3();
        cVar.getClass();
        kotlin.jvm.internal.o.g(scene, "scene");
        if (!d0.f34247k.d()) {
            throw new IllegalStateException("call forbidden");
        }
        for (Map.Entry entry : DispatcherStateOwner.dispatchOwners.entrySet()) {
            boolean zActive = ((DispatcherStateOwner) entry.getValue()).active();
            vi.j.c(d0.f34247k.b(), "syncStates: " + ((String) entry.getKey()) + ' ' + zActive, new Object[0]);
            v.f34296f.c().a(processToken2, scene, (String) entry.getKey(), zActive);
        }
    }
}
