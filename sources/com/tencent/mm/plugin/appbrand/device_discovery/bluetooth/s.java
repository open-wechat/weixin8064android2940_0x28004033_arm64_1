package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public final class s implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f73528d;

    public s(di5.l lVar) {
        this.f73528d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Object objCreateFailure;
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        di5.l lVar = this.f73528d;
        if (iPCBoolean == null) {
            u uVar = u.f73532a;
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "setInfoAsync, data is null");
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new j1(null, 1, null)))));
            return;
        }
        if (iPCBoolean.f64400d) {
            Result.Companion companion2 = Result.INSTANCE;
            objCreateFailure = oh5.f0.f319900a;
        } else {
            Result.Companion companion3 = Result.INSTANCE;
            objCreateFailure = ResultKt.createFailure(new j1(null, 1, null));
        }
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(objCreateFailure)));
    }
}
