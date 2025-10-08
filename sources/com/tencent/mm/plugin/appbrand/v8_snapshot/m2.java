package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f85535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaPkgV8SnapshotInfo f85536e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f85537f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f85538g;

    public m2(ICommLibReader iCommLibReader, WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo, boolean z16, di5.l lVar) {
        this.f85535d = iCommLibReader;
        this.f85536e = wxaPkgV8SnapshotInfo;
        this.f85537f = z16;
        this.f85538g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        this.f85538g.invoke(l2.f85521a.b(this.f85535d, this.f85536e, this.f85537f));
    }
}
