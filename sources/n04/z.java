package n04;

import com.tencent.mm.autogen.mmdata.rpt.SnsOnlineVideoReportStruct;
import com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f308058d;

    public z(a0 a0Var) {
        this.f308058d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask$rptVideoPause$1");
        SnsMethodCalculate.markStartTimeMs("access$getReporter$p", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        a0 a0Var = this.f308058d;
        c74.c cVar = a0Var.f307980d;
        SnsMethodCalculate.markEndTimeMs("access$getReporter$p", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        long j16 = cVar.f20235l;
        if (j16 <= 0) {
            j16 = 0;
        }
        com.tencent.mm.plugin.sight.base.b bVarC = null;
        if (j16 == 0) {
            m2.j("MicroMsg.SnsVideoDownloadTask", "no download not need to report", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask$rptVideoPause$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$getReporter$p", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("access$getReporter$p", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        c74.b bVarA = a0Var.f307980d.a();
        SnsMethodCalculate.markStartTimeMs("access$getProvider$p", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        SnsMethodCalculate.markEndTimeMs("access$getProvider$p", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask");
        OnlineVideoViewHelper.VideoRptStruct videoRptStructA = a0Var.f307981e.a();
        SnsOnlineVideoReportStruct snsOnlineVideoReportStruct = new SnsOnlineVideoReportStruct();
        snsOnlineVideoReportStruct.f57742n = w4.d(a3.f181960a);
        snsOnlineVideoReportStruct.f57728g = 0L;
        snsOnlineVideoReportStruct.K = 0L;
        snsOnlineVideoReportStruct.f57726f = w6.l(videoRptStructA.f156824f);
        snsOnlineVideoReportStruct.N = snsOnlineVideoReportStruct.b("SnsPublishid", videoRptStructA.f156822d, true);
        snsOnlineVideoReportStruct.f57722d = snsOnlineVideoReportStruct.b("SnsVideoUrl", videoRptStructA.f156823e, true);
        snsOnlineVideoReportStruct.f57732i = bVarA.f20213a;
        long j17 = bVarA.f20214b;
        if (j17 < 0) {
            j17 = 0;
        }
        snsOnlineVideoReportStruct.f57734j = j17;
        snsOnlineVideoReportStruct.f57736k = bVarA.f20215c;
        snsOnlineVideoReportStruct.f57738l = bVarA.f20216d;
        long j18 = bVarA.f20217e;
        snsOnlineVideoReportStruct.f57740m = j18 >= 0 ? j18 : 0L;
        snsOnlineVideoReportStruct.I = bVarA.f20218f;
        snsOnlineVideoReportStruct.f57718J = bVarA.f20219g;
        snsOnlineVideoReportStruct.V = videoRptStructA.f156821c;
        snsOnlineVideoReportStruct.W = snsOnlineVideoReportStruct.b("AutoPlaySessionID", videoRptStructA.f156820b, true);
        snsOnlineVideoReportStruct.X = (int) videoRptStructA.f156819a;
        snsOnlineVideoReportStruct.f57751r0 = snsOnlineVideoReportStruct.b("cdn_req_flag", videoRptStructA.f156825g, true);
        snsOnlineVideoReportStruct.f57753s0 = snsOnlineVideoReportStruct.b("cdn_resp_flag", videoRptStructA.f156826h, true);
        snsOnlineVideoReportStruct.f57755t0 = snsOnlineVideoReportStruct.b("switch_source_start_time", videoRptStructA.f156827i, true);
        snsOnlineVideoReportStruct.f57757u0 = snsOnlineVideoReportStruct.b("switch_source_end_time", videoRptStructA.f156828j, true);
        snsOnlineVideoReportStruct.f57759v0 = videoRptStructA.f156829k;
        snsOnlineVideoReportStruct.f57761w0 = snsOnlineVideoReportStruct.b("sns_video_multi_spec", videoRptStructA.f156830l, true);
        try {
            bVarC = com.tencent.mm.plugin.sight.base.e.c(a0Var.j(), true);
        } catch (Throwable unused) {
            m2.s("MicroMsg.SnsVideoDownloadTask", "Failed to getMediaInfo", null);
        }
        if (bVarC != null) {
            snsOnlineVideoReportStruct.f57723d0 = bVarC.f152632c;
            snsOnlineVideoReportStruct.f57725e0 = bVarC.f152633d;
            snsOnlineVideoReportStruct.f57727f0 = bVarC.f152634e;
            snsOnlineVideoReportStruct.f57729g0 = bVarA.f20220h;
            int i16 = bVarA.f20221i;
            int i17 = 0;
            boolean z16 = (i16 & 1) != 0;
            boolean z17 = (i16 & 2) != 0;
            snsOnlineVideoReportStruct.f57731h0 = snsOnlineVideoReportStruct.f57738l;
            snsOnlineVideoReportStruct.f57733i0 = snsOnlineVideoReportStruct.f57740m;
            if (z16 && z17) {
                i17 = 3;
            } else if (z16) {
                i17 = 1;
            } else if (z17) {
                i17 = 2;
            }
            snsOnlineVideoReportStruct.f57735j0 = i17;
            int i18 = bVarC.f152630a;
            if (i18 != 0) {
                snsOnlineVideoReportStruct.f57737k0 = bVarA.f20223k ? 10000L : Math.min(10000L, (bVarA.f20222j * 10000) / i18);
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(bVarC.f152632c);
            sb6.append('x');
            sb6.append(bVarC.f152633d);
            snsOnlineVideoReportStruct.f57743n0 = snsOnlineVideoReportStruct.b("widthxheight", sb6.toString(), true);
        }
        snsOnlineVideoReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsVideoDownloadTask$rptVideoPause$1");
    }
}
