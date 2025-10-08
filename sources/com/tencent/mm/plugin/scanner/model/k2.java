package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public final class k2 implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f149641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f149642e;

    public k2(int i16, boolean z16) {
        this.f149641d = i16;
        this.f149642e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String reportString;
        if (h1.f149569k == b1.f149491e) {
            reportString = h1.f149568j.getReportString();
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanFastFocusEngineManager", "getReportString is not init", null);
            reportString = "";
        }
        x3.h(new j2(this.f149641d, reportString, this.f149642e));
    }
}
