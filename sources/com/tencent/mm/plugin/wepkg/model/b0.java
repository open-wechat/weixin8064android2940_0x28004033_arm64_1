package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class b0 implements em4.h {

    /* renamed from: a */
    public final /* synthetic */ c0 f178182a;

    public b0(c0 c0Var) {
        this.f178182a = c0Var;
    }

    @Override // em4.h
    public void a(String str, String str2, WePkgDownloader$IWepkgUpdateCallback$RetCode wePkgDownloader$IWepkgUpdateCallback$RetCode) {
        m2.j("MicroMsg.Wepkg.WepkgProcessTaskPerformer", "onPkgUpdatingCallback errCode:%s", wePkgDownloader$IWepkgUpdateCallback$RetCode);
        c0 c0Var = this.f178182a;
        WepkgDownloadProcessTask wepkgDownloadProcessTask = c0Var.f178184d;
        wepkgDownloadProcessTask.f178136i = str;
        wepkgDownloadProcessTask.f178143s = str2;
        wepkgDownloadProcessTask.f178144t = wePkgDownloader$IWepkgUpdateCallback$RetCode;
        a aVar = c0Var.f178185e;
        if (aVar != null) {
            aVar.a(wepkgDownloadProcessTask);
        }
    }
}
