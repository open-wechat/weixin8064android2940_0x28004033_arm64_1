package com.tencent.mm.plugin.downloader.model;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes9.dex */
public class w implements rn1.g {

    /* renamed from: a */
    public final /* synthetic */ b0 f91825a;

    public w(b0 b0Var) {
        this.f91825a = b0Var;
    }

    public void a(String str, int i16, int i17, String str2) {
        boolean z16;
        os1.a aVarE = m0.e(str);
        if (aVarE == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 18L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "onDownloadTaskStateChanged, info is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "onDownloadTaskStateChanged, url = %s, state = %d, errCode = %d, errMsg = %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        if (i16 == 1) {
            m0.l(aVarE.field_downloadUrl, 1);
            return;
        }
        b0 b0Var = this.f91825a;
        if (i16 == 3) {
            aVarE.field_finishTime = System.currentTimeMillis();
            long j16 = aVarE.field_totalSize;
            aVarE.field_downloadedSize = j16;
            aVarE.field_status = 6;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "download succeed, downloadedSize = %d, startSize = %d", Long.valueOf(j16), Long.valueOf(aVarE.field_startSize));
            m0.k(aVarE);
            m0.l(aVarE.field_downloadUrl, 6);
            b0Var.f91849a.b(aVarE.field_downloadId);
            Intent intent = new Intent();
            intent.putExtra(FileDownloadService.f91596n, 1);
            intent.setClass(b0Var.f91620c, FileDownloadService.class);
            intent.putExtra(FileDownloadService.f91595m, aVarE.field_downloadId);
            try {
                oq4.l.A(intent);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileCDNDownloader", e16.getMessage(), null);
            }
            b0Var.h(aVarE.field_downloadUrl);
            b0Var.f91625h.remove(aVarE.field_downloadUrl);
            b0Var.f91626i.remove(aVarE.field_downloadUrl);
            return;
        }
        if (i16 != 4) {
            return;
        }
        if ((i17 != 21009 && i17 != 21020) || u0.a(aVarE.field_totalSize)) {
            z16 = false;
        } else {
            if (u0.c(aVarE.field_totalSize)) {
                b0Var.e(aVarE);
                return;
            }
            z16 = true;
        }
        aVarE.field_finishTime = System.currentTimeMillis();
        aVarE.field_errCode = Math.abs(i17);
        aVarE.field_status = 4;
        if (w4.y(a3.f181960a) && aVarE.field_downloadInWifi) {
            aVarE.field_downloadInWifi = false;
            aVarE.field_reserveInWifi = false;
        }
        m0.k(aVarE);
        b0Var.f91849a.c(aVarE.field_downloadId, Math.abs(i17), false);
        this.f91825a.j(aVarE.field_downloadUrl, 4, 0, false, z16);
        b0Var.f91625h.remove(aVarE.field_downloadUrl);
        b0Var.f91626i.remove(aVarE.field_downloadUrl);
    }
}
