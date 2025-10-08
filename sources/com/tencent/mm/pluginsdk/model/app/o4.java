package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import nt0.kc;
import nt0.n8;

/* loaded from: classes7.dex */
public class o4 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ p4 f178759d;

    public o4(p4 p4Var) {
        this.f178759d = p4Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        p4 p4Var = this.f178759d;
        String str2 = p4Var.f178791t;
        l5.aa().get(p4Var.f178783i, p4Var.f178780f);
        if (i16 == -21005) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback ERR_CNDCOM_MEDIA_IS_UPLOADING clientid:%s", p4Var.f178791t);
            return 0;
        }
        if (i16 != 0) {
            t0.N(p4Var.f178780f.systemRowid, ms.a.b(i16));
            l5.aa().get(p4Var.f178783i, p4Var.f178780f);
            p4Var.f178780f.field_signature = "";
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback startRet[%d] rowid[%d], reset signature ret[%b]", Integer.valueOf(i16), Long.valueOf(p4Var.f178783i), Boolean.valueOf(l5.aa().update(p4Var.f178780f, new String[0])));
            p4Var.f178779e.onSceneEnd(3, i16, "", p4Var);
            p4.K(p4Var, null);
            return 0;
        }
        d dVar = p4Var.f178780f;
        long j16 = dVar.field_status;
        if (j16 == 105) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "attach upload has paused, status:%d, rowid:%d", Long.valueOf(j16), Long.valueOf(p4Var.f178783i));
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(p4Var.f178791t);
            p4Var.f178779e.onSceneEnd(3, i16, "attach  has paused, status" + p4Var.f178780f.field_status, p4Var);
            return 0;
        }
        if (fVar != null) {
            dVar.field_lastModifyTime = kc.e();
            p4Var.f178780f.field_offset = fVar.field_finishedLength;
            boolean zUpdate = l5.aa().update(p4Var.f178780f, new String[0]);
            if (!zUpdate) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback onGYNetEnd update info ret:" + zUpdate, null);
                eo.k.a();
                p4Var.getClass();
                p4Var.f178779e.onSceneEnd(3, i16, "", p4Var);
            }
            return 0;
        }
        if (gVar != null) {
            p4.K(p4Var, gVar.field_filemd5);
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback sceneResult.retCode :%d arg[%s] info[%s]", Integer.valueOf(i17), gVar.field_arg, gVar.field_transInfo, "", "", "", "", "", "", "", gVar.f214924b);
                t0.N(p4Var.f178780f.systemRowid, ms.a.a(gVar.field_retCode));
                l5.aa().get(p4Var.f178783i, p4Var.f178780f);
                p4Var.f178780f.field_signature = "";
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback startRet[%d] sceneResult.field_retCode[%d], rowid[%d], reset signature ret[%b]", Integer.valueOf(i16), Integer.valueOf(gVar.field_retCode), Long.valueOf(p4Var.f178783i), Boolean.valueOf(l5.aa().update(p4Var.f178780f, new String[0])));
                p4Var.f178779e.onSceneEnd(3, gVar.field_retCode, "", p4Var);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback upload attach by cdn, isHitCacheUpload: %d, onlyCheckExist[%b], exist[%b], signature[%s]", Integer.valueOf(gVar.field_UploadHitCacheType), Boolean.valueOf(z16), Boolean.valueOf(gVar.field_exist_whencheck), x8.G1(p4Var.f178780f.field_signature));
                if (!z16) {
                    a(i16, gVar);
                } else if (gVar.field_exist_whencheck) {
                    n8.e().g(new mp4.e(p4Var.f178781g, p4Var.f178780f.field_fileFullPath, p4Var.f178782h, new h4(this, i16, gVar)));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig upload check but not exist", null);
                    n8.e().g(new mp4.e((rn0.q) null, p4Var.f178780f.field_fileFullPath, p4Var.f178782h, new j4(this, i16)));
                }
            }
        }
        return 0;
    }

    public final void a(int i16, dm.g gVar) {
        p4 p4Var = this.f178759d;
        p4Var.f178780f.field_status = 199L;
        boolean zUpdate = l5.aa().update(p4Var.f178780f, new String[0]);
        if (zUpdate) {
            d dVar = p4Var.f178780f;
            t0.y(dVar.field_msgInfoId, dVar.field_msgInfoTalker, dVar.field_mediaSvrId, gVar, true);
            d dVar2 = p4Var.f178780f;
            n8.e().g(new z3(dVar2.field_msgInfoTalker, dVar2.field_msgInfoId, true, gVar, new n4(this, gVar), p4Var.f178787p, dVar2));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback onGYNetEnd update info ret:" + zUpdate, null);
        eo.k.a();
        p4Var.getClass();
        p4Var.f178779e.onSceneEnd(3, i16, "", p4Var);
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
