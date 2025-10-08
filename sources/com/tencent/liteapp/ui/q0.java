package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27743e;

    public q0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, boolean z16) {
        this.f27743e = wxaLiteAppTransparentUI;
        this.f27742d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27743e.f27599f.d(this.f27742d, true);
    }
}
