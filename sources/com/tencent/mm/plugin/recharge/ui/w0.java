package com.tencent.mm.plugin.recharge.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f146031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146032e;

    public w0(RechargeUI rechargeUI, Bitmap bitmap) {
        this.f146032e = rechargeUI;
        this.f146031d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146032e.f145911n.setImageBitmap(this.f146031d);
    }
}
