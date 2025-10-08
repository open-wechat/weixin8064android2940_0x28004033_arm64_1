package com.tencent.liteapp.ui;

/* loaded from: classes8.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27670e;

    public e0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, boolean z16) {
        this.f27670e = wxaLiteAppTransparentUI;
        this.f27669d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f27669d;
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = this.f27670e;
        if (z16) {
            wxaLiteAppTransparentUI.getWindow().clearFlags(8192);
        } else {
            wxaLiteAppTransparentUI.getWindow().addFlags(8192);
        }
    }
}
