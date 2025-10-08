package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes3.dex */
public final class gh implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ kh f106747d;

    /* renamed from: e */
    public final /* synthetic */ Object f106748e;

    /* renamed from: f */
    public final /* synthetic */ long f106749f;

    public gh(kh khVar, Object obj, long j16) {
        this.f106747d = khVar;
        this.f106748e = obj;
        this.f106749f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kh khVar = this.f106747d;
        boolean zZ0 = khVar.Z0();
        long j16 = this.f106749f;
        if (zZ0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveEmptyPlugin", "openFullScreenMiniprogramImpl delayMs:" + j16 + ",isFinished!", null);
            return;
        }
        Object obj = this.f106748e;
        j11.w0 w0Var = obj instanceof j11.w0 ? (j11.w0) obj : null;
        if (w0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveEmptyPlugin", "openFullScreenMiniprogramImpl delayMs:" + j16, null);
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context = khVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d4Var.m(context, khVar.S0(), w0Var, true, null);
        }
    }
}
