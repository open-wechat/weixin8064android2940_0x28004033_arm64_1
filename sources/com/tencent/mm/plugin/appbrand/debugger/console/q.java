package com.tencent.mm.plugin.appbrand.debugger.console;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f73280d;

    public q(v vVar) {
        this.f73280d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f73280d;
        int measuredHeight = vVar.getMeasuredHeight();
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "<init>, measured, measuredHeight: " + measuredHeight, null);
        vVar.setTranslationY((float) measuredHeight);
        vVar.setVisibility(0);
        vVar.b();
    }
}
