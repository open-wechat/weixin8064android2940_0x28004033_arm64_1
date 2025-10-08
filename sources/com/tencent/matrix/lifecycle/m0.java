package com.tencent.matrix.lifecycle;

import java.util.Map;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class m0 implements RejectedExecutionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f34116a;

    public m0(h0 h0Var) {
        this.f34116a = h0Var;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable r16, ThreadPoolExecutor threadPoolExecutor) {
        kotlin.jvm.internal.o.f(r16, "r");
        h0 h0Var = this.f34116a;
        h0Var.getClass();
        for (Map.Entry entry : q0.f34197e.entrySet()) {
            if (!(((i0) entry.getValue()).f34112a.length() == 0)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - ((i0) entry.getValue()).f34113b;
                if (jCurrentTimeMillis > TimeUnit.SECONDS.toMillis(30L)) {
                    StringBuilder sb6 = new StringBuilder("Dispatcher Thread Not Responding:\n");
                    StackTraceElement[] stackTrace = ((Thread) entry.getKey()).getStackTrace();
                    kotlin.jvm.internal.o.f(stackTrace, "it.key.stackTrace");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb6.append("\tat " + stackTraceElement + '\n');
                    }
                    String string = sb6.toString();
                    kotlin.jvm.internal.o.f(string, "StringBuilder().apply(builderAction).toString()");
                    di5.q qVar = q0.f34193a.f34186e;
                    String name = ((Thread) entry.getKey()).getName();
                    kotlin.jvm.internal.o.f(name, "it.key.name");
                    qVar.invoke(name, string, Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
        h0Var.f34111d.offer(r16);
    }
}
