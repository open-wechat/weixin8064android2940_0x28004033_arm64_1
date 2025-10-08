package com.tencent.mm.plugin.appbrand.av_device_usage;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f72285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b41.d f72286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f72287f;

    public e(String str, b41.d dVar, boolean z16) {
        this.f72285d = str;
        this.f72286e = dVar;
        this.f72287f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        df0.a.d(new AVDeviceUsageClientService$MarkInUseParams(ParcelableAVDeviceUsageScene.f72272e.a(this.f72286e), this.f72287f, this.f72285d + '_' + com.tencent.mm.app.z.f51272c), d.f72282a);
    }
}
