package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.IBinder;

/* loaded from: classes8.dex */
public final class e0 implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ h0 f72288d;

    /* renamed from: e */
    public final /* synthetic */ OnAVDeviceStatusChangeStub$onCallback$observer$1 f72289e;

    public e0(h0 h0Var, OnAVDeviceStatusChangeStub$onCallback$observer$1 onAVDeviceStatusChangeStub$onCallback$observer$1) {
        this.f72288d = h0Var;
        this.f72289e = onAVDeviceStatusChangeStub$onCallback$observer$1;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ue.e.e(new d0(this.f72288d, this.f72289e));
    }
}
