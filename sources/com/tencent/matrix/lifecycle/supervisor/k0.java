package com.tencent.matrix.lifecycle.supervisor;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;

/* loaded from: classes11.dex */
public final class k0 implements com.tencent.matrix.lifecycle.k {

    /* renamed from: d */
    public final /* synthetic */ Context f34264d;

    public k0(Context context) {
        this.f34264d = context;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        String strB = d0.f34247k.b();
        StringBuilder sb6 = new StringBuilder("pacemaker: call supervisor, auto create = ");
        j0 j0Var = d0.f34240d;
        kotlin.jvm.internal.o.d(j0Var);
        sb6.append(j0Var.f34258b);
        vi.j.c(strB, sb6.toString(), new Object[0]);
        j0 j0Var2 = d0.f34240d;
        kotlin.jvm.internal.o.d(j0Var2);
        boolean z16 = j0Var2.f34258b;
        Context context = this.f34264d;
        if (z16) {
            SupervisorService.f34223q.a(context);
            return;
        }
        SupervisorPacemaker.f34217d.getClass();
        Intent intent = new Intent("TELL_SUPERVISOR_FOREGROUND");
        intent.putExtra("KEY_PROCESS_NAME", vi.m.b(context));
        intent.putExtra("KEY_PROCESS_PID", Process.myPid());
        if (Build.VERSION.SDK_INT >= 33 && context.getApplicationInfo().targetSdkVersion >= 34) {
            intent.setPackage(context.getPackageName());
        }
        context.sendBroadcast(intent, (String) ((oh5.n) SupervisorPacemaker.f34215b).getValue());
    }
}
