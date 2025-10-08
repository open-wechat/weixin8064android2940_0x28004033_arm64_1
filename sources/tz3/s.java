package tz3;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.mmdata.rpt.TPVideoPlayReportStruct;
import com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import wq4.q84;

/* loaded from: classes4.dex */
public final class s implements n04.y, c74.d {

    /* renamed from: k */
    public static final r f368389k = new r(null);

    /* renamed from: l */
    public static final HashMap f368390l = new HashMap();

    /* renamed from: a */
    public final c74.w f368391a;

    /* renamed from: b */
    public final c74.c f368392b;

    /* renamed from: c */
    public int f368393c;

    /* renamed from: d */
    public String f368394d;

    /* renamed from: e */
    public long f368395e;

    /* renamed from: f */
    public String f368396f;

    /* renamed from: g */
    public String f368397g;

    /* renamed from: h */
    public CdnLogic.VideoInfo f368398h;

    /* renamed from: i */
    public int f368399i;

    /* renamed from: j */
    public String f368400j;

    public s(q84 q84Var, kotlin.jvm.internal.i iVar) {
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f368394d = "";
        this.f368395e = -1L;
        this.f368396f = "";
        this.f368397g = "";
        this.f368400j = "";
        TPVideoPlayReportStruct tPVideoPlayReportStruct = new TPVideoPlayReportStruct();
        tPVideoPlayReportStruct.P = 1L;
        c74.w wVar = new c74.w(tPVideoPlayReportStruct, jCurrentTimeMillis, 2);
        this.f368391a = wVar;
        this.f368392b = new c74.c(jCurrentTimeMillis);
        String str = q84Var.f408099d;
        m2.e("MicroMsg.TPPlayerReporter", "markMediaId media id:" + str, null);
        TPVideoPlayReportStruct tPVideoPlayReportStruct2 = wVar.f20291a;
        tPVideoPlayReportStruct2.f58130g = tPVideoPlayReportStruct2.b("MediaId", str, true);
    }

    public static final /* synthetic */ HashMap e() {
        SnsMethodCalculate.markStartTimeMs("access$getReporterMap$cp", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        HashMap map = f368390l;
        SnsMethodCalculate.markEndTimeMs("access$getReporterMap$cp", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        return map;
    }

    @Override // n04.y
    public OnlineVideoViewHelper.VideoRptStruct a() {
        SnsMethodCalculate.markStartTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        OnlineVideoViewHelper.VideoRptStruct videoRptStruct = new OnlineVideoViewHelper.VideoRptStruct();
        videoRptStruct.f156821c = this.f368393c;
        videoRptStruct.f156820b = this.f368394d;
        videoRptStruct.f156819a = this.f368395e;
        videoRptStruct.f156822d = this.f368396f;
        videoRptStruct.f156824f = this.f368397g;
        CdnLogic.VideoInfo videoInfo = this.f368398h;
        if (videoInfo != null) {
            videoRptStruct.f156825g = videoInfo != null ? videoInfo.requestFlag : null;
            videoRptStruct.f156826h = videoInfo != null ? videoInfo.svrFlag : null;
        }
        videoRptStruct.f156829k = this.f368399i;
        videoRptStruct.f156830l = this.f368400j;
        SnsMethodCalculate.markEndTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        return videoRptStruct;
    }

    @Override // c74.d
    public void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.b(i16);
        this.f368392b.b(i16);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // n04.y
    public long c() {
        SnsMethodCalculate.markStartTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        SnsMethodCalculate.markEndTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        return 0L;
    }

    @Override // c74.d
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.d();
        this.f368392b.d();
        SnsMethodCalculate.markEndTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void h() {
        SnsMethodCalculate.markStartTimeMs("onBufferingStarted", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.h();
        this.f368392b.h();
        SnsMethodCalculate.markEndTimeMs("onBufferingStarted", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void j(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSeek", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.j(i16, i17);
        this.f368392b.j(i16, i17);
        SnsMethodCalculate.markEndTimeMs("onSeek", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void k() {
        SnsMethodCalculate.markStartTimeMs("onBufferingStopped", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.k();
        this.f368392b.k();
        SnsMethodCalculate.markEndTimeMs("onBufferingStopped", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void o(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.onPause();
        this.f368392b.onPause();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.onStart();
        this.f368392b.onStart();
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.onStop();
        this.f368392b.onStop();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void t(int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.getClass();
        this.f368392b.t(i16);
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void u() {
        SnsMethodCalculate.markStartTimeMs("onSeekCompleted", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.u();
        this.f368392b.getClass();
        SnsMethodCalculate.markEndTimeMs("onSeekCompleted", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void w() {
        SnsMethodCalculate.markStartTimeMs("onFirstVideoFrame", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.w();
        this.f368392b.w();
        SnsMethodCalculate.markEndTimeMs("onFirstVideoFrame", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }

    @Override // c74.d
    public void x(int i16, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
        this.f368391a.x(i16, j16, j17);
        this.f368392b.getClass();
        SnsMethodCalculate.markEndTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter");
    }
}
