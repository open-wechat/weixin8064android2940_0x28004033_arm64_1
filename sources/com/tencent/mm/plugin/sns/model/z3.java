package com.tencent.mm.plugin.sns.model;

import android.os.SystemClock;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import wq4.e74;
import wq4.t84;

/* loaded from: classes4.dex */
public class z3 {

    /* renamed from: a */
    public final String f155047a;

    /* renamed from: b */
    public final String f155048b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.sns.storage.g2 f155049c;

    /* renamed from: d */
    public final int f155050d;

    /* renamed from: e */
    public final y3 f155051e;

    /* renamed from: f */
    public final String f155052f;

    /* renamed from: h */
    public String f155054h;

    /* renamed from: i */
    public t84 f155055i;

    /* renamed from: j */
    public int f155056j;

    /* renamed from: k */
    public final String f155057k;

    /* renamed from: g */
    public long f155053g = 0;

    /* renamed from: l */
    public final dm.j f155058l = new x3(this);

    public z3(String str, int i16, com.tencent.mm.plugin.sns.storage.g2 g2Var, String str2, String str3, y3 y3Var) throws NoSuchAlgorithmException {
        this.f155052f = "";
        this.f155054h = "";
        this.f155055i = new t84();
        System.currentTimeMillis();
        this.f155047a = str2;
        this.f155048b = str3;
        this.f155051e = y3Var;
        this.f155050d = i16;
        this.f155049c = g2Var;
        this.f155057k = str;
        try {
            t84 t84Var = (t84) new t84().parseFrom(g2Var.h());
            this.f155055i = t84Var;
            String str4 = t84Var.f410562p;
            this.f155052f = str4;
            this.f155054h = t84Var.f410569w;
            if (x8.K0(str4)) {
                String strG = rj.k.g(("" + SystemClock.elapsedRealtime()).getBytes());
                this.f155052f = strG;
                t84 t84Var2 = this.f155055i;
                t84Var2.f410562p = strG;
                try {
                    g2Var.m(t84Var2.toByteArray());
                    l4.mc().X3(g2Var.c(), g2Var);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightCdnUpload", e16, "", new Object[0]);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "sightupload %d videopath %s sightFileSize %d md5 %s", Integer.valueOf(i16), str2, Integer.valueOf((int) com.tencent.mm.vfs.w6.l(str2)), this.f155054h);
            com.tencent.mm.plugin.sns.statistics.o0.c(this.f155050d);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCdnUpload", "parseFrom MediaUploadInfo error in NetSceneSnsUpload", null);
        }
    }

    public static void a(z3 z3Var) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        String str = z3Var.f155047a;
        com.tencent.mm.plugin.sns.storage.g2 g2Var = z3Var.f155049c;
        SnsMethodCalculate.markStartTimeMs("updateMd5Info", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        try {
            z3Var.f155055i = (t84) new t84().parseFrom(g2Var.h());
            String strQ = com.tencent.mm.vfs.w6.q(str);
            z3Var.f155054h = strQ;
            t84 t84Var = z3Var.f155055i;
            t84Var.f410569w = strQ;
            g2Var.m(t84Var.toByteArray());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "new md5 is %s %s", str, z3Var.f155054h);
            l4.mc().X3(g2Var.c(), g2Var);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCdnUpload", "parseFrom MediaUploadInfo error in updateMd5Info %s", e16.getMessage());
        }
        SnsMethodCalculate.markEndTimeMs("updateMd5Info", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.storage.g2 b(z3 z3Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        com.tencent.mm.plugin.sns.storage.g2 g2Var = z3Var.f155049c;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        return g2Var;
    }

    public static /* synthetic */ String c(z3 z3Var) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        z3Var.getClass();
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        return null;
    }

    public static /* synthetic */ int d(z3 z3Var) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        int i16 = z3Var.f155050d;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        return i16;
    }

    public static /* synthetic */ y3 e(z3 z3Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        y3 y3Var = z3Var.f155051e;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        return y3Var;
    }

    public final boolean f(e74 e74Var, String str) {
        SnsMethodCalculate.markStartTimeMs("doupload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        if (this.f155053g == 0) {
            boolean z16 = x8.f182599a;
            this.f155053g = System.currentTimeMillis();
        }
        String str2 = this.f155052f;
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SightCdnUpload", "cdntra genClientId failed not use cdn", null);
            SnsMethodCalculate.markEndTimeMs("doupload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            return false;
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_NetSceneSnsUpload_2";
        lVar.f214949f = this.f155058l;
        lVar.field_mediaId = str2;
        String str3 = this.f155047a;
        lVar.field_fullpath = str3;
        String str4 = this.f155048b;
        lVar.field_thumbpath = str4;
        if (com.tencent.mm.plugin.sns.storage.h2.p3(str4)) {
            lVar.f214955n = CdnLogic.kMediaTypeWxamThumb;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "upload sight with wxam thumb, %s", str4);
        }
        lVar.field_fileType = 20202;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = true;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 102;
        lVar.field_bzScene = 1;
        if (fz3.d.f234378a.q(false)) {
            lVar.field_largesvideo = 0;
        } else if (!x8.K0(str)) {
            lVar.field_largesvideo = com.tencent.mm.sdk.platformtools.r4.M("OpenSdkVideoTime").n(str, 10);
        } else if (e74Var.f398000p) {
            lVar.field_largesvideo = mu0.r.Ka().fa(mu0.r.Ka().cb());
        } else {
            lVar.field_largesvideo = mu0.r.Ka().fa(e74Var.f397992e ? mu0.r.Ka().Ta() : mu0.r.Ka().Ra());
        }
        if (com.tencent.mm.pluginsdk.model.q3.c(str3)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(106L, 31L, 1L, false);
        }
        String strQ = com.tencent.mm.vfs.w6.q(str3);
        if (!x8.K0(this.f155054h) && !this.f155054h.equals(strQ)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "isNotSafeSightVideo old srcmd5 %s newmd5 %s ", this.f155054h, strQ);
            h(-2);
            ((d8) this.f155051e).a(false, this);
            SnsMethodCalculate.markEndTimeMs("doupload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            return false;
        }
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar)) {
            this.f155056j = (e74Var == null || !e74Var.f397992e) ? 5 : 4;
            SnsMethodCalculate.markEndTimeMs("doupload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCdnUpload", "cdntra addSendTask failed. clientid:%s", str2);
        SnsMethodCalculate.markEndTimeMs("doupload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        return false;
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "snsupload sight by cdn error!", null);
        com.tencent.mm.plugin.sns.storage.h2 h2VarMc = l4.mc();
        int i16 = this.f155050d;
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = h2VarMc.J1(i16);
        g2VarJ1.j(0);
        try {
            t84 t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
            t84Var.f410562p = "";
            e74 e74Var = t84Var.B;
            if (e74Var != null) {
                e74Var.f397993f = 0;
            }
            g2VarJ1.m(t84Var.toByteArray());
            l4.mc().X3(i16, g2VarJ1);
            l4.Hb().C(i16);
            SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCdnUpload", "parseFrom MediaUploadInfo error in NetSceneSnsUpload", null);
            SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        }
    }

    public final void h(int i16) {
        SnsMethodCalculate.markStartTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "snsupload sight by cdn error!", null);
        com.tencent.mm.plugin.sns.storage.h2 h2VarMc = l4.mc();
        int i17 = this.f155050d;
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = h2VarMc.J1(i17);
        try {
            t84 t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
            t84Var.f410560n = 1;
            t84Var.f410565s = i16;
            e74 e74Var = this.f155055i.B;
            if (e74Var != null) {
                e74Var.f397993f = 0;
            }
            g2VarJ1.m(t84Var.toByteArray());
        } catch (Exception unused) {
        }
        l4.Hb().C(i17);
        l4.mc().X3(i17, g2VarJ1);
        SnsMethodCalculate.markEndTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
    }
}
