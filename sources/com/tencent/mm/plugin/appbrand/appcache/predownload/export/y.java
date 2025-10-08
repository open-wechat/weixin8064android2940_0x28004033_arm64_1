package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.content.ContentValues;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.plugin.appbrand.service.g5;

/* loaded from: classes6.dex */
public final class y implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g5 f71440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f5 f71441e;

    public y(g5 g5Var, f5 f5Var) {
        this.f71440d = g5Var;
        this.f71441e = f5Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        WxaPkgDownloaderExportServiceIPC$DownloadPkgResult wxaPkgDownloaderExportServiceIPC$DownloadPkgResult = (WxaPkgDownloaderExportServiceIPC$DownloadPkgResult) obj;
        if (!wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71365d) {
            f5 f5Var = this.f71441e;
            if (f5Var != null) {
                f5Var.a(wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71368g, wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71369h);
                return;
            }
            return;
        }
        w8 w8Var = new w8();
        ContentValues contentValues = wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71366e;
        kotlin.jvm.internal.o.d(contentValues);
        w8Var.convertFrom(contentValues, true);
        String str = wxaPkgDownloaderExportServiceIPC$DownloadPkgResult.f71367f;
        kotlin.jvm.internal.o.d(str);
        g5 g5Var = this.f71440d;
        if (g5Var != null) {
            g5Var.a(w8Var, str);
        }
    }
}
