package com.tencent.rtmp.ui;

/* loaded from: classes13.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TXCloudVideoView f201910a;

    /* renamed from: b, reason: collision with root package name */
    private final int f201911b;

    /* renamed from: c, reason: collision with root package name */
    private final int f201912c;

    /* renamed from: d, reason: collision with root package name */
    private final int f201913d;

    /* renamed from: e, reason: collision with root package name */
    private final int f201914e;

    private c(TXCloudVideoView tXCloudVideoView, int i16, int i17, int i18, int i19) {
        this.f201910a = tXCloudVideoView;
        this.f201911b = i16;
        this.f201912c = i17;
        this.f201913d = i18;
        this.f201914e = i19;
    }

    public static Runnable a(TXCloudVideoView tXCloudVideoView, int i16, int i17, int i18, int i19) {
        return new c(tXCloudVideoView, i16, i17, i18, i19);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f201910a.showFocusViewInternal(this.f201911b, this.f201912c, this.f201913d, this.f201914e);
    }
}
