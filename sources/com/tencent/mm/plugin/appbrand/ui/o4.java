package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class o4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p4 f84668d;

    public o4(p4 p4Var) {
        this.f84668d = p4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "animateHide, remove splash", null);
        p4 p4Var = this.f84668d;
        p4Var.f84687e.f84730e.setVisibility(8);
        ((ViewGroup) p4Var.f84686d).removeView(p4Var.f84687e.f84730e);
        di5.a aVar = p4Var.f84687e.f84729d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
