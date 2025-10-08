package com.tencent.mm.matrix;

import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public class s implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f64835d;

    public s(o oVar) {
        this.f64835d = oVar;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MatrixDelegate-startDenseMsgTracerWatchdog";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ni.k kVar = ni.k.f311530q;
            kVar.getClass();
            long j16 = kVar.f311535g;
            Queue queue = kVar.f311533e;
            o oVar = this.f64835d;
            if (j16 > 4000) {
                try {
                    oVar.l(queue);
                    Iterator it = ((ConcurrentLinkedQueue) queue).iterator();
                    long j17 = 0;
                    ni.j jVar = null;
                    while (it.hasNext()) {
                        ni.j jVar2 = (ni.j) it.next();
                        long j18 = jVar2.f311528b;
                        if (j18 > j17) {
                            jVar = jVar2;
                            j17 = j18;
                        }
                    }
                    String strQ = "";
                    String string = jVar == null ? "" : jVar.toString();
                    if (jVar != null) {
                        strQ = oVar.q(jVar);
                    }
                    long j19 = jVar == null ? 0L : jVar.f311528b;
                    m2.j("MatrixDelegate", "happens Dense Message Lag, duration exceeds, count=%d, duration=%d, keyMessage = %s", 0L, Long.valueOf(j16), string);
                    ql3.f.INSTANCE.c(24354, AppMethodBeat.getVisibleScene(), si.f.a(), 0, com.tencent.mm.app.z.f51272c, com.tencent.mm.sdk.platformtools.z.f182620e, Long.valueOf(j16), 0L, string, Long.valueOf(j19), strQ);
                } catch (Throwable th6) {
                    th = th6;
                    try {
                        m2.e("MatrixDelegate", "denseMsgTracerTask, error : " + th.getMessage(), null);
                    } finally {
                        ni.k.f311530q.a();
                    }
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
