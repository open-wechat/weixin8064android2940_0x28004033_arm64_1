package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ HashMap f27760d;

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppFragment f27761e;

    public w(WxaLiteAppFragment wxaLiteAppFragment, HashMap map) {
        this.f27761e = wxaLiteAppFragment;
        this.f27760d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        qf5.n.i().k(this.f27761e.f27554n, "setForbidRightGestureEnable", this.f27760d);
    }
}
