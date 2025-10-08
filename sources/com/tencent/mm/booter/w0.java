package com.tencent.mm.booter;

/* loaded from: classes11.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x0 f60675d;

    public w0(x0 x0Var) {
        this.f60675d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "summerboot startupDone do delay notify task", null);
        x0 x0Var = this.f60675d;
        x0Var.f60689f.j(x0Var.f60688e);
        ql3.f.INSTANCE.idkeyStat(99L, 215L, 1L, false);
    }
}
