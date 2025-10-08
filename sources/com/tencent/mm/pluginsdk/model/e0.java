package com.tencent.mm.pluginsdk.model;

/* loaded from: classes14.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f178997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f178998e;

    public e0(String str, long j16) {
        this.f178997d = str;
        this.f178998e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = (c0) g0.f179012b.get(this.f178997d);
        if (c0Var != null) {
            c0Var.f178962d++;
            b0 b0Var = (b0) c0Var.f178964f.get(3);
            if (b0Var != null && b0Var.f178953a == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImageBlankReporter", "retryDownload force restart id: %s", c0Var.f178963e);
                b0Var.f178953a = 1;
                b0Var.a(this.f178998e);
            }
        }
    }
}
