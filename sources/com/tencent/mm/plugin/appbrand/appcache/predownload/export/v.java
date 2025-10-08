package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.g5;

/* loaded from: classes6.dex */
public final class v implements g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f71435a;

    public v(com.tencent.mm.ipcinvoker.r rVar) {
        this.f71435a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.g5
    public final void a(w8 record, String filePath) {
        kotlin.jvm.internal.o.g(record, "record");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        com.tencent.mm.ipcinvoker.r rVar = this.f71435a;
        if (rVar != null) {
            rVar.a(new WxaPkgDownloaderExportServiceIPC$DownloadPkgResult(true, record.convertTo(), filePath, 0, null, 24, null));
        }
    }
}
