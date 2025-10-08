package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t0 f91819d;

    /* renamed from: e */
    public final /* synthetic */ os1.a f91820e;

    /* renamed from: f */
    public final /* synthetic */ y0 f91821f;

    public v0(y0 y0Var, t0 t0Var, os1.a aVar) {
        this.f91821f = y0Var;
        this.f91819d = t0Var;
        this.f91820e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f91819d.getClass();
        y0 y0Var = this.f91821f;
        os1.a aVar = this.f91820e;
        long jH = y0Var.h(aVar);
        if (jH <= 0) {
            aVar.field_status = 4;
            m0.k(aVar);
            y0Var.f91849a.c(aVar.field_downloadId, 901, false);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", "addDownloadTask Failed: Invalid downloadId", null);
            return;
        }
        aVar.field_sysDownloadId = jH;
        aVar.field_status = 1;
        m0.k(aVar);
        y0Var.f91849a.i(aVar.field_downloadId, aVar.field_filePath);
        if (r0.i().m(aVar.field_downloadId)) {
            r0 r0VarI = r0.i();
            long j16 = aVar.field_downloadId;
            r0VarI.getClass();
            ((HashMap) r0.f91760h).put(Long.valueOf(j16), Long.valueOf(jH));
            a3.f181960a.getSharedPreferences("off_line_download_ids", 0).edit().putLong(j16 + "", jH).commit();
        }
        y0Var.f91840e.add(Long.valueOf(aVar.field_downloadId));
        if (y0Var.f91841f.e()) {
            y0Var.f91841f.c(100L, 100L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloaderImpl23", "addDownloadTask: id: %d, url: %s, path: %s", Long.valueOf(aVar.field_downloadId), aVar.field_downloadUrl, aVar.field_filePath);
    }
}
