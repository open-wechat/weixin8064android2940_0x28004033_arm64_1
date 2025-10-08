package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f85461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CreateSnapshotResult f85462e;

    public g(di5.l lVar, CreateSnapshotResult createSnapshotResult) {
        this.f85461d = lVar;
        this.f85462e = createSnapshotResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f85461d.invoke(this.f85462e);
    }
}
