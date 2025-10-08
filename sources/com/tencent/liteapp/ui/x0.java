package com.tencent.liteapp.ui;

/* loaded from: classes6.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27766e;

    public x0(WxaLiteAppUI wxaLiteAppUI, boolean z16) {
        this.f27766e = wxaLiteAppUI;
        this.f27765d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f27765d;
        WxaLiteAppUI wxaLiteAppUI = this.f27766e;
        if (z16) {
            wxaLiteAppUI.getWindow().clearFlags(8192);
        } else {
            wxaLiteAppUI.getWindow().addFlags(8192);
        }
    }
}
