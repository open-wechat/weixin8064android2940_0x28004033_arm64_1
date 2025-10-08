package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27763e;

    public w0(WxaLiteAppUI wxaLiteAppUI, boolean z16) {
        this.f27763e = wxaLiteAppUI;
        this.f27762d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        WxaLiteAppUI wxaLiteAppUI = this.f27763e;
        boolean z16 = this.f27762d;
        wxaLiteAppUI.S = z16;
        if (z16) {
            wxaLiteAppUI.getWindow().addFlags(128);
        } else {
            wxaLiteAppUI.getWindow().clearFlags(128);
        }
    }
}
