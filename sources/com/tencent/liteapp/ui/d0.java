package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27665d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27666e;

    public d0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, boolean z16) {
        this.f27666e = wxaLiteAppTransparentUI;
        this.f27665d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = this.f27666e;
        boolean z16 = this.f27665d;
        wxaLiteAppTransparentUI.K = z16;
        if (z16) {
            wxaLiteAppTransparentUI.getWindow().addFlags(128);
        } else {
            wxaLiteAppTransparentUI.getWindow().clearFlags(128);
        }
    }
}
