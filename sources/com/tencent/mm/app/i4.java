package com.tencent.mm.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class i4 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final boolean[] f50865a = {false};

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th6) {
        boolean[] zArr = this.f50865a;
        if (zArr[0]) {
            return;
        }
        synchronized (zArr) {
            boolean[] zArr2 = this.f50865a;
            if (zArr2[0]) {
                return;
            }
            zArr2[0] = true;
            Throwable cause = th6;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            String strH = x8.H(cause, true);
            if (strH != null) {
                a4.c(strH, 3000L);
                try {
                    k4.e(strH, th6);
                } catch (Throwable unused) {
                }
            }
            try {
                a4.b(thread, strH, th6);
            } catch (Throwable unused2) {
            }
            try {
                com.tencent.mm.sdk.platformtools.m2.a();
            } catch (Throwable unused3) {
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/app/MMIsolatedCrashANRMonitor$1", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "java/lang/System_EXEC_", "exit", "(I)V");
            System.exit(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/app/MMIsolatedCrashANRMonitor$1", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        }
    }
}
