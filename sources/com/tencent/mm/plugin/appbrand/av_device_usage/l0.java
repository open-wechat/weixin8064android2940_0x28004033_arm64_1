package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;

/* loaded from: classes8.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f72301d;

    public l0(o0 o0Var) {
        this.f72301d = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0 o0Var = this.f72301d;
        o0Var.f72317c.set(false);
        o0Var.getClass();
        try {
            ((p5) bv4.n0.c(p5.class)).aa((m0) ((oh5.n) o0Var.f72318d).getValue());
        } catch (Exception e16) {
            m2.n("MicroMsg.AVDeviceUsageDatas", e16, "doListen, events: 32", new Object[0]);
        }
    }
}
