package com.tencent.mm.plugin.sns.model;

import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import wq4.q84;

/* loaded from: classes4.dex */
public class l7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f154676d;

    public l7(n7 n7Var) {
        this.f154676d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$8");
        aw0.t2 t2Var = null;
        if (n7.c(this.f154676d).isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "download queue is null, do nothing", null);
            n7.d(this.f154676d);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$8");
            return;
        }
        i8 i8Var = (i8) n7.c(this.f154676d).poll();
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoService", "try start download video task is null. queue size %d", Integer.valueOf(n7.c(this.f154676d).size()));
            n7.d(this.f154676d);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$8");
            return;
        }
        boolean z16 = this.f154676d.f154758a != null && i8Var.f154543b.equals(this.f154676d.f154758a.f154543b);
        n7 n7Var = this.f154676d;
        n7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pausePreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        synchronized (n7Var.f154762e) {
            try {
                Iterator it = n7Var.f154762e.iterator();
                while (it.hasNext()) {
                    aw0.t0 t0Var = (aw0.t0) it.next();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_PAUSE pause preload sns:[%s]", t0Var.f9941d);
                    t0Var.e();
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("pausePreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("pausePreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        ((y00.v0) bv4.n0.c(y00.v0.class)).getClass();
        n7 n7Var2 = this.f154676d;
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        n7Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        String strI = d7.i(i8Var.f154547f, i8Var.f154545d);
        if (x8.K0(strI)) {
            boolean zV = com.tencent.mm.vfs.w6.v(d7.n(i8Var.f154545d.f408099d));
            String strP = d7.p(i8Var.f154545d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "downloadVideo snsLocalId:%s media id:%s file:%s", i8Var.f154547f, i8Var.f154545d.f408099d, strP);
            String str2 = i8Var.f154547f;
            q84 q84Var = i8Var.f154545d;
            aw0.t2 t2VarH = d7.h(str2, q84Var.f408099d, q84Var.U, q84Var.Y);
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_video_db_error_repair, true);
            if (t2VarH == null || !zNa || TextUtils.isEmpty(t2VarH.O) || t2VarH.O.equals(i8Var.f154545d.f408099d)) {
                t2Var = t2VarH;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsVideoService", "NOTICE2 bad media id,delete video info. current:%s db:%s", t2VarH.O, i8Var.f154545d.f408099d);
                aw0.b3.d(t2VarH.d());
            }
            if (t2Var == null) {
                aw0.b3.d(d7.g(i8Var.f154547f, i8Var.f154545d));
                String str3 = i8Var.f154547f;
                q84 q84Var2 = i8Var.f154545d;
                d7.v(str3, q84Var2.f408099d, i8Var.f154548g, q84Var2, strP);
            } else {
                d7.y(t2Var, i8Var.f154545d.f408099d, i8Var.f154548g);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "prepare stream download sns video %s mkDir %b", strP, Boolean.valueOf(zV));
            String str4 = i8Var.f154545d.f408099d;
            com.tencent.mm.storage.w6 w6VarC = com.tencent.mm.storage.w6.c();
            w6VarC.f183871b = i8Var.f154546e;
            SnsMethodCalculate.markStartTimeMs("setSight", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            SnsMethodCalculate.markEndTimeMs("setSight", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            String str5 = i8Var.f154545d.f408102g;
            SnsMethodCalculate.markStartTimeMs("setUrl", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            SnsMethodCalculate.markEndTimeMs("setUrl", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            SnsMethodCalculate.markStartTimeMs("setThumb", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            SnsMethodCalculate.markEndTimeMs("setThumb", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            aw0.g2.aa();
            hu0.w2 w2VarGa = aw0.m2.ga();
            String strG = d7.g(i8Var.f154547f, i8Var.f154545d);
            int i16 = i8Var.f154544c;
            q84 q84Var3 = i8Var.f154545d;
            str = "access$1300";
            boolean z17 = z16;
            dm.n nVarI = w2VarGa.i(w6VarC, str5, strP, strG, i16, q84Var3.N, q84Var3.f408099d, q84Var3.D, q84Var3.E, q84Var3.U, q84Var3);
            if (nVarI == null) {
                SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            } else {
                String str6 = i8Var.f154542a;
                nVarI.f214981z1 = str6;
                nVarI.A1 = str6;
                try {
                    SnsInfo snsInfoJ1 = l4.ic().J1(pw3.l0.j(i8Var.f154547f, i8Var.f154545d.f408099d + "_"));
                    if (snsInfoJ1 == null || !snsInfoJ1.isAd()) {
                        nVarI.field_fileType = 20202;
                    } else {
                        nVarI.field_fileType = CdnLogic.kMediaTypeAdVideo;
                    }
                    SnsObject snsObjectF = s5.f(snsInfoJ1);
                    nVarI.H1 = pw3.x0.t0(snsObjectF.Id);
                    nVarI.M1 = snsObjectF.PreDownloadInfo.f397786d;
                } catch (Exception unused) {
                }
                q84 q84Var4 = i8Var.f154545d;
                nVarI.S1 = q84Var4.f408099d;
                nVarI.f214964s = n7.r(q84Var4);
                q84 q84Var5 = i8Var.f154545d;
                nVarI.O1 = q84Var5.U;
                nVarI.P = n7.q(q84Var5);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "download video flag:%s", nVarI.O1);
                n7Var2.f154758a = i8Var;
                n7Var2.f154758a.f154543b = nVarI.field_mediaId;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "start stream download sns video cdnMediaId %s delay %b", n7Var2.f154758a.f154543b, Boolean.valueOf(z17));
                aw0.m2.ga().d(nVarI, z17);
                SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            }
        } else {
            String str7 = i8Var.f154547f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "this sns:[%s] video[%s] already download finish, do nothing. [%s, %s]", str7, i8Var.f154543b, str7, strI);
            SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            str = "access$1300";
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.model.SnsVideoService");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$8");
    }
}
