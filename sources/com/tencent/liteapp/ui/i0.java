package com.tencent.liteapp.ui;

/* loaded from: classes8.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27688e;

    public i0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, int i16) {
        this.f27688e = wxaLiteAppTransparentUI;
        this.f27687d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27688e.getWindow().getDecorView().setSystemUiVisibility(this.f27687d);
    }
}
