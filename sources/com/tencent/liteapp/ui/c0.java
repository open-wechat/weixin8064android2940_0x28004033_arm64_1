package com.tencent.liteapp.ui;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* loaded from: classes8.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f27656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27657f;

    public c0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, long j16, int i16) {
        this.f27657f = wxaLiteAppTransparentUI;
        this.f27655d = j16;
        this.f27656e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Vibrator vibrator = (Vibrator) this.f27657f.getSystemService("vibrator");
        if (vibrator == null) {
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        long j16 = this.f27655d;
        if (i16 < 26 || !vibrator.hasAmplitudeControl()) {
            vibrator.vibrate(j16);
        } else {
            vibrator.vibrate(VibrationEffect.createOneShot(j16, this.f27656e));
        }
    }
}
