package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f27767d;

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppFragment f27768e;

    public y(WxaLiteAppFragment wxaLiteAppFragment, boolean z16) {
        this.f27768e = wxaLiteAppFragment;
        this.f27767d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27768e.getView().setKeepScreenOn(this.f27767d);
    }
}
