package com.tencent.mm.modelbase;

import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public abstract class c3 {

    /* renamed from: a */
    public static final HandlerThread f66497a = new HandlerThread("RunCgi");

    /* renamed from: b */
    public static i3 f66498b = null;

    /* renamed from: c */
    public static final Executor f66499c = new c3$$b();

    /* renamed from: d */
    public static final Executor f66500d = new c3$$c();

    public static int a(Executor executor, final h3 h3Var, final int i16, final int i17, final String str, final o oVar, final n1 n1Var) {
        if (h3Var == null) {
            return 0;
        }
        executor.execute(new Runnable() { // from class: com.tencent.mm.modelbase.c3$$a
            @Override // java.lang.Runnable
            public final void run() {
                h3Var.callback(i16, i17, str, oVar, n1Var);
            }
        });
        return 0;
    }

    public static void b(n1 n1Var) {
        i3 i3Var = f66498b;
        if (i3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: MMCore Not init interface IGetNetSceneQueue.", null);
            return;
        }
        if (((rg0.n) i3Var).f345564a.f345592b == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: Get NetscneQueue is null.", null);
        } else if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: Param scene  == null.", null);
        } else {
            ((rg0.n) i3Var).f345564a.f345592b.d(n1Var);
        }
    }

    public static boolean c() {
        i3 i3Var = f66498b;
        if (i3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: MMCore Not init interface IGetNetSceneQueue.", null);
            return false;
        }
        if (((rg0.n) i3Var).f345564a.f345592b != null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: Get NetscneQueue is null.", null);
        return false;
    }

    public static n1 d(o oVar, h3 h3Var, boolean z16) {
        return e(oVar, h3Var, z16, null);
    }

    public static n1 e(o oVar, h3 h3Var, boolean z16, c65.b bVar) {
        j3 j3Var = new j3(h3Var);
        if (h3Var == null) {
            j3Var = null;
        }
        if (bVar != null && j3Var != null) {
            bVar.keep(j3Var);
        }
        return f(oVar, j3Var, z16 ? f66500d : f66499c, false);
    }

    public static n1 f(o oVar, h3 h3Var, Executor executor, boolean z16) {
        if (oVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: Param CommReqResp is null", null);
            return null;
        }
        boolean zH = true;
        boolean z17 = z16 && com.tencent.mm.sdk.platformtools.a3.s();
        if (!z17) {
            i3 i3Var = f66498b;
            if (i3Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: MMCore Not init interface IGetNetSceneQueue.", null);
                return null;
            }
            if (((rg0.n) i3Var).f345564a.f345592b == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RunCgi", "ERROR: Get NetscneQueue is null.", null);
                return null;
            }
        }
        HandlerThread handlerThread = f66497a;
        synchronized (handlerThread) {
            if (!handlerThread.isAlive()) {
                try {
                    handlerThread.start();
                } catch (IllegalThreadStateException unused) {
                }
            }
        }
        f3 f3Var = new f3(oVar, executor, h3Var);
        if (z17) {
            com.tencent.mm.network.g1 g1VarC = com.tencent.mm.network.u2.c();
            if (g1VarC == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMPushCore", "[!] MMAutoAuth was not injected into PushCore, pending this scene: %s, funcId: %s", f3Var, Integer.valueOf(oVar.f66623d));
                List list = com.tencent.mm.network.u2.f68015l;
                synchronized (list) {
                    ((ArrayList) list).add(f3Var);
                }
            } else {
                com.tencent.mm.network.u2.b(g1VarC, f3Var);
            }
        } else {
            zH = ((rg0.n) f66498b).f345564a.f345592b.h(f3Var, 0);
        }
        if (zH) {
            return f3Var;
        }
        return null;
    }
}
