package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.autogen.events.WebviewReportTmplTransferEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.ByteArrayOutputStream;
import nt0.n8;

/* loaded from: classes7.dex */
public class w3 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f178887d;

    public w3(x3 x3Var) {
        this.f178887d = x3Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        WebviewReportTmplTransferEvent webviewReportTmplTransferEvent;
        int i17;
        x3 x3Var = this.f178887d;
        String str2 = x3Var.f178907q;
        if (i16 == -21005) {
            String str3 = x3Var.f178907q;
            return 0;
        }
        i8 i8VarCh = sn0.g0.ch(x3Var.f178899f.V0(), x3Var.f178899f.getMsgId());
        if (i16 != 0) {
            i8VarCh.C1(5);
            ms.a.e(i8VarCh.getMsgId(), ms.a.b(i16));
            ql3.f.INSTANCE.idkeyStat(111L, 34L, 1L, true);
            ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
            x3Var.f178898e.onSceneEnd(3, i16, "", x3Var);
            return 0;
        }
        if (gVar != null) {
            int i18 = gVar.field_retCode;
            if (i18 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendAppMsg", "cdntra sceneResult.retCode :%d arg[%s] info[%s]", Integer.valueOf(i18), gVar.field_arg, gVar.field_transInfo, "", "", "", "", "", "", "", gVar.f214924b);
                i8VarCh.C1(5);
                ms.a.e(i8VarCh.getMsgId(), ms.a.a(gVar.field_retCode));
                ql3.f.INSTANCE.idkeyStat(111L, 34L, 1L, true);
                ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
                x3Var.f178898e.onSceneEnd(3, gVar.field_retCode, "", x3Var);
            } else {
                if (x3Var.f178911u > 0 && gVar.field_fileLength > 0 && i8VarCh.getType() != 738197553) {
                    nh5.a.g("SendAppMsgThumbTooBig " + x3Var.f178911u + "," + gVar.field_fileLength + "," + gVar.field_fileId, x3Var.f178911u * 2 > gVar.field_fileLength);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsg", "summersafecdn cdnCallback upload attach by cdn, isHitCacheUpload: %d, onlyCheckExist[%b], exist[%b], aesKey[%s], md5[%s]", Integer.valueOf(gVar.field_UploadHitCacheType), Boolean.valueOf(z16), Boolean.valueOf(gVar.field_exist_whencheck), x8.G1(gVar.field_aesKey), gVar.field_filemd5);
                if (i8VarCh.getType() == 738197553) {
                    t0.y(i8VarCh.getMsgId(), i8VarCh.V0(), "", gVar, false);
                }
                rn0.q qVarU = rn0.q.u(i8VarCh.j());
                if (qVarU != null && ((i17 = qVarU.f347435i) == 33 || i17 == 36 || i17 == 44)) {
                    String strI0 = i8VarCh.I0();
                    ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                    String strP3 = com.tencent.mm.modelimage.c2.ya().p3(i8VarCh, strI0, true);
                    lx.b bVarCa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(strP3, qVarU.f347435i, null, null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsg", "fileCheckDup %s ret:%s hitCache:%s deleteResult:%s copyResult:%s replaceResult:%s", strP3, Integer.valueOf(bVarCa.f301238a), Boolean.valueOf(bVarCa.f301239b), Boolean.FALSE, Boolean.valueOf(bVarCa.f301240c), Long.valueOf(bVarCa.f301241d));
                }
                n8.e().g(new z3(x3Var.f178901h, x3Var.f178900g, false, gVar, new v3(this), x3Var.f178902i, null, x3Var.f178904n, x3Var.f178905o));
            }
        }
        if (str == null || !str.equals(x3Var.f178907q) || (webviewReportTmplTransferEvent = x3Var.f178909s) == null || webviewReportTmplTransferEvent.f52337g.f214441a == -1) {
            return 0;
        }
        webviewReportTmplTransferEvent.e();
        x3Var.f178909s = null;
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
