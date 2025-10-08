package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f27725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaseView f27726e;

    public m(WxaLiteAppBaseView wxaLiteAppBaseView, HashMap map) {
        this.f27726e = wxaLiteAppBaseView;
        this.f27725d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        qf5.n.i().k(this.f27726e.f27567h, "setForbidRightGestureEnable", this.f27725d);
    }
}
