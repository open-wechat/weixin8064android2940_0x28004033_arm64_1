package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h0 extends ue0.e {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f72297e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final b41.h f72298d;

    public h0(b41.h onStatusChange) {
        kotlin.jvm.internal.o.g(onStatusChange, "onStatusChange");
        this.f72298d = onStatusChange;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.tencent.mm.plugin.appbrand.av_device_usage.OnAVDeviceStatusChangeStub$onCallback$observer$1] */
    @Override // ue0.f
    public void f(Bundle bundle) throws RemoteException {
        b41.c cVar;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(ParcelableAVDeviceStatus.class.getClassLoader());
        int i16 = bundle.getInt("callbackType", 0);
        if (i16 == 1) {
            final ue0.f fVarC = ue0.e.c(bundle.getBinder("sender"));
            if (fVarC == null) {
                m2.e("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeStub.onCallback, sender is null", null);
                return;
            }
            ?? r06 = new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.appbrand.av_device_usage.OnAVDeviceStatusChangeStub$onCallback$observer$1
                @Override // androidx.lifecycle.v
                public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
                    kotlin.jvm.internal.o.g(source, "source");
                    kotlin.jvm.internal.o.g(event, "event");
                    if (androidx.lifecycle.m.ON_DESTROY == event) {
                        m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeStub.onCallback, onDestroy", null);
                        int i17 = x.f72334e;
                        ue0.f fVar = fVarC;
                        kotlin.jvm.internal.o.g(fVar, "<this>");
                        m2.j("MicroMsg.AVDeviceUsageClientService", "LifecycleSendProxy.onDestroy", null);
                        try {
                            Bundle bundle2 = new Bundle();
                            bundle2.putBoolean("lifecycleOnDestroy", true);
                            fVar.f(bundle2);
                        } catch (DeadObjectException unused) {
                            m2.e("MicroMsg.AVDeviceUsageClientService", "LifecycleSendProxy.onDestroy, trigger DeadObjectException", null);
                        }
                        this.f72298d.getLifecycleOwner().getLifecycle().c(this);
                    }
                }
            };
            fVarC.asBinder().linkToDeath(new e0(this, r06), 0);
            ue.e.e(new f0(fVarC, this, r06));
            return;
        }
        if (i16 != 2) {
            return;
        }
        ParcelableAVDeviceStatus parcelableAVDeviceStatus = (ParcelableAVDeviceStatus) bundle.getParcelable("status");
        if (parcelableAVDeviceStatus == null || (cVar = parcelableAVDeviceStatus.f72271f) == null) {
            m2.e("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeStub.onCallback, parcelable is null", null);
            return;
        }
        m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeStub.onCallback, onStatusChange, status: " + cVar, null);
        ue.e.e(new g0(this, cVar));
    }
}
