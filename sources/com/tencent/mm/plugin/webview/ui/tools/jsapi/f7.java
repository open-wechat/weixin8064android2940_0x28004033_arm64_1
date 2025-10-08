package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class f7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f174997a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g7 f174998b;

    public f7(g7 g7Var, Runnable runnable) {
        this.f174998b = g7Var;
        this.f174997a = runnable;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ((rd5.t0) rd5.t0.f344539d).E(this.f174997a, 500L);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        d30.z zVar = (d30.z) bv4.n0.c(d30.z.class);
        String str = this.f174998b.f175022a;
        e7 e7Var = new e7(this, countDownLatch);
        ((c30.i) zVar).getClass();
        com.tencent.mm.modelimage.c2.da().a(str, false, e7Var);
        try {
            try {
                countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
            }
        } catch (Throwable unused) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "count down end", null);
        return null;
    }
}
