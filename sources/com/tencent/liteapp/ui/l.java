package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes10.dex */
public class l implements tc.g {

    /* renamed from: a, reason: collision with root package name */
    public int f27721a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f27722b = false;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaseView f27723c;

    public l(WxaLiteAppBaseView wxaLiteAppBaseView) {
        this.f27723c = wxaLiteAppBaseView;
    }

    @Override // tc.g
    public void a(boolean z16, int i16) {
        int[] iArr = new int[2];
        WxaLiteAppBaseView wxaLiteAppBaseView = this.f27723c;
        wxaLiteAppBaseView.getLocationInWindow(iArr);
        this.f27721a = iArr[1] + i16;
        this.f27722b = z16;
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "keyboardStateChange shown=%b h=%d curHeight=%d l=%d", Boolean.valueOf(z16), Integer.valueOf(this.f27721a), Integer.valueOf(i16), Integer.valueOf(iArr[1]));
        qf5.n nVarI = qf5.n.i();
        int i17 = wxaLiteAppBaseView.f27567h;
        boolean z17 = this.f27722b;
        int i18 = this.f27721a;
        HashMap map = new HashMap();
        map.put("shown", Boolean.valueOf(z17));
        map.put("height", Integer.valueOf(i18));
        nVarI.k(i17, "notifyKeyboardChanged", map);
        if (z16) {
            return;
        }
        wxaLiteAppBaseView.f27565f.f372719d.clearFocus();
    }
}
