package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class r0 extends a {

    /* renamed from: b */
    public final /* synthetic */ a f178242b;

    /* renamed from: c */
    public final /* synthetic */ boolean f178243c;

    /* renamed from: d */
    public final /* synthetic */ String f178244d;

    /* renamed from: e */
    public final /* synthetic */ p0 f178245e;

    public r0(p0 p0Var, a aVar, boolean z16, String str) {
        this.f178245e = p0Var;
        this.f178242b = aVar;
        this.f178243c = z16;
        this.f178244d = str;
    }

    @Override // com.tencent.mm.plugin.wepkg.model.a
    public void a(BaseWepkgProcessTask baseWepkgProcessTask) {
        boolean z16 = baseWepkgProcessTask instanceof WepkgDownloadProcessTask;
        String str = this.f178244d;
        boolean z17 = this.f178243c;
        p0 p0Var = this.f178245e;
        if (!z16) {
            p0Var.f(z17, str, 2);
            return;
        }
        WepkgDownloadProcessTask wepkgDownloadProcessTask = (WepkgDownloadProcessTask) baseWepkgProcessTask;
        WePkgDownloader$IWepkgUpdateCallback$RetCode wePkgDownloader$IWepkgUpdateCallback$RetCode = wepkgDownloadProcessTask.f178144t;
        WePkgDownloader$IWepkgUpdateCallback$RetCode wePkgDownloader$IWepkgUpdateCallback$RetCode2 = WePkgDownloader$IWepkgUpdateCallback$RetCode.OK;
        a aVar = this.f178242b;
        if (wePkgDownloader$IWepkgUpdateCallback$RetCode == wePkgDownloader$IWepkgUpdateCallback$RetCode2 && !x8.K0(wepkgDownloadProcessTask.f178136i) && !x8.K0(wepkgDownloadProcessTask.f178143s)) {
            o0.h(wepkgDownloadProcessTask.f178136i, wepkgDownloadProcessTask.f178143s, true, aVar);
            return;
        }
        if (aVar != null) {
            WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
            wepkgCrossProcessTask.f178117f = false;
            aVar.a(wepkgCrossProcessTask);
        }
        p0Var.f(z17, str, 1);
    }
}
