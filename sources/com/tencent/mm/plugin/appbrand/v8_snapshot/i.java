package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes8.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidWxaCommLibV8SnapshotService f85481d;

    public i(AndroidWxaCommLibV8SnapshotService androidWxaCommLibV8SnapshotService) {
        this.f85481d = androidWxaCommLibV8SnapshotService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = AndroidWxaCommLibV8SnapshotService.f85401e;
        AndroidWxaCommLibV8SnapshotService androidWxaCommLibV8SnapshotService = this.f85481d;
        androidWxaCommLibV8SnapshotService.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AndroidWxaCommLibV8SnapshotService", "exitIfCan", null);
        if (androidWxaCommLibV8SnapshotService.f85402d.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AndroidWxaCommLibV8SnapshotService", "exitIfCan, do exit", null);
            androidWxaCommLibV8SnapshotService.stopSelf();
        }
    }
}
