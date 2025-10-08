package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f84464d;

    public f(g gVar) {
        this.f84464d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f84464d;
        if (gVar.getParent() instanceof ViewGroup) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdLoadingSplash", "remove AdLoadingSplash", null);
            gVar.setVisibility(8);
            ((ViewGroup) gVar.getParent()).removeView(gVar);
            gVar.f84495d.f70480s = null;
        }
    }
}
