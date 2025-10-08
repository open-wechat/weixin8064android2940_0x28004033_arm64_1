package com.tencent.liteapp.ui;

import android.os.Vibrator;

/* loaded from: classes10.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27755e;

    public u0(WxaLiteAppUI wxaLiteAppUI, long j16) {
        this.f27755e = wxaLiteAppUI;
        this.f27754d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Vibrator vibrator = (Vibrator) this.f27755e.getSystemService("vibrator");
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(this.f27754d);
    }
}
