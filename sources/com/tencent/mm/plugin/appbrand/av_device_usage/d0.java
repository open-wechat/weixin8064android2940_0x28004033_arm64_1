package com.tencent.mm.plugin.appbrand.av_device_usage;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f72283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OnAVDeviceStatusChangeStub$onCallback$observer$1 f72284e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(h0 h0Var, OnAVDeviceStatusChangeStub$onCallback$observer$1 onAVDeviceStatusChangeStub$onCallback$observer$1) {
        super(0);
        this.f72283d = h0Var;
        this.f72284e = onAVDeviceStatusChangeStub$onCallback$observer$1;
    }

    @Override // di5.a
    public Object invoke() {
        this.f72283d.f72298d.getLifecycleOwner().getLifecycle().c(this.f72284e);
        return oh5.f0.f319900a;
    }
}
