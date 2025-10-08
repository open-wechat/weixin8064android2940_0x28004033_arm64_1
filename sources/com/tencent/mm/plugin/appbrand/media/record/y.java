package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f80910d;

    public y(a0 a0Var) {
        this.f80910d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f80910d;
        long j16 = a0Var.f80854l;
        a0Var.n();
        m2.j("MicroMsg.Record.AudioRecordMgr", "startTimer", null);
        e4 e4Var = new e4(new t(a0Var), false);
        a0Var.f80852j = e4Var;
        e4Var.c(j16, j16);
    }
}
