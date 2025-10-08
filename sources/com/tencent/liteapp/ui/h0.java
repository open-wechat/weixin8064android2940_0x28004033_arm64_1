package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes12.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f27682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27683e;

    public h0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, HashMap map) {
        this.f27683e = wxaLiteAppTransparentUI;
        this.f27682d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        qf5.n.i().k(this.f27683e.f27604n, "setForbidRightGestureEnable", this.f27682d);
    }
}
