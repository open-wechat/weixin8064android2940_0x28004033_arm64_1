package com.tencent.mm.plugin.performance.watchdogs;

import c70.s3;
import com.tencent.matrix.util.MemInfo;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class l0 extends o0 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f144275b;

    public final void h(s3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (!i(info) || this.f144275b) {
            return;
        }
        if (this.f144302a >= 20) {
            return;
        }
        this.f144275b = true;
        k(info);
        ol0.c.a(me3.e.f304468d, true, 300, null, 4, null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        k0 k0Var = new k0(this);
        long millis = this.f144302a < 10 ? TimeUnit.SECONDS.toMillis(10L) : TimeUnit.SECONDS.toMillis(30L);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(k0Var, millis, null);
    }

    public abstract boolean i(s3 s3Var);

    public abstract boolean j(MemInfo memInfo);

    public abstract void k(s3 s3Var);

    public abstract void l(MemInfo memInfo);
}
