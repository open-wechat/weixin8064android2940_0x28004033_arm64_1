package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f74725a = new AtomicBoolean(false);

    public static void a(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        if (f74725a.compareAndSet(false, true)) {
            k3 k3Var = new k3();
            k3Var.p(lVar);
            k3Var.m();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.AudioInterruptionEventDispatcher", "dispatchInterruptionBegin", null);
        }
    }

    public static void b(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        if (f74725a.compareAndSet(true, false)) {
            l3 l3Var = new l3();
            l3Var.p(lVar);
            l3Var.m();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.AudioInterruptionEventDispatcher", "dispatchInterruptionEnd", null);
        }
    }
}
