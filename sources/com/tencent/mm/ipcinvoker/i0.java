package com.tencent.mm.ipcinvoker;

import android.app.Application;
import com.tencent.mm.app.o2;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import os4.j$$a;

/* loaded from: classes6.dex */
public abstract class i0 {

    /* renamed from: a */
    public static final h0[] f64356a = {null};

    /* renamed from: b */
    public static final boolean[] f64357b = {false};

    public static void a(String str) {
        q qVarB = q.b();
        qVarB.getClass();
        if ((y.b(str) || ((ConcurrentHashMap) qVarB.f64390c).get(str) == null) ? false : true) {
            return;
        }
        r0.a(new g0(str));
    }

    public static void b() {
        h0 h0Var;
        boolean[] zArr = f64357b;
        if (zArr[0]) {
            return;
        }
        synchronized (zArr) {
            if (zArr[0]) {
                return;
            }
            h0[] h0VarArr = f64356a;
            synchronized (h0VarArr) {
                h0Var = h0VarArr[0];
                if (h0Var == null) {
                    throw new IllegalStateException("Please call IPCInvokerBoot.prepare(...) first.");
                }
            }
            Application application = ((os4.l) h0Var).f322185a;
            nh5.a.d(null, application);
            y.f64468a = application;
            y.f64471d = new os4.k((os4.l) h0Var);
            e0 e0Var = new e0(application);
            os4.j jVar = new os4.j((os4.l) h0Var);
            nh5.a.d(null, jVar);
            af0.c.f2836a = o2.INSTANCE;
            rd5.u0 u0Var = rd5.t0.f344539d;
            Objects.requireNonNull(u0Var);
            j$$a j__a = new j$$a(u0Var);
            af0.c.b("IPC.IPCInvokeLogic", "setThreadPoolDelegate:%s", j__a.toString());
            y.f64470c = j__a;
            jVar.a(new f0());
            jVar.b(e0Var);
            af0.c.b("IPC.IPCInvokerBoot", "setup IPCInvoker(process : %s, application : %s)", y.a(), Integer.valueOf(application.hashCode()));
            zArr[0] = true;
        }
    }
}
