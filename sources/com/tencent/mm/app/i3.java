package com.tencent.mm.app;

import android.os.Build;

/* loaded from: classes11.dex */
public final class i3 extends d3 {

    /* renamed from: k, reason: collision with root package name */
    public final c3 f50863k;

    /* renamed from: l, reason: collision with root package name */
    public final c3 f50864l;

    public i3() {
        super("system.info");
        new c3(this.f50694j, "BRAND", false, false, null, null, null).e(Build.BRAND);
        new c3(this.f50694j, "MODEL", false, false, null, null, null).e(Build.MODEL);
        new c3(this.f50694j, "FINGERPRINT", false, false, null, null, null).e(Build.FINGERPRINT);
        new c3(this.f50694j, "API_LEVEL", false, false, null, null, null).e(Integer.toString(Build.VERSION.SDK_INT));
        c3 c3Var = new c3(this.f50694j, "ARCH", false, false, null, null, null);
        c3Var.e(Build.CPU_ABI);
        this.f50863k = c3Var;
        this.f50864l = new c3(this.f50694j, "IMEI", false, false, null, null, null);
        new c3(this.f50694j, "MORE", false, false, null, null, null).e("MANUFACTURER:[" + Build.MANUFACTURER + "] DEVICE:[" + Build.DEVICE + "] PRODUCT:[" + Build.PRODUCT + "] BOARD:[" + Build.BOARD + "] DISPLAY:[" + Build.DISPLAY + "] VERSION.CODENAME:[" + Build.VERSION.CODENAME + "] VERSION.RELEASE:[" + Build.VERSION.RELEASE + "] VERSION.INCREMENTAL:[" + Build.VERSION.INCREMENTAL + "] HOST:[" + Build.HOST + "] TAGS:[" + Build.TAGS + "] TYPE:[" + Build.TYPE + "] USER:[" + Build.USER + "]");
    }
}
