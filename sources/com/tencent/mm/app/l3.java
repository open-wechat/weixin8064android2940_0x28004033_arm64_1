package com.tencent.mm.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class l3 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final boolean[] f50918a = {false};

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th6) {
        boolean[] zArr = this.f50918a;
        if (zArr[0]) {
            return;
        }
        synchronized (zArr) {
            boolean[] zArr2 = this.f50918a;
            if (zArr2[0]) {
                return;
            }
            zArr2[0] = true;
            try {
                n6.c(th6);
                n6.b();
            } catch (Throwable unused) {
            }
            String strH = x8.H(th6, false);
            if (strH != null) {
                a4.c(strH, 3000L);
                try {
                    q3.j(strH, th6, false);
                } catch (Throwable unused2) {
                }
            }
            try {
                a4.b(thread, strH, th6);
            } catch (Throwable unused3) {
            }
            try {
                com.tencent.mm.sdk.platformtools.m2.a();
            } catch (Throwable unused4) {
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/app/MMCrashANRMonitor$1", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "java/lang/System_EXEC_", "exit", "(I)V");
            System.exit(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/app/MMCrashANRMonitor$1", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        }
    }
}
