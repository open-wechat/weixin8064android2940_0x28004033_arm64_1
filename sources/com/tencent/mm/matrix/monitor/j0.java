package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppStagedBackgroundOwner;
import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.ProcessInfo;
import com.tencent.matrix.util.PssInfo;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f64763d = new j0();

    @Override // java.lang.Runnable
    public final void run() {
        MemInfo[] memInfoArrA = MemInfo.f34508p.a();
        k0 k0Var = k0.f64765a;
        int i16 = 0;
        for (MemInfo memInfo : memInfoArrA) {
            PssInfo pssInfo = memInfo.f34515m;
            kotlin.jvm.internal.o.d(pssInfo);
            i16 += pssInfo.f34527d;
        }
        k0.a(k0Var, memInfoArrA, 2001, i16, 0L);
        k0 k0Var2 = k0.f64765a;
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = false;
        for (MemInfo memInfo2 : memInfoArrA) {
            if (!z16) {
                sb6.append("\n|> SystemInfo: " + memInfo2.f34514i + '\n');
                z16 = true;
            }
            sb6.append("|>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> MemInfo <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n");
            StringBuilder sb7 = new StringBuilder("|> Process   : ");
            ProcessInfo processInfo = memInfo2.f34510e;
            kotlin.jvm.internal.o.d(processInfo);
            sb7.append(processInfo.f34522e);
            sb7.append('\n');
            sb6.append(sb7.toString());
            sb6.append("|> AMS-Pss   : " + memInfo2.f34515m + '\n');
            sb6.append("|>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n");
        }
        kotlin.jvm.internal.o.f(sb6.toString(), "toString(...)");
        k0 k0Var3 = k0.f64765a;
        String.valueOf(k0Var3.l(memInfoArrA));
        k0Var3.j().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.g().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.f().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.e().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.d().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.c().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.b().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.i().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0Var3.h().f336949f.E(1, 1, memInfoArrA, memInfoArrA);
        k0 k0Var4 = k0.f64765a;
        Object bgStatefulOwner = AppDeepBackgroundOwner.INSTANCE;
        di5.r mVar = new m((long) (1024 * 500.0d));
        if ((32 & 2) != 0) {
            bgStatefulOwner = AppStagedBackgroundOwner.INSTANCE;
        }
        if ((32 & 4) != 0) {
            TimeUnit.MINUTES.toMillis(3L);
        }
        if ((32 & 64) != 0) {
            mVar = qh.f.f336942d;
        }
        kotlin.jvm.internal.o.g(bgStatefulOwner, "bgStatefulOwner");
        TimeUnit.MINUTES.toMillis(5L);
        mVar.E(1, 1, memInfoArrA, memInfoArrA);
    }
}
