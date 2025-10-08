package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.service.f5;

/* loaded from: classes6.dex */
public final class w implements f5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f71437a;

    public w(com.tencent.mm.ipcinvoker.r rVar) {
        this.f71437a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.f5
    public final void a(int i16, String str) {
        com.tencent.mm.ipcinvoker.r rVar = this.f71437a;
        if (rVar != null) {
            rVar.a(new WxaPkgDownloaderExportServiceIPC$DownloadPkgResult(false, null, null, i16, str, 6, null));
        }
    }
}
