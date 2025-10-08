package com.tencent.mm.app;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$b implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        Future future;
        e4 e4Var = (e4) obj;
        StringBuilder sb6 = (StringBuilder) obj2;
        String str2 = MMCrashReportContents.f50586a;
        try {
            future = (Future) e4Var.c(true);
        } catch (Throwable unused) {
        }
        f4 f4Var = future != null ? (f4) future.get(2L, TimeUnit.SECONDS) : null;
        if (f4Var == null) {
            return;
        }
        sb6.append(str);
        sb6.append(f4Var.f50751a);
        sb6.append(':');
        sb6.append(f4Var.f50752b);
        sb6.append(':');
        sb6.append(f4Var.f50753c);
        sb6.append(':');
        sb6.append(f4Var.f50754d);
        sb6.append(' ');
        sb6.append(f4Var.f50755e);
        sb6.append(':');
        sb6.append(f4Var.f50756f);
        sb6.append(':');
        sb6.append(f4Var.f50757g);
        sb6.append(' ');
        sb6.append(f4Var.f50758h);
        sb6.append(':');
        sb6.append(f4Var.f50759i);
        sb6.append(':');
        sb6.append(f4Var.f50760j);
        sb6.append(':');
        sb6.append(f4Var.f50761k);
    }
}
