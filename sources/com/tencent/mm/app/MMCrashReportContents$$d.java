package com.tencent.mm.app;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$d implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        StringBuilder sb6 = (StringBuilder) obj2;
        String str2 = MMCrashReportContents.f50586a;
        boolean z16 = true;
        List<Callable> list = (List) ((e4) obj).c(true);
        if (list == null) {
            return;
        }
        for (Callable callable : list) {
            if (callable != null) {
                if (z16) {
                    z16 = false;
                } else {
                    sb6.append('\n');
                }
                try {
                    sb6.append((String) callable.call());
                } catch (Throwable unused) {
                }
            }
        }
    }
}
