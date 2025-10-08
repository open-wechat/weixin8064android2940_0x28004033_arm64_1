package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes12.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f27719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27720e;

    public k1(WxaLiteAppUI wxaLiteAppUI, HashMap map) {
        this.f27720e = wxaLiteAppUI;
        this.f27719d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        qf5.n.i().k(this.f27720e.f27561p, "setForbidRightGestureEnable", this.f27719d);
    }
}
