package com.tencent.matrix.lifecycle.supervisor;

import android.content.Context;
import android.os.Process;

/* loaded from: classes11.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SupervisorService f34233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(SupervisorService supervisorService) {
        super(2);
        this.f34233d = supervisorService;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String stateName = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(stateName, "stateName");
        if (this.f34233d.f34225e.a()) {
            vi.j.c("Matrix.ProcessSupervisor.Service", "observe: no other process registered, ignore state changes", new Object[0]);
        } else {
            p pVarC = v.f34296f.c();
            Context applicationContext = this.f34233d.getApplicationContext();
            kotlin.jvm.internal.o.f(applicationContext, "applicationContext");
            int iMyPid = Process.myPid();
            String strB = vi.m.b(applicationContext);
            kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(context)");
            ProcessToken processToken = new ProcessToken(iMyPid, strB, "", false);
            boolean z16 = SupervisorService.f34218i;
            pVarC.a(processToken, SupervisorService.f34220n, stateName, zBooleanValue);
        }
        return oh5.f0.f319900a;
    }
}
