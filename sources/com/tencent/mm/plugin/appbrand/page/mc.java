package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class mc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ nc f81790d;

    public mc(nc ncVar) {
        this.f81790d = ncVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f81790d.f81825d.H(), KSProcessWeAppLaunch.stepInjectWAPageFrameHtml);
    }
}
