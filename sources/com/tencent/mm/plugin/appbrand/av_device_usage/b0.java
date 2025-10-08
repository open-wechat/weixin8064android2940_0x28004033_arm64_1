package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f72277d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var) {
        super(0);
        this.f72277d = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeProxy.keep, observe lifecycle", null);
        final c0 c0Var = this.f72277d;
        c0Var.f72281f.a(new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.appbrand.av_device_usage.OnAVDeviceStatusChangeProxy$Companion$keep$1$1
            @Override // androidx.lifecycle.v
            public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
                kotlin.jvm.internal.o.g(source, "source");
                kotlin.jvm.internal.o.g(event, "event");
                if (androidx.lifecycle.m.ON_DESTROY == event) {
                    m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeProxy.keep, onDestroy", null);
                    CopyOnWriteArraySet copyOnWriteArraySet = c0.f72278g;
                    c0 c0Var2 = c0Var;
                    copyOnWriteArraySet.remove(c0Var2);
                    c0Var2.f72281f.c(this);
                }
            }
        });
        return oh5.f0.f319900a;
    }
}
