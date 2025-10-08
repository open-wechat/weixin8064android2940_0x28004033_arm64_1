package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.events.SnsSightUploadProgressEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import dl.uw;
import java.io.ByteArrayOutputStream;
import wq4.j84;
import wq4.t84;

/* loaded from: classes4.dex */
public class x3 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f155006d;

    public x3(z3 z3Var) {
        this.f155006d = z3Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        SnsMethodCalculate.markStartTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
        SnsMethodCalculate.markEndTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
        z3 z3Var = this.f155006d;
        if (i16 == -21005) {
            z3.c(z3Var);
            com.tencent.mm.plugin.sns.statistics.o0.a(z3.d(z3Var), 3, -1);
            ((d8) z3.e(z3Var)).a(true, z3Var);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
            return 0;
        }
        if (fVar != null) {
            SnsSightUploadProgressEvent snsSightUploadProgressEvent = new SnsSightUploadProgressEvent();
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            String str2 = z3Var.f155057k;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            uw uwVar = snsSightUploadProgressEvent.f52180g;
            uwVar.f214299a = str2;
            uwVar.f214300b = (int) ((fVar.field_finishedLength * 100) / fVar.field_toltalLength);
            snsSightUploadProgressEvent.e();
        }
        t84 t84Var = null;
        if (gVar == null || gVar.field_retCode != 0) {
            if (gVar != null && gVar.field_retCode != 0) {
                z3.c(z3Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", null, Integer.valueOf(i16), fVar, gVar);
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
                z3Var.h(0);
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
                com.tencent.mm.plugin.sns.statistics.o0.a(z3.d(z3Var), 3, -1);
                ((d8) z3.e(z3Var)).a(false, z3Var);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
                return 0;
            }
            if (i16 == 0) {
                z3.c(z3Var);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
                return 0;
            }
            z3.c(z3Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", null, Integer.valueOf(i16), fVar, gVar);
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            z3Var.h(0);
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            com.tencent.mm.plugin.sns.statistics.o0.a(z3.d(z3Var), 3, -1);
            ((d8) z3.e(z3Var)).a(false, z3Var);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
            return 0;
        }
        z3.c(z3Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", null, Integer.valueOf(i16), fVar, gVar);
        String str3 = gVar.field_fileUrl;
        String str4 = gVar.field_thumbUrl;
        z3.c(z3Var);
        SnsMethodCalculate.markStartTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        com.tencent.mm.plugin.sns.storage.h2 h2VarMc = l4.mc();
        int i17 = z3Var.f155050d;
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = h2VarMc.J1(i17);
        g2VarJ1.k("upload_null");
        try {
            t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
        } catch (Exception unused) {
        }
        if (t84Var == null) {
            t84Var = new t84();
        }
        j84 j84Var = new j84();
        j84Var.f402166e = 1;
        j84Var.f402165d = str3;
        t84Var.f410556g = j84Var;
        t84Var.f410560n = 0;
        String strFa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).fa(z3Var.f155047a);
        t84Var.A = strFa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "onPostScene videoMd5 %s", strFa);
        if (!x8.K0(str4)) {
            j84 j84Var2 = new j84();
            j84Var2.f402166e = 1;
            j84Var2.f402165d = str4;
            t84Var.f410558i.add(j84Var2);
        }
        try {
            g2VarJ1.m(t84Var.toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightCdnUpload", e16, "", new Object[0]);
        }
        g2VarJ1.n();
        l4.mc().X3(i17, g2VarJ1);
        l4.Hb().C(i17);
        if (l4.Vc() != null) {
            l4.Vc().d();
        }
        SnsMethodCalculate.markEndTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        aw0.g2 g2VarAa = aw0.g2.aa();
        int iD = z3.d(z3Var);
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        int i18 = z3Var.f155056j;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        g2VarAa.da(iD, gVar, i18);
        com.tencent.mm.plugin.sns.statistics.o0.a(z3.d(z3Var), 0, 0);
        ((d8) z3.e(z3Var)).a(true, z3Var);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
        SnsMethodCalculate.markEndTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.SightCdnUpload$4");
        return null;
    }
}
