package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class w {
    public static void a(boolean z16, boolean z17, com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var, z zVar) {
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "sendIORequest, fileAppend = %b, fileUpdate = %b", Boolean.valueOf(z16), Boolean.valueOf(z17));
        int i16 = n0Var.field_maxRetryTimes;
        if (i16 > 0 && n0Var.field_retryTimes <= 0 && !z17) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "record_maxRetryTimes = %d, record_retryTimes = %d, retry times out, skip", Integer.valueOf(i16), Integer.valueOf(n0Var.field_retryTimes));
            return;
        }
        n0Var.field_reportId = zVar.f179343p;
        n0Var.field_status = 0;
        if (z17) {
            int i17 = zVar.f179358e;
            n0Var.field_maxRetryTimes = i17;
            n0Var.field_retryTimes = i17;
            n0Var.field_fileUpdated = true;
            n0Var.field_priority = zVar.f179364k;
            long j16 = zVar.f179353z;
            if (j16 > 0) {
                n0Var.field_fileSize = j16;
            }
            n0Var.field_filePath = c0.b(zVar.f179355b);
            com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.g(n0Var, true);
        } else {
            n0Var.field_retryTimes--;
            n0Var.field_priority = zVar.f179364k;
            com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.g(n0Var, true);
            e0.a(n0Var.field_reportId, 12L);
        }
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        if (l0Var.c(zVar.f179355b)) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "urlKey = %s is already downloading", zVar.f179355b);
            if (zVar.A) {
                e0.a(zVar.f179343p, 9L);
                e0.a(zVar.f179343p, 44L);
                return;
            }
            return;
        }
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoCacheLogic", "urlKey = %s, post network task", zVar.f179355b);
        if (z17 && !z16) {
            p pVarC = p.c();
            int i18 = n0Var.field_resType;
            int i19 = n0Var.field_subType;
            String str = n0Var.field_groupId2;
            boolean z18 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            pVarC.i(i18, i19, 0, str.equals("NewXml"));
        }
        t tVarD = t.d(n0Var);
        tVarD.f179339o = z16;
        tVarD.f179338n = zVar.f179352y;
        if (!z16) {
            up4.a.a(tVarD.b());
            up4.a.a(tVarD.b() + ".decompressed");
            up4.a.a(tVarD.b() + ".decrypted");
        }
        e0.e(n0Var.field_resType, n0Var.field_subType, x8.O(n0Var.field_fileVersion, 0), (int) n0Var.field_reportId, 76);
        l0Var.a(tVarD);
    }
}
