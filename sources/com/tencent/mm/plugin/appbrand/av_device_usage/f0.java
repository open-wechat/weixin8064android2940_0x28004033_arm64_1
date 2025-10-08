package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ue0.f f72291d;

    /* renamed from: e */
    public final /* synthetic */ h0 f72292e;

    /* renamed from: f */
    public final /* synthetic */ OnAVDeviceStatusChangeStub$onCallback$observer$1 f72293f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ue0.f fVar, h0 h0Var, OnAVDeviceStatusChangeStub$onCallback$observer$1 onAVDeviceStatusChangeStub$onCallback$observer$1) {
        super(0);
        this.f72291d = fVar;
        this.f72292e = h0Var;
        this.f72293f = onAVDeviceStatusChangeStub$onCallback$observer$1;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeStub.onCallback, observe lifecycle, senderProxy: " + this.f72291d, null);
        this.f72292e.f72298d.getLifecycleOwner().getLifecycle().a(this.f72293f);
        return oh5.f0.f319900a;
    }
}
