package com.tencent.mm.plugin.mall.ui;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinearLayout f139687d;

    /* renamed from: e */
    public final /* synthetic */ MallIndexOSUIv2 f139688e;

    public p0(MallIndexOSUIv2 mallIndexOSUIv2, LinearLayout linearLayout) {
        this.f139688e = mallIndexOSUIv2;
        this.f139687d = linearLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f139688e.I = this.f139687d.getHeight();
    }
}
