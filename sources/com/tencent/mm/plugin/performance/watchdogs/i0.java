package com.tencent.mm.plugin.performance.watchdogs;

import c70.s3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f144257d;

    public i0(b0 b0Var) {
        this.f144257d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s3 s3VarG = this.f144257d.g();
        m2.j("MicroMsg.MemoryWatchDog", "backgroundTrim: %s", s3VarG);
        this.f144257d.m(s3VarG, true);
        rd5.u0 u0Var = rd5.t0.f344539d;
        h0 h0Var = new h0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(h0Var, 10000L, "backgroundTrim-info2");
    }
}
