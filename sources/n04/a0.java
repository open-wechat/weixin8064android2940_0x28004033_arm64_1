package n04;

import android.text.TextUtils;
import aw0.b3;
import aw0.t2;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.i8;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.n7;
import com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rg0.j1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class a0 implements t64.p {

    /* renamed from: a, reason: collision with root package name */
    public final q84 f307977a;

    /* renamed from: b, reason: collision with root package name */
    public final int f307978b;

    /* renamed from: c, reason: collision with root package name */
    public final String f307979c;

    /* renamed from: d, reason: collision with root package name */
    public final c74.c f307980d;

    /* renamed from: e, reason: collision with root package name */
    public final y f307981e;

    /* renamed from: f, reason: collision with root package name */
    public int f307982f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f307983g;

    /* renamed from: h, reason: collision with root package name */
    public final String f307984h;

    /* renamed from: i, reason: collision with root package name */
    public final String f307985i;

    /* renamed from: j, reason: collision with root package name */
    public final String f307986j;

    /* renamed from: k, reason: collision with root package name */
    public final int f307987k;

    public a0(q84 media, int i16, String localId, c74.c reporter, y provider) {
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(localId, "localId");
        kotlin.jvm.internal.o.g(reporter, "reporter");
        kotlin.jvm.internal.o.g(provider, "provider");
        this.f307977a = media;
        this.f307978b = i16;
        this.f307979c = localId;
        this.f307980d = reporter;
        this.f307981e = provider;
        this.f307984h = media.F;
        this.f307985i = d7.c(i16, media);
        this.f307986j = media.U;
        this.f307987k = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsVideoFullDownloadPercent", 101);
        m2.j("MicroMsg.SnsVideoDownloadTask", "createTime=" + i16 + ", localId=" + localId + ", createTime=" + i16 + ", preloadSec=" + ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsVideoPreloadSec", 5) + " downloadSec=" + ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsVideoDownloadSec", 1) + "], needFinish=" + d() + ',', null);
    }

    @Override // t64.p
    public void a() {
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
    }

    @Override // t64.p
    public t64.o b() {
        SnsMethodCalculate.markStartTimeMs("stat", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        n7 n7VarDd = l4.dd();
        String str = this.f307979c;
        String strI = i();
        n7VarDd.getClass();
        SnsMethodCalculate.markStartTimeMs("getVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        i8 i8Var = n7VarDd.f154758a;
        if (i8Var == null || TextUtils.isEmpty(i8Var.f154543b) || TextUtils.isEmpty(i8Var.f154547f) || !i8Var.f154543b.equals(strI) || !i8Var.f154547f.equals(str)) {
            SnsMethodCalculate.markEndTimeMs("getVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            i8Var = null;
        } else {
            SnsMethodCalculate.markEndTimeMs("getVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        }
        if (i8Var == null) {
            SnsMethodCalculate.markEndTimeMs("stat", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
            return null;
        }
        t64.o oVar = new t64.o(i8Var.f154549h, i8Var.f154550i, i8Var.f154551j, i8Var.f154552k);
        SnsMethodCalculate.markEndTimeMs("stat", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return oVar;
    }

    @Override // t64.p
    public Long c() {
        SnsMethodCalculate.markStartTimeMs("getLocalMsgId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getLocalMsgId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return null;
    }

    @Override // t64.p
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getMinRemainPercent", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getMinRemainPercent", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return this.f307987k;
    }

    @Override // t64.p
    public String e() {
        SnsMethodCalculate.markStartTimeMs("getFilename", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getFilename", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return this.f307984h;
    }

    @Override // t64.p
    public void f(int i16) {
        SnsMethodCalculate.markStartTimeMs("changeCdnTaskMode", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("changeCdnTaskMode", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
    }

    @Override // t64.p
    public boolean g() {
        SnsMethodCalculate.markStartTimeMs("isOriginVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("isOriginVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return false;
    }

    @Override // t64.p
    public long getLength() {
        SnsMethodCalculate.markStartTimeMs("getLength", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        q84 q84Var = this.f307977a;
        String str = q84Var.f408099d;
        String str2 = q84Var.U;
        String str3 = this.f307979c;
        t2 t2VarH = b3.h(str3, str, str2);
        if (t2VarH != null) {
            long j16 = t2VarH.f9976m;
            SnsMethodCalculate.markEndTimeMs("getLength", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
            return j16;
        }
        m2.s("MicroMsg.SnsVideoDownloadTask", "Couldn't find video info for " + str3, null);
        SnsMethodCalculate.markEndTimeMs("getLength", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return 0L;
    }

    @Override // t64.p
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("isDownloading", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        boolean zS = l4.dd().s(this.f307977a, this.f307978b, this.f307979c);
        SnsMethodCalculate.markEndTimeMs("isDownloading", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return zS;
    }

    @Override // t64.p
    public String i() {
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return this.f307985i;
    }

    @Override // t64.p
    public boolean isFinished() {
        SnsMethodCalculate.markStartTimeMs("isFinished", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        String strI = d7.i(this.f307979c, this.f307977a);
        boolean z16 = !(strI == null || strI.length() == 0);
        SnsMethodCalculate.markEndTimeMs("isFinished", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return z16;
    }

    @Override // t64.p
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getSavedPath", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        String strP = d7.p(this.f307977a);
        SnsMethodCalculate.markEndTimeMs("getSavedPath", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return strP;
    }

    @Override // t64.p
    public String k() {
        SnsMethodCalculate.markStartTimeMs("getDownloadFlag", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("getDownloadFlag", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return this.f307986j;
    }

    @Override // t64.p
    public void l() {
        SnsMethodCalculate.markStartTimeMs("finishRemaining", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        m2.s("MicroMsg.SnsVideoDownloadTask", "finishRemaining: savedPath=" + j() + ", mediaId=" + i(), null);
        l4.dd().m(this.f307977a, this.f307978b, this.f307979c, false, false, 36, i());
        SnsMethodCalculate.markEndTimeMs("finishRemaining", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
    }

    public final void m() {
        SnsMethodCalculate.markStartTimeMs("rptVideoPause", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        ((t0) t0.f344539d).h(new z(this), "rptVideoPause");
        SnsMethodCalculate.markEndTimeMs("rptVideoPause", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
    }

    public final void n(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        this.f307982f = i16;
        SnsMethodCalculate.markEndTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
    }

    public final void o(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPlayMode", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        this.f307983g = z16;
        SnsMethodCalculate.markEndTimeMs("setPlayMode", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
    }

    @Override // t64.p
    public boolean start() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        m2.j("MicroMsg.SnsVideoDownloadTask", "start: savedPath=" + j() + ", mediaId=" + i(), null);
        String strJ = j();
        if (!(strJ == null || strJ.length() == 0)) {
            String strI = i();
            if (!(strI == null || strI.length() == 0)) {
                l4.dd().m(this.f307977a, this.f307978b, this.f307979c, this.f307983g, true, this.f307982f, i());
                SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        return false;
    }

    @Override // t64.p
    public void stop() {
        String str;
        long jMin;
        int i16;
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        com.tencent.mm.plugin.sight.base.b bVarC = null;
        m2.s("MicroMsg.SnsVideoDownloadTask", "stop: savedPath=" + j() + ", mediaId=" + i(), null);
        String strI = i();
        if (strI == null || strI.length() == 0) {
            str = "stop";
            m();
        } else {
            n7 n7VarDd = l4.dd();
            String strI2 = i();
            SnsMethodCalculate.markStartTimeMs("buildReportData", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
            c74.b bVarA = this.f307980d.a();
            y yVar = this.f307981e;
            OnlineVideoViewHelper.VideoRptStruct videoRptStructA = yVar.a();
            try {
                bVarC = com.tencent.mm.plugin.sight.base.e.c(j(), true);
            } catch (Throwable unused) {
                m2.s("MicroMsg.SnsVideoDownloadTask", "Failed to getMediaInfo", null);
            }
            int i17 = bVarA.f20221i;
            boolean z16 = (i17 & 1) != 0;
            boolean z17 = (i17 & 2) != 0;
            if (bVarC == null || (i16 = bVarC.f152630a) == 0) {
                str = "stop";
                jMin = 0;
            } else if (bVarA.f20223k) {
                str = "stop";
                jMin = 10000;
            } else {
                str = "stop";
                jMin = Math.min(10000L, (bVarA.f20222j * 10000) / i16);
            }
            Object[] objArr = new Object[22];
            objArr[0] = Integer.valueOf(bVarA.f20213a);
            objArr[1] = Integer.valueOf(bVarA.f20214b);
            int i18 = 2;
            objArr[2] = Integer.valueOf(bVarA.f20215c);
            objArr[3] = Integer.valueOf(bVarA.f20216d);
            objArr[4] = Integer.valueOf(bVarA.f20217e);
            objArr[5] = Integer.valueOf(bVarA.f20218f);
            objArr[6] = Integer.valueOf(bVarA.f20219g);
            objArr[7] = Integer.valueOf(videoRptStructA.f156821c);
            String sessionId = videoRptStructA.f156820b;
            kotlin.jvm.internal.o.f(sessionId, "sessionId");
            objArr[8] = sessionId;
            objArr[9] = Long.valueOf(videoRptStructA.f156819a);
            String snsId = videoRptStructA.f156822d;
            kotlin.jvm.internal.o.f(snsId, "snsId");
            objArr[10] = snsId;
            String snsUrl = videoRptStructA.f156823e;
            kotlin.jvm.internal.o.f(snsUrl, "snsUrl");
            objArr[11] = snsUrl;
            String filePath = videoRptStructA.f156824f;
            kotlin.jvm.internal.o.f(filePath, "filePath");
            objArr[12] = filePath;
            objArr[13] = Long.valueOf(yVar.c());
            objArr[14] = Integer.valueOf(bVarC != null ? bVarC.f152632c : 0);
            objArr[15] = Integer.valueOf(bVarC != null ? bVarC.f152633d : 0);
            objArr[16] = Integer.valueOf(bVarC != null ? bVarC.f152634e : 0);
            objArr[17] = Long.valueOf(bVarA.f20220h);
            if (z16 && z17) {
                i18 = 3;
            } else if (z16) {
                i18 = 1;
            } else if (!z17) {
                i18 = 0;
            }
            objArr[18] = Integer.valueOf(i18);
            objArr[19] = Long.valueOf(jMin);
            objArr[20] = Integer.valueOf(videoRptStructA.f156829k);
            String sns_video_multi_spec = videoRptStructA.f156830l;
            kotlin.jvm.internal.o.f(sns_video_multi_spec, "sns_video_multi_spec");
            objArr[21] = sns_video_multi_spec;
            SnsMethodCalculate.markEndTimeMs("buildReportData", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
            n7VarDd.w(strI2, objArr);
            SnsMethodCalculate.markStartTimeMs("rptStopDownload", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 203L, 1L, false);
            SnsMethodCalculate.markEndTimeMs("rptStopDownload", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
    }
}
