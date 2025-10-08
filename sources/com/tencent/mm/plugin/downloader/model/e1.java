package com.tencent.mm.plugin.downloader.model;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class e1 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ f1 f91662d;

    public e1(f1 f1Var) {
        this.f91662d = f1Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (fVar != null) {
            fVar.toString();
        }
        if (gVar != null) {
            gVar.toString();
        }
        if (i16 == -21006) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "duplicate request, ignore this request, media id is %s", str);
            return 0;
        }
        f1 f1Var = this.f91662d;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileWebNetDownloader", "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            f1.g(f1Var, str, 4, i16, null);
            return 0;
        }
        if (fVar == null) {
            if (gVar != null) {
                int i17 = gVar.field_retCode;
                if (i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileWebNetDownloader", "cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", str, Integer.valueOf(i17), gVar);
                    f1.g(f1Var, str, 4, gVar.field_retCode, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "cdn trans suceess, media id : %s", str);
                    f1.g(f1Var, str, 3, 0, null);
                }
            }
            return 0;
        }
        long j16 = fVar.field_finishedLength;
        long j17 = fVar.field_toltalLength;
        f1Var.getClass();
        os1.a aVarE = m0.e(str);
        Object[] objArr = new Object[4];
        objArr[0] = Boolean.valueOf(aVarE != null);
        objArr[1] = str;
        objArr[2] = Long.valueOf(j16);
        objArr[3] = Long.valueOf(j17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "updateProgressChange, info is %s %s %d %d", objArr);
        if (aVarE != null) {
            HashMap map = f1Var.f91670d;
            Long l16 = (Long) map.get(aVarE.field_downloadUrl);
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (l16 == null || lValueOf.longValue() - l16.longValue() >= 500) {
                map.put(aVarE.field_downloadUrl, lValueOf);
                aVarE.field_status = 1;
                aVarE.field_downloadedSize = j16;
                aVarE.field_totalSize = j17;
                m0.k(aVarE);
                f1Var.f91849a.f(aVarE.field_downloadId, str, j16, j17);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
