package com.tencent.mm.plugin.fts.ui;

/* loaded from: classes9.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseMainUI f129792d;

    public k0(FTSBaseMainUI fTSBaseMainUI) {
        this.f129792d = fTSBaseMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainUI", " finish", null);
        super/*com.tencent.mm.ui.vas.VASActivity*/.finish();
    }
}
