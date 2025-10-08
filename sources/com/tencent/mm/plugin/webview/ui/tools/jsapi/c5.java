package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class c5 implements pp4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f174912a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f174913b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174914c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f174915d;

    public c5(y0 y0Var, String str, String str2, gj4.y2 y2Var) {
        this.f174915d = y0Var;
        this.f174912a = str;
        this.f174913b = str2;
        this.f174914c = y2Var;
    }

    @Override // pp4.d
    public void a(boolean z16) {
        gj4.y2 y2Var = this.f174914c;
        y0 y0Var = this.f174915d;
        if (!z16) {
            y0Var.j5(y2Var, "install_download_task:fail", null);
            return;
        }
        String strB = com.tencent.mm.plugin.webview.model.o3.f172977a.b(this.f174912a, this.f174913b);
        if (strB != null) {
            ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightInstallStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            nr3.z.b(4001010, strB);
            SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightInstallStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        }
        y0Var.j5(y2Var, "install_download_task:ok", null);
    }
}
