package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a1 implements com.tencent.mm.ipcinvoker.t0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f72532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f72533e;

    public a1(b1 b1Var, String str) {
        this.f72533e = b1Var;
        this.f72532d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.t0
    public void h() {
        String str = this.f72532d;
        m2.j("MicroMsg.MMBackgroundRunningManagerService", "onDisconnected, process:%s", str);
        AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel = new AppBrandBackgroundRunningOperationParcel();
        appBrandBackgroundRunningOperationParcel.f72523o = str;
        appBrandBackgroundRunningOperationParcel.f72518g = 3;
        this.f72533e.ga(appBrandBackgroundRunningOperationParcel);
    }
}
