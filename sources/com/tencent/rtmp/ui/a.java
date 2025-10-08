package com.tencent.rtmp.ui;

/* loaded from: classes13.dex */
final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TXCloudVideoView f201904a;

    private a(TXCloudVideoView tXCloudVideoView) {
        this.f201904a = tXCloudVideoView;
    }

    public static Runnable a(TXCloudVideoView tXCloudVideoView) {
        return new a(tXCloudVideoView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f201904a.hideIndicatorView();
    }
}
