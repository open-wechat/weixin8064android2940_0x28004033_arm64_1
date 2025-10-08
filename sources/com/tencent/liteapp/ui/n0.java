package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27730e;

    public n0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, int i16) {
        this.f27730e = wxaLiteAppTransparentUI;
        this.f27729d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = WxaLiteAppTransparentUI.f27605p0;
        this.f27730e.L6(this.f27729d);
    }
}
