package com.tencent.mm.plugin.appbrand.service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class d0 extends ve1.s {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e0 f83489j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, fk.m3 m3Var) {
        super(m3Var);
        this.f83489j = e0Var;
    }

    @Override // ve1.c, fk.l3
    public void e(int i16, final fk.q0 q0Var) {
        e0 e0Var = this.f83489j;
        if ((e0Var.f81070a.getRuntime() instanceof ge.n) && ((ge.n) e0Var.f81070a.getRuntime()).y1()) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8WorkerManagerWC", "post report coverage task for appId:%s workerId:%d", e0Var.f81070a.getAppId(), Integer.valueOf(i16));
            q0Var.d("\n        ;(function() {\n            let data = (globalThis || {}).__coverage__ || new Function(\"return this\")().__coverage__;\n            if (typeof data === 'string' || typeof data === 'undefined') {\n                return data;\n            } else {\n                return JSON.stringify(data);\n            }\n        })();\n    ", new fk.j1() { // from class: com.tencent.mm.plugin.appbrand.service.d0$$a
                @Override // fk.j1
                public final void a(String str, fk.k1 k1Var) {
                    com.tencent.mm.plugin.appbrand.jsapi.w1.a(this.f83490a.f83489j.f81070a, q0Var, str);
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.V8WorkerManagerWC", "post report coverage task for appId:%s workerId:%d latch await failed:%s", e0Var.f81070a.getAppId(), Integer.valueOf(i16), e16);
            } finally {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8WorkerManagerWC", "post report coverage task for appId:%s workerId:%d latch await end", e0Var.f81070a.getAppId(), Integer.valueOf(i16));
            }
        }
        super.e(i16, q0Var);
    }
}
