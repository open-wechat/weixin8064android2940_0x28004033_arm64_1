package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.ViewConfiguration;

/* loaded from: classes12.dex */
public class b5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d5 f86110d;

    public b5(d5 d5Var) {
        this.f86110d = d5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d5 d5Var = this.f86110d;
        d5Var.f86155f = true;
        String str = d5Var.f86151b;
        d5Var.f86150a.postDelayed(d5Var.f86157h, ViewConfiguration.getLongPressTimeout());
    }
}
