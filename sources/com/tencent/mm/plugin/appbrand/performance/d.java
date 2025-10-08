package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.plugin.appbrand.jsapi.storage.GetStorageSizeTask;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GetStorageSizeTask f82241d;

    /* renamed from: e */
    public final /* synthetic */ f f82242e;

    public d(f fVar, GetStorageSizeTask getStorageSizeTask) {
        this.f82242e = fVar;
        this.f82241d = getStorageSizeTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        ge.n nVar = this.f82242e.f82244d;
        GetStorageSizeTask getStorageSizeTask = this.f82241d;
        h.e(nVar, 401, x8.e0(getStorageSizeTask.f78442g));
        getStorageSizeTask.r();
    }
}
