package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import nt0.kc;

/* loaded from: classes7.dex */
public class q4 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f178825d;

    public q4(s4 s4Var) {
        this.f178825d = s4Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        s4 s4Var = this.f178825d;
        String str2 = s4Var.f178850q;
        if (i16 == -21005) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttachForHandOff", "summerbig cdnCallback ERR_CNDCOM_MEDIA_IS_UPLOADING clientid:%s", s4Var.f178850q);
            s4Var.f178847n = false;
            s4Var.f178848o.removeMessages(1);
            return 0;
        }
        if (i16 != 0) {
            s4Var.f178847n = false;
            s4Var.f178848o.removeMessages(1);
            ((mx2.i) bv4.n0.c(mx2.i.class)).gh(s4Var.f178843g, "");
            return 0;
        }
        d dVar = s4Var.f178844h;
        long j16 = dVar.field_status;
        if (j16 == 105) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttachForHandOff", "attach upload has paused, status:%d", Long.valueOf(j16));
            s4Var.f178847n = false;
            s4Var.f178848o.removeMessages(1);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(s4Var.f178850q);
            return 0;
        }
        if (fVar != null) {
            dVar.field_lastModifyTime = kc.e();
            d dVar2 = s4Var.f178844h;
            long j17 = fVar.field_finishedLength;
            dVar2.field_offset = j17;
            s4Var.f178845i = j17;
            return 0;
        }
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttachForHandOff", "summerbig cdnCallback sceneResult.retCode :%d arg[%s] info[%s]", Integer.valueOf(i17), gVar.field_arg, gVar.field_transInfo, "", "", "", "", "", "", "", gVar.f214924b);
                s4Var.f178847n = false;
                s4Var.f178848o.removeMessages(1);
                ((mx2.i) bv4.n0.c(mx2.i.class)).gh(s4Var.f178843g, "");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttachForHandOff", "summerbig cdnCallback upload attach by cdn, isHitCacheUpload: %d, onlyCheckExist[%b], exist[%b], signature[%s]", Integer.valueOf(gVar.field_UploadHitCacheType), Boolean.valueOf(z16), Boolean.valueOf(gVar.field_exist_whencheck), x8.G1(s4Var.f178844h.field_signature));
                s4Var.f178847n = false;
                s4Var.f178848o.removeMessages(1);
                ((mx2.i) bv4.n0.c(mx2.i.class)).hf(s4Var.f178843g, gVar.field_fileId, gVar.field_aesKey);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
