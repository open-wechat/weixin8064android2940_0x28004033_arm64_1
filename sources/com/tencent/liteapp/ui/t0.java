package com.tencent.liteapp.ui;

/* loaded from: classes6.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27752e;

    public t0(WxaLiteAppUI wxaLiteAppUI, int i16) {
        this.f27752e = wxaLiteAppUI;
        this.f27751d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27752e.getWindow().getDecorView().setSystemUiVisibility(this.f27751d);
    }
}
