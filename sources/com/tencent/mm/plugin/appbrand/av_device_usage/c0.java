package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public final class c0 implements b41.h, androidx.lifecycle.y {

    /* renamed from: g */
    public static final CopyOnWriteArraySet f72278g = new CopyOnWriteArraySet();

    /* renamed from: d */
    public final ue0.f f72279d;

    /* renamed from: e */
    public final c0 f72280e;

    /* renamed from: f */
    public final androidx.lifecycle.b0 f72281f;

    public c0(ue0.f ipcProxy) throws RemoteException {
        kotlin.jvm.internal.o.g(ipcProxy, "ipcProxy");
        this.f72279d = ipcProxy;
        this.f72280e = this;
        androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0(this);
        this.f72281f = b0Var;
        m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeProxy.<init>, ipcProxy: " + ipcProxy, null);
        ue.e.e(new y(this));
        f72278g.add(this);
        ue.e.e(new b0(this));
        int i16 = h0.f72297e;
        x xVar = new x(b0Var);
        m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeProxy.provideLifecycleSender, sender: " + xVar, null);
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("callbackType", 1);
            bundle.putBinder("sender", xVar);
            ipcProxy.f(bundle);
        } catch (DeadObjectException unused) {
            m2.e("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeProxy.provideLifecycleSender, trigger DeadObjectException", null);
        }
        this.f72279d.asBinder().linkToDeath(new a0(this), 0);
    }

    @Override // b41.h
    public void a(b41.c status) {
        ParcelableAVDeviceStatus parcelableAVDeviceStatus;
        kotlin.jvm.internal.o.g(status, "status");
        int i16 = h0.f72297e;
        ue0.f fVar = this.f72279d;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        m2.j("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeProxy.onStatusChange, status: " + status, null);
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("callbackType", 2);
            if (kotlin.jvm.internal.o.b(status, b41.b.f11846a)) {
                parcelableAVDeviceStatus = new ParcelableAVDeviceStatus(true, "");
            } else {
                if (!(status instanceof b41.a)) {
                    throw new oh5.j();
                }
                parcelableAVDeviceStatus = new ParcelableAVDeviceStatus(false, ((b41.a) status).f11845a);
            }
            bundle.putParcelable("status", parcelableAVDeviceStatus);
            fVar.f(bundle);
        } catch (DeadObjectException unused) {
            m2.e("MicroMsg.AVDeviceUsageClientService", "OnAVDeviceStatusChangeProxy.onStatusChange, trigger DeadObjectException", null);
        }
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f72281f;
    }

    @Override // b41.h
    public androidx.lifecycle.y getLifecycleOwner() {
        return this.f72280e;
    }
}
