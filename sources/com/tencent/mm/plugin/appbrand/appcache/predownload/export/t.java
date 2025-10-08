package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "kotlin.jvm.PlatformType", "it", "Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$DownloadPkgParam;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class t<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final t f71433a = new t();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        WxaPkgDownloaderExportServiceIPC$DownloadPkgParam wxaPkgDownloaderExportServiceIPC$DownloadPkgParam = (WxaPkgDownloaderExportServiceIPC$DownloadPkgParam) obj;
        String str = wxaPkgDownloaderExportServiceIPC$DownloadPkgParam.f71363d;
        int i16 = wxaPkgDownloaderExportServiceIPC$DownloadPkgParam.f71364e;
        m0 m0Var = (m0) m0.f71422d.b();
        if (m0Var != null) {
            return new IPCBoolean(m0Var.E5(str, i16));
        }
        if (j1.b().f345558p) {
            throw null;
        }
        throw new nt0.c();
    }
}
