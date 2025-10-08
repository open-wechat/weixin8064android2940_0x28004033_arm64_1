package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class q implements em4.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WepkgDownloadProcessTask f178238a;

    public q(WepkgDownloadProcessTask wepkgDownloadProcessTask) {
        this.f178238a = wepkgDownloadProcessTask;
    }

    @Override // em4.h
    public void a(String str, String str2, WePkgDownloader$IWepkgUpdateCallback$RetCode wePkgDownloader$IWepkgUpdateCallback$RetCode) {
        m2.j("MicroMsg.Wepkg.WepkgDownloadProcessTask", "onPkgUpdatingCallback errCode:%s", wePkgDownloader$IWepkgUpdateCallback$RetCode);
        WepkgDownloadProcessTask wepkgDownloadProcessTask = this.f178238a;
        wepkgDownloadProcessTask.f178136i = str;
        wepkgDownloadProcessTask.f178143s = str2;
        wepkgDownloadProcessTask.f178144t = wePkgDownloader$IWepkgUpdateCallback$RetCode;
        wepkgDownloadProcessTask.r();
        wepkgDownloadProcessTask.c();
    }
}
