package com.tencent.mm.app;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$j implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        StringBuilder sb6 = (StringBuilder) obj2;
        String str2 = MMCrashReportContents.f50586a;
        g4 g4Var = (g4) ((e4) obj).c(true);
        if (g4Var == null) {
            return;
        }
        sb6.append("#runtime.processThreadCount=");
        sb6.append(g4Var.f50795a);
        sb6.append('\n');
        sb6.append("#runtime.threadInfo=");
        sb6.append(g4Var.f50796b);
    }
}
