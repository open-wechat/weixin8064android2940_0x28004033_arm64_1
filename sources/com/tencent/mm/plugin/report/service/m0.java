package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class m0 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f148957d;

    public m0(g0 g0Var, Runnable runnable) {
        this.f148957d = runnable;
    }

    @Override // sg0.t
    public void b() {
        m2.j("MicroMsg.ReportManagerKvCheck", "Delay report", null);
        this.f148957d.run();
    }
}
