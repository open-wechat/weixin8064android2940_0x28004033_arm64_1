package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class r implements b41.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b41.h f72324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b41.h f72325e;

    public r(b41.h hVar) {
        this.f72325e = hVar;
        this.f72324d = hVar;
    }

    @Override // b41.h
    public void a(b41.c status) {
        kotlin.jvm.internal.o.g(status, "status");
        m2.j("MicroMsg.AVDeviceUsageMainService", "onStatusChange, status: " + status, null);
        this.f72325e.a(status);
    }

    @Override // b41.h
    public androidx.lifecycle.y getLifecycleOwner() {
        return this.f72324d.getLifecycleOwner();
    }
}
