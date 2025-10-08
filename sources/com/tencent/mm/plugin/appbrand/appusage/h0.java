package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yr.i f72042d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f72043e;

    public h0(yr.i iVar, boolean z16) {
        this.f72042d = iVar;
        this.f72043e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        yr.i iVar = this.f72042d;
        if (iVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "ljd stopLoading after db update", null);
            ((com.tencent.mm.plugin.taskbar.ui.y1) iVar).a(this.f72043e, j0.f72069h);
        }
    }
}
