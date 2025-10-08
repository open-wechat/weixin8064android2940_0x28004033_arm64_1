package com.tencent.rtmp.ui;

import android.graphics.Color;

/* loaded from: classes13.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TXCloudVideoView f201905a;

    /* renamed from: b, reason: collision with root package name */
    private final int f201906b;

    /* renamed from: c, reason: collision with root package name */
    private final int f201907c;

    /* renamed from: d, reason: collision with root package name */
    private final int f201908d;

    /* renamed from: e, reason: collision with root package name */
    private final int f201909e;

    private b(TXCloudVideoView tXCloudVideoView, int i16, int i17, int i18, int i19) {
        this.f201905a = tXCloudVideoView;
        this.f201906b = i16;
        this.f201907c = i17;
        this.f201908d = i18;
        this.f201909e = i19;
    }

    public static Runnable a(TXCloudVideoView tXCloudVideoView, int i16, int i17, int i18, int i19) {
        return new b(tXCloudVideoView, i16, i17, i18, i19);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f201905a.setBackgroundColor(Color.argb(this.f201906b, this.f201907c, this.f201908d, this.f201909e));
    }
}
