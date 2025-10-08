package com.tencent.mm.ipcinvoker.wx_extension;

import android.os.HandlerThread;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.f3;
import com.tencent.mm.modelbase.j3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Locale;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public abstract class h0 {

    /* renamed from: a */
    public static final int[] f64431a = {1157, a71.a.CTRL_INDEX, 1133, 4602, 1912};

    /* renamed from: b */
    public static final w f64432b = new y();

    public static n1 a(com.tencent.mm.modelbase.o oVar, v vVar) {
        return b(oVar, null, vVar, null);
    }

    public static n1 b(com.tencent.mm.modelbase.o oVar, w wVar, v vVar, c65.b bVar) {
        if (!a3.q()) {
            if (wVar != null && !ze0.c.a(wVar.getClass())) {
                String str = String.format(Locale.ENGLISH, "remoteCgiImpl in client process, invalid interceptor %s", wVar.getClass().getName());
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                m2.n("MicroMsg.IPCRunCgi", new Throwable(), str, new Object[0]);
                wVar = null;
            }
            IPCRunCgi$IPCRunCgiParamsWrapper iPCRunCgi$IPCRunCgiParamsWrapper = new IPCRunCgi$IPCRunCgiParamsWrapper();
            iPCRunCgi$IPCRunCgiParamsWrapper.f64412d = wVar == null ? null : wVar.getClass().getName();
            iPCRunCgi$IPCRunCgiParamsWrapper.f64413e = oVar;
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, iPCRunCgi$IPCRunCgiParamsWrapper, f0.class, vVar == null ? null : new d0(vVar, bVar));
            return null;
        }
        if (wVar == null) {
            wVar = f64432b;
        }
        z zVar = ym5.a.a(f64431a, oVar.f66623d) ? new z(vVar, oVar) : null;
        com.tencent.mm.modelbase.o oVarA = wVar.a(oVar);
        a0 a0Var = new a0(vVar, zVar);
        Executor executor = g0.f64430a;
        HandlerThread handlerThread = c3.f66497a;
        j3 j3Var = new j3(a0Var);
        if (bVar != null) {
            bVar.keep(j3Var);
        }
        n1 n1VarF = c3.f(oVarA, j3Var, executor, false);
        if (n1VarF != null && zVar != null) {
            try {
                ((rg0.n) c3.f66498b).f345564a.f345592b.a(((f3) n1VarF).f66537m.f66623d, zVar);
            } catch (Exception unused) {
            }
        }
        return n1VarF;
    }
}
