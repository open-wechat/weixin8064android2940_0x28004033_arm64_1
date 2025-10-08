package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f85444d;

    public d(di5.l lVar) {
        this.f85444d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f85444d.invoke(new CreateSnapshotResult.Failure(-202, "Serialize/Deserialize params failure"));
    }
}
