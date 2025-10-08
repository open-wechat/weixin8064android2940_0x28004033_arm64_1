package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$DownloadPkgParam;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$DownloadPkgResult;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$DownloadPkgParam;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class x<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final x f71439d = new x();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        WxaPkgDownloaderExportServiceIPC$DownloadPkgParam wxaPkgDownloaderExportServiceIPC$DownloadPkgParam = (WxaPkgDownloaderExportServiceIPC$DownloadPkgParam) obj;
        String str = wxaPkgDownloaderExportServiceIPC$DownloadPkgParam.f71363d;
        int i16 = wxaPkgDownloaderExportServiceIPC$DownloadPkgParam.f71364e;
        try {
            m0 m0Var = (m0) m0.f71422d.b();
            if (m0Var != null) {
                m0Var.R6(str, i16, new v(rVar), new w(rVar));
            } else {
                if (!j1.b().f345558p) {
                    throw new nt0.c();
                }
                throw null;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WxaPkgDownloaderExportServiceIPC", "startDownloadPkg(appId:" + str + ", versionType:" + i16 + ") get exception:" + e16, null);
            if (rVar != null) {
                rVar.a(new WxaPkgDownloaderExportServiceIPC$DownloadPkgResult(false, null, null, -1, "Exception{" + e16 + '}', 6, null));
            }
        }
    }
}
