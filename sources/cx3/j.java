package cx3;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.o0;
import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.q3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rg0.j1;
import vj.u7;
import wq4.t84;
import xv.z;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f206722d;

    public j(l lVar) {
        this.f206722d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String str;
        String str2;
        String str3;
        String str4;
        Object[] objArr;
        String str5 = "run";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$uploadLivePhoto$1");
        StringBuilder sb6 = new StringBuilder("uploadLivePhoto >> localId: ");
        l lVar = this.f206722d;
        sb6.append(l.b(lVar));
        sb6.append(" thread: ");
        sb6.append(Thread.currentThread().getName());
        sb6.append(" isMulti: ");
        SnsMethodCalculate.markStartTimeMs("access$isMulti$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        SnsMethodCalculate.markEndTimeMs("access$isMulti$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        sb6.append(lVar.f206726c);
        sb6.append(" objType: ");
        SnsMethodCalculate.markStartTimeMs("access$getObjType$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        SnsMethodCalculate.markEndTimeMs("access$getObjType$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        sb6.append(lVar.f206727d);
        sb6.append(" time: ");
        sb6.append(System.currentTimeMillis());
        m2.j("MicroMsg.LivePhotoUpload", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$checkUploadState", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        SnsMethodCalculate.markStartTimeMs("checkUploadState", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        int i16 = lVar.d().f410560n;
        SnsMethodCalculate.markStartTimeMs("getLivePhotoMediaInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        t84 t84Var = (t84) ((oh5.n) lVar.f206732i).getValue();
        SnsMethodCalculate.markEndTimeMs("getLivePhotoMediaInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        int i17 = t84Var.f410560n;
        m2.j("MicroMsg.LivePhotoUpload", "checkUploadState >> img: " + i16 + " video: " + i17, null);
        if (i16 == 1 || i17 == 1) {
            SnsMethodCalculate.markEndTimeMs("checkUploadState", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
            lVar = null;
        } else {
            SnsMethodCalculate.markEndTimeMs("checkUploadState", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        }
        SnsMethodCalculate.markEndTimeMs("access$checkUploadState", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        if (lVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$doUpload", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
            SnsMethodCalculate.markStartTimeMs("doUpload", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
            int i18 = lVar.d().f410560n;
            SnsMethodCalculate.markStartTimeMs("getLivePhotoMediaInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
            t84 t84Var2 = (t84) ((oh5.n) lVar.f206732i).getValue();
            SnsMethodCalculate.markEndTimeMs("getLivePhotoMediaInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
            int i19 = t84Var2.f410560n;
            if (i18 != 0) {
                m2.j("MicroMsg.LivePhotoUpload", "doUpload img thread: " + Thread.currentThread() + " time: " + System.currentTimeMillis(), null);
                s1 s1Var = j1.n().f345592b;
                SnsMethodCalculate.markStartTimeMs("getImgUploader", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
                e eVar = (e) ((oh5.n) lVar.f206734k).getValue();
                SnsMethodCalculate.markEndTimeMs("getImgUploader", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
                s1Var.g(eVar);
            }
            if (i19 != 0) {
                m2.j("MicroMsg.LivePhotoUpload", "doUpload video thread: " + Thread.currentThread() + " time: " + System.currentTimeMillis(), null);
                SnsMethodCalculate.markStartTimeMs("getVideoUploader", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
                s sVar = (s) ((oh5.n) lVar.f206733j).getValue();
                SnsMethodCalculate.markEndTimeMs("getVideoUploader", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
                sVar.getClass();
                SnsMethodCalculate.markStartTimeMs("uploadVideo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                String str6 = sVar.f206754i;
                m2.j("MicroMsg.SnsLivePhotoVideoUpload", "uploadVideo >> videoPath: " + str6 + ", thumbPath: " + sVar.f206755j + ", clientId: " + sVar.f206756k + ", md5: " + sVar.f206757l + ", fileLen: " + w6.l(str6) + ", thread: " + Thread.currentThread().getName() + '\uff0c', null);
                g2 g2Var = sVar.f206749d;
                SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                sVar.f206757l = w6.q(str6);
                StringBuilder sb7 = new StringBuilder("initData >> md5: ");
                sb7.append(sVar.f206757l);
                m2.j("MicroMsg.SnsLivePhotoVideoUpload", sb7.toString(), null);
                String str7 = sVar.f206757l;
                t84 t84Var3 = sVar.f206748c;
                t84Var3.f410569w = str7;
                StringBuilder sb8 = new StringBuilder("init clientId: ");
                sb8.append(t84Var3.f410562p);
                sb8.append(" livePhotoUUId: ");
                str = "run";
                sb8.append(t84Var3.E);
                m2.j("MicroMsg.SnsLivePhotoVideoUpload", sb8.toString(), null);
                String str8 = sVar.f206756k;
                if (str8 == null || str8.length() == 0) {
                    StringBuilder sb9 = new StringBuilder("");
                    boolean z16 = x8.f182599a;
                    str3 = "uploadVideo";
                    str4 = "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager";
                    sb9.append(SystemClock.elapsedRealtime());
                    byte[] bytes = sb9.toString().getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    String strG = rj.k.g(bytes);
                    sVar.f206756k = strG;
                    t84Var3.f410562p = strG;
                } else {
                    str3 = "uploadVideo";
                    str4 = "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager";
                }
                String str9 = t84Var3.E;
                if (str9 == null || str9.length() == 0) {
                    t84Var3.E = sVar.f206751f;
                }
                m2.j("MicroMsg.SnsLivePhotoVideoUpload", "init clientId: " + t84Var3.f410562p + " livePhotoUUId: " + t84Var3.E, null);
                try {
                    t84 t84Var4 = sVar.f206747b;
                    t84Var4.D = t84Var3;
                    g2Var.m(t84Var4.toByteArray());
                    l4.mc().X3(g2Var.c(), g2Var);
                } catch (Exception e16) {
                    m2.n("MicroMsg.SnsLivePhotoVideoUpload", e16, "", new Object[0]);
                }
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                o0.c(sVar.f206746a);
                SnsMethodCalculate.markStartTimeMs("checkVideoInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str6, true);
                m2.j("MicroMsg.SnsLivePhotoVideoUpload", "checkVideoInfo >> mediaInfo: " + bVarC, null);
                ((br.q) ((u7) n0.c(u7.class))).getClass();
                long jC = oo.b.f321161a.c();
                int i26 = bVarC.f152630a;
                if (i26 <= 0 || i26 > jC) {
                    objArr = null;
                    m2.e("MicroMsg.SnsLivePhotoVideoUpload", "checkVideoInfo >> duration: " + bVarC.f152630a, null);
                    SnsMethodCalculate.markEndTimeMs("checkVideoInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                    sVar = null;
                } else {
                    SnsMethodCalculate.markEndTimeMs("checkVideoInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                    objArr = null;
                }
                if (sVar != null) {
                    SnsMethodCalculate.markStartTimeMs("doUpload", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                    m2.j("MicroMsg.SnsLivePhotoVideoUpload", "doUpload >> clientId: " + sVar.f206756k, objArr);
                    dm.l lVar2 = new dm.l();
                    lVar2.f214947d = "task_NetSceneSnsUpload_2";
                    lVar2.f214949f = sVar.f206759n;
                    lVar2.field_mediaId = sVar.f206756k;
                    String str10 = sVar.f206754i;
                    lVar2.field_fullpath = str10;
                    String str11 = sVar.f206755j;
                    lVar2.field_thumbpath = str11;
                    if (h2.p3(str11)) {
                        lVar2.f214955n = CdnLogic.kMediaTypeWxamThumb;
                        m2.j("MicroMsg.SnsLivePhotoVideoUpload", "upload sight with wxam thumb, %s", str11);
                    }
                    lVar2.field_fileType = 20202;
                    lVar2.field_talker = "";
                    lVar2.field_priority = 2;
                    lVar2.field_needStorage = true;
                    lVar2.field_isStreamMedia = false;
                    lVar2.field_appType = 102;
                    lVar2.field_bzScene = 1;
                    lVar2.field_largesvideo = 0;
                    lVar2.N = "live_photo_uuid:" + sVar.f206748c.E + "\r\nis_single_media:" + (sVar.f206752g ? "0" : "1");
                    StringBuilder sb10 = new StringBuilder("customHeader: ");
                    sb10.append(lVar2.N);
                    m2.j("MicroMsg.SnsLivePhotoVideoUpload", sb10.toString(), null);
                    if (q3.c(str10)) {
                        g0.INSTANCE.idkeyStat(106L, 31L, 1L, false);
                    }
                    String strQ = w6.q(str10);
                    if (!x8.K0(sVar.f206757l) && !kotlin.jvm.internal.o.b(sVar.f206757l, strQ)) {
                        m2.j("MicroMsg.SnsLivePhotoVideoUpload", "isNotSafeSightVideo old srcmd5 %s newmd5 %s ", sVar.f206757l, strQ);
                        SnsMethodCalculate.markStartTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                        sVar.f206753h.a("VideoOnErrorServer", new q(-2, sVar));
                        SnsMethodCalculate.markEndTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                        SnsMethodCalculate.markEndTimeMs("doUpload", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                    } else if (((wv.l) ((z) n0.c(z.class))).fa(lVar2)) {
                        sVar.f206758m = 5;
                        SnsMethodCalculate.markEndTimeMs("doUpload", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                    } else {
                        m2.e("MicroMsg.SnsLivePhotoVideoUpload", "cdntra addSendTask failed. clientid:%s", sVar.f206756k);
                        SnsMethodCalculate.markEndTimeMs("doUpload", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                    }
                }
                SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
                str2 = str4;
            } else {
                str = "run";
                str2 = "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager";
            }
            SnsMethodCalculate.markEndTimeMs("doUpload", str2);
            SnsMethodCalculate.markEndTimeMs("access$doUpload", str2);
            str5 = str;
        }
        SnsMethodCalculate.markEndTimeMs(str5, "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$uploadLivePhoto$1");
    }
}
