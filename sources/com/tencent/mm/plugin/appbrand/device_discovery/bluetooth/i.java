package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public final class i implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f73465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f73466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f73467f;

    public i(di5.l lVar, String str, String str2) {
        this.f73465d = lVar;
        this.f73466e = str;
        this.f73467f = str2;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "DeleteMonitoredBluetoothDeviceInfo#" + hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        Object objM311constructorimpl;
        if (k0.f73475a.d(this.f73466e, this.f73467f)) {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(new j1(null, 1, null)));
        }
        this.f73465d.invoke(Result.m310boximpl(objM311constructorimpl));
    }
}
