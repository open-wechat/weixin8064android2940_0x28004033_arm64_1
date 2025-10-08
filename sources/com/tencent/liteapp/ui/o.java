package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaseView f27732e;

    public o(WxaLiteAppBaseView wxaLiteAppBaseView, boolean z16) {
        this.f27732e = wxaLiteAppBaseView;
        this.f27731d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27732e.setKeepScreenOn(this.f27731d);
    }
}
