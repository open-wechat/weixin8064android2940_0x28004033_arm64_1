package com.tencent.liteapp.ui;

import android.app.Activity;

/* loaded from: classes6.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f27736e;

    public p(WxaLiteAppBaseView wxaLiteAppBaseView, boolean z16, Activity activity) {
        this.f27735d = z16;
        this.f27736e = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f27735d;
        Activity activity = this.f27736e;
        if (z16) {
            activity.getWindow().clearFlags(8192);
        } else {
            activity.getWindow().addFlags(8192);
        }
    }
}
