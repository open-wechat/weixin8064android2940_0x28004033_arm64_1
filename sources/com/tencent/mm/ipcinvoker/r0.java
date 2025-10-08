package com.tencent.mm.ipcinvoker;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ExecutorService;

/* loaded from: classes11.dex */
public class r0 {

    /* renamed from: b */
    public static volatile r0 f64395b;

    /* renamed from: c */
    public static te0.b f64396c;

    /* renamed from: d */
    public static final HandlerThread f64397d;

    /* renamed from: a */
    public final ExecutorService f64398a;

    static {
        HandlerThread handlerThread = new HandlerThread("IPCThreadPool#WorkerThread");
        f64397d = handlerThread;
        handlerThread.start();
    }

    public r0() {
        new Handler(f64397d.getLooper());
        if (f64396c == null) {
            f64396c = new q0();
        }
        q0 q0Var = (q0) f64396c;
        q0Var.getClass();
        o0 o0Var = new o0(q0Var, 3, new m0(q0Var));
        o0Var.setMaximumPoolSize((int) (3 * 1.5d));
        o0Var.setRejectedExecutionHandler(new p0(q0Var));
        this.f64398a = o0Var;
        af0.c.b("IPC.IPCThreadPool", "initialize IPCInvoker IPCThreadPool(hashCode : %s)", Integer.valueOf(hashCode()));
    }

    public static boolean a(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        if (f64395b == null) {
            synchronized (r0.class) {
                if (f64395b == null) {
                    f64395b = new r0();
                }
            }
        }
        ((o0) f64395b.f64398a).execute(runnable);
        return true;
    }
}
