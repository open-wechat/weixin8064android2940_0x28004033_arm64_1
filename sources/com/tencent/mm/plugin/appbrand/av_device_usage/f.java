package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import rd5.t0;

/* loaded from: classes8.dex */
public final class f implements b41.g {

    /* renamed from: d, reason: collision with root package name */
    public static final f f72290d = new f();

    @Override // b41.g
    public boolean F() {
        return true;
    }

    @Override // b41.g
    public b41.c R3(b41.d scene, b41.h hVar) {
        b41.c cVar;
        kotlin.jvm.internal.o.g(scene, "scene");
        Bundle bundle = new Bundle();
        bundle.putParcelable(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, ParcelableAVDeviceUsageScene.f72272e.a(scene));
        bundle.putBinder("onStatusChange", hVar == null ? null : new h0(hVar));
        ParcelableAVDeviceStatus parcelableAVDeviceStatus = (ParcelableAVDeviceStatus) df0.a.d(bundle, b.f72276a);
        return (parcelableAVDeviceStatus == null || (cVar = parcelableAVDeviceStatus.f72271f) == null) ? b41.b.f11846a : cVar;
    }

    @Override // b41.g
    public void T(b41.d scene, boolean z16, String token) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(token, "token");
        ((t0) t0.f344539d).q(new e(token, scene, z16), "MicroMsg.AVDeviceUsageClientService");
    }
}
