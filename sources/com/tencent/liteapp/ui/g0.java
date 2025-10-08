package com.tencent.liteapp.ui;

import android.content.Intent;

/* loaded from: classes12.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f27677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27678e;

    public g0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, Intent intent) {
        this.f27678e = wxaLiteAppTransparentUI;
        this.f27677d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = this.f27677d;
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = this.f27678e;
        wxaLiteAppTransparentUI.setResult(-1, intent);
        wxaLiteAppTransparentUI.finish();
    }
}
