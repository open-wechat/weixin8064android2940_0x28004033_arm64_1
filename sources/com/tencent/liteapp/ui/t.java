package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes10.dex */
public class t implements tc.g {

    /* renamed from: a */
    public int f27748a = 0;

    /* renamed from: b */
    public boolean f27749b = false;

    /* renamed from: c */
    public final /* synthetic */ WxaLiteAppFragment f27750c;

    public t(WxaLiteAppFragment wxaLiteAppFragment) {
        this.f27750c = wxaLiteAppFragment;
    }

    @Override // tc.g
    public void a(boolean z16, int i16) {
        int[] iArr = new int[2];
        WxaLiteAppFragment wxaLiteAppFragment = this.f27750c;
        wxaLiteAppFragment.f27590s.getLocationInWindow(iArr);
        this.f27748a = iArr[1] + i16;
        this.f27749b = z16;
        rc.c.c("WxaLiteAp.WxaLiteAppFragment", "keyboardStateChange shown=%b h=%d curHeight=%d l=%d", Boolean.valueOf(z16), Integer.valueOf(this.f27748a), Integer.valueOf(i16), Integer.valueOf(iArr[1]));
        qf5.n nVarI = qf5.n.i();
        int i17 = wxaLiteAppFragment.f27548e.f372716a;
        boolean z17 = this.f27749b;
        int i18 = this.f27748a;
        HashMap map = new HashMap();
        map.put("shown", Boolean.valueOf(z17));
        map.put("height", Integer.valueOf(i18));
        nVarI.k(i17, "notifyKeyboardChanged", map);
    }
}
