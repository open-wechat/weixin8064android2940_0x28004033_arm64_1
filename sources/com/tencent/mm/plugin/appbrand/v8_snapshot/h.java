package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.ResultReceiver;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.Set;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AndroidWxaCommLibV8SnapshotService f85472d;

    /* renamed from: e */
    public final /* synthetic */ ICommLibReader f85473e;

    /* renamed from: f */
    public final /* synthetic */ boolean f85474f;

    /* renamed from: g */
    public final /* synthetic */ WxaPkgV8SnapshotInfo f85475g;

    /* renamed from: h */
    public final /* synthetic */ boolean f85476h;

    /* renamed from: i */
    public final /* synthetic */ ResultReceiver f85477i;

    /* renamed from: m */
    public final /* synthetic */ di5.a f85478m;

    public h(AndroidWxaCommLibV8SnapshotService androidWxaCommLibV8SnapshotService, ICommLibReader iCommLibReader, boolean z16, WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo, boolean z17, ResultReceiver resultReceiver, di5.a aVar) {
        this.f85472d = androidWxaCommLibV8SnapshotService;
        this.f85473e = iCommLibReader;
        this.f85474f = z16;
        this.f85475g = wxaPkgV8SnapshotInfo;
        this.f85476h = z17;
        this.f85477i = resultReceiver;
        this.f85478m = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidWxaCommLibV8SnapshotService androidWxaCommLibV8SnapshotService = this.f85472d;
        Set set = androidWxaCommLibV8SnapshotService.f85402d;
        ICommLibReader iCommLibReader = this.f85473e;
        set.add(iCommLibReader);
        boolean z16 = this.f85474f;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.f85475g;
        l2 l2Var = l2.f85521a;
        androidWxaCommLibV8SnapshotService.a(this.f85477i, z16 ? l2Var.a(iCommLibReader, wxaPkgV8SnapshotInfo) : l2Var.b(iCommLibReader, wxaPkgV8SnapshotInfo, this.f85476h));
        androidWxaCommLibV8SnapshotService.f85402d.remove(iCommLibReader);
        this.f85478m.invoke();
    }
}
