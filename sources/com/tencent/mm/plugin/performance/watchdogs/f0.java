package com.tencent.mm.plugin.performance.watchdogs;

import c70.s3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f144239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f144240e;

    public f0(b0 b0Var, int i16) {
        this.f144240e = b0Var;
        this.f144239d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        b0 b0Var = this.f144240e;
        int i16 = this.f144239d;
        s3 s3VarH = b0Var.h(false, i16);
        m2.j("MicroMsg.MemoryWatchDog", "[dumpMemoryAsync] %s", s3VarH);
        if (b0Var.c(s3VarH)) {
            b0Var.o(s3VarH, i16);
        }
    }
}
