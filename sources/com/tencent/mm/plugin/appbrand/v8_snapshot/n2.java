package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f85542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaPkgV8SnapshotInfo f85543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f85544f;

    public n2(ICommLibReader iCommLibReader, WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo, di5.l lVar) {
        this.f85542d = iCommLibReader;
        this.f85543e = wxaPkgV8SnapshotInfo;
        this.f85544f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f85544f.invoke(l2.f85521a.a(this.f85542d, this.f85543e));
    }
}
