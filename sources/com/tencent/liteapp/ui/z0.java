package com.tencent.liteapp.ui;

import android.content.Intent;

/* loaded from: classes12.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f27774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27775e;

    public z0(WxaLiteAppUI wxaLiteAppUI, Intent intent) {
        this.f27775e = wxaLiteAppUI;
        this.f27774d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = this.f27774d;
        WxaLiteAppUI wxaLiteAppUI = this.f27775e;
        wxaLiteAppUI.setResult(-1, intent);
        wxaLiteAppUI.finish();
    }
}
