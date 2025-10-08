package com.tencent.mm.console;

import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes9.dex */
public class x0 implements Runnable {
    public x0(y0 y0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            io1.p0.f271627a.b(new CancellationSignal());
        }
    }
}
