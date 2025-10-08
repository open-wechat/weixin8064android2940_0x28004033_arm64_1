package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes11.dex */
public class o implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f148960d;

    public o(q qVar) {
        this.f148960d = qVar;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "IdKeyAggregator";
    }

    @Override // java.lang.Runnable
    public void run() {
        for (p pVar : this.f148960d.f148970d) {
            if (pVar != null) {
                AtomicLong atomicLong = pVar.f148964c;
                final long andSet = atomicLong != null ? atomicLong.getAndSet(0L) : 0L;
                if (andSet > 0) {
                    g0 g0Var = g0.INSTANCE;
                    final long j16 = pVar.f148962a;
                    final long j17 = pVar.f148963b;
                    g0Var.getClass();
                    if (a3.q()) {
                        g0Var.J(new Runnable() { // from class: com.tencent.mm.plugin.report.service.g0$$r
                            @Override // java.lang.Runnable
                            public final void run() {
                                x.b(j16, j17, andSet, false);
                            }
                        });
                    } else if (a3.s() && g0Var.u() && g0Var.f148845g) {
                        g0Var.J(new Runnable() { // from class: com.tencent.mm.plugin.report.service.g0$$s
                            @Override // java.lang.Runnable
                            public final void run() {
                                x.c(j16, j17, andSet, false);
                            }
                        });
                    } else {
                        g0Var.L(j16, j17, andSet, false);
                    }
                }
            }
        }
    }
}
