package j24;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.mmdata.rpt.StoryDownloadReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes4.dex */
public final class d2 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f276280d;

    /* renamed from: e, reason: collision with root package name */
    public aw0.f0 f276281e;

    /* renamed from: f, reason: collision with root package name */
    public e24.o f276282f;

    /* renamed from: g, reason: collision with root package name */
    public z14.h f276283g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j2 f276284h;

    public d2(j2 j2Var) {
        this.f276284h = j2Var;
    }

    @Override // dm.m
    public void e(String mediaId, int i16, dm.g gVar) {
        long j16;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        StringBuilder sb6 = new StringBuilder("onFinish, mediaId:");
        sb6.append(mediaId);
        sb6.append(", ret:");
        sb6.append(i16);
        sb6.append(", sceneResult:");
        sb6.append(gVar != null ? gVar.field_retCode : 0);
        sb6.append(" this:");
        sb6.append(this);
        sb6.append(" currVideoItem:");
        z14.h hVar = this.f276284h.f276336f;
        sb6.append(hVar != null ? hVar.f441078d : null);
        m2.j("MicroMsg.VideoPlayProxy", sb6.toString(), null);
        z14.h hVar2 = this.f276283g;
        if (hVar2 != null) {
            d24.b bVar = d24.b.f207609a;
            long j17 = hVar2.f441076b;
            Long lValueOf = Long.valueOf(j17);
            Map map = d24.b.f207611c;
            if (map.containsKey(lValueOf)) {
                s.e.a(map.get(Long.valueOf(j17)));
                if (j17 != 0) {
                    s.e.a(map.get(Long.valueOf(j17)));
                }
            }
            u1 u1Var = u1.f276415a;
            long j18 = hVar2.f441076b;
            Long l16 = u1.f276427m;
            if (l16 != null && l16.longValue() == j18) {
                u1.f276427m = 0L;
            }
            if (u1.f276430p != j18) {
                u1.f276430p = j18;
                if (u1.f276417c != 0 && u1.f276419e != 0 && u1.f276423i.size() <= 0) {
                    o1 o1Var = u1.f276425k;
                    if (o1Var != null) {
                        m2.j("MicroMsg.GroupData.StoryVideoPreloadMgr", "resetWalk", null);
                        o1Var.f276374e = o1Var.f276370a;
                        o1Var.f276375f = o1Var.f276371b;
                        o1Var.f276376g = 0;
                    }
                    u1Var.m(false);
                }
            }
        }
        com.tencent.mm.feature.sight.api.o oVar = (com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class);
        e24.o oVar2 = this.f276282f;
        String str = oVar2 != null ? oVar2.field_filePath : null;
        ((n90.e) oVar).getClass();
        if (com.tencent.mm.plugin.sight.base.e.c(str, true) != null) {
            StoryDownloadReportStruct storyDownloadReportStruct = d24.d.f207638l;
            storyDownloadReportStruct.f57979j = r2.f152630a;
            storyDownloadReportStruct.f57980k = r2.f152631b;
            storyDownloadReportStruct.f57981l = r2.f152636g;
            storyDownloadReportStruct.f57982m = r2.f152634e;
            storyDownloadReportStruct.f57983n = r2.f152632c;
            storyDownloadReportStruct.f57984o = r2.f152633d;
            storyDownloadReportStruct.f57986q = r2.f152635f;
        }
        StoryDownloadReportStruct storyDownloadReportStruct2 = d24.d.f207638l;
        e24.o oVar3 = this.f276282f;
        storyDownloadReportStruct2.f57978i = oVar3 != null ? oVar3.field_totalSize : 0L;
        storyDownloadReportStruct2.f57974e = storyDownloadReportStruct2.b("VideoUrl", oVar3 != null ? oVar3.field_url : null, true);
        StoryDownloadReportStruct storyDownloadReportStruct3 = d24.d.f207638l;
        xv.w wVar = (xv.w) bv4.n0.c(xv.w.class);
        e24.o oVar4 = this.f276282f;
        storyDownloadReportStruct3.f57975f = storyDownloadReportStruct3.b("NewMd5", ((wv.a) wVar).fa(oVar4 != null ? oVar4.field_filePath : null), true);
        if (gVar != null) {
            StoryDownloadReportStruct storyDownloadReportStruct4 = d24.d.f207638l;
            storyDownloadReportStruct4.f57976g = gVar.field_startTime;
            storyDownloadReportStruct4.f57977h = gVar.field_endTime;
        }
        if ((gVar != null ? gVar.field_usedSvrIps : null) != null) {
            StringBuffer stringBuffer = new StringBuffer();
            String[] field_usedSvrIps = gVar.field_usedSvrIps;
            kotlin.jvm.internal.o.f(field_usedSvrIps, "field_usedSvrIps");
            for (String str2 : field_usedSvrIps) {
                stringBuffer.append(str2);
                stringBuffer.append("|");
            }
            StoryDownloadReportStruct storyDownloadReportStruct5 = d24.d.f207638l;
            storyDownloadReportStruct5.f57985p = storyDownloadReportStruct5.b("CDNIp", stringBuffer.toString(), true);
        }
        f2 f2Var = this.f276284h.f276332b;
        if (f2Var != null) {
            StoryDownloadReportStruct storyDownloadReportStruct6 = d24.d.f207638l;
            storyDownloadReportStruct6.f57987r = f2Var.f276308g;
            kotlin.jvm.internal.o.d(f2Var);
            if (f2Var.f276309h) {
                j16 = 3;
            } else {
                f2 f2Var2 = this.f276284h.f276332b;
                kotlin.jvm.internal.o.d(f2Var2);
                j16 = f2Var2.f276308g > 0 ? 2L : 1L;
            }
            storyDownloadReportStruct6.f57988s = j16;
        }
        d24.d.f207638l.k();
        d24.d.f207638l = new StoryDownloadReportStruct();
        ah0.v.V(new a2(this, mediaId, i16));
    }

    @Override // dm.m
    public void f(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        StringBuilder sb6 = new StringBuilder("onProgress, mediaId:");
        sb6.append(mediaId);
        sb6.append(", offset:");
        sb6.append(j16);
        sb6.append(", total:");
        sb6.append(j17);
        sb6.append(" this:");
        sb6.append(this);
        sb6.append(" currVideoItem:");
        z14.h hVar = this.f276284h.f276336f;
        sb6.append(hVar != null ? hVar.f441078d : null);
        m2.j("MicroMsg.VideoPlayProxy", sb6.toString(), null);
        ah0.v.V(new c2(this.f276284h, mediaId, j16, j17, this));
    }

    @Override // dm.m
    public void onDataAvailable(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        StringBuilder sb6 = new StringBuilder("onDataAvailable, mediaId:");
        sb6.append(mediaId);
        sb6.append(", offset:");
        sb6.append(j16);
        sb6.append(", length:");
        sb6.append(j17);
        sb6.append(" this:");
        sb6.append(this);
        sb6.append(" currVideoItem:");
        z14.h hVar = this.f276284h.f276336f;
        sb6.append(hVar != null ? hVar.f441078d : null);
        m2.j("MicroMsg.VideoPlayProxy", sb6.toString(), null);
        ah0.v.V(new z1(this.f276284h, mediaId, j16, j17));
    }

    @Override // dm.m
    public void onM3U8Ready(String mediaId, String str) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        StringBuilder sb6 = new StringBuilder("onMoovReady, mediaId:");
        sb6.append(str);
        sb6.append(", offset:");
        sb6.append(j16);
        sb6.append(", length:");
        sb6.append(j17);
        sb6.append(", isMoovReady:");
        sb6.append(this.f276280d);
        sb6.append(" this:");
        sb6.append(this);
        sb6.append(" currVideoItem:");
        z14.h hVar = this.f276284h.f276336f;
        sb6.append(hVar != null ? hVar.f441078d : null);
        m2.j("MicroMsg.VideoPlayProxy", sb6.toString(), null);
        if (this.f276280d) {
            return;
        }
        this.f276280d = true;
        ah0.v.V(new b2(this.f276284h, str, j16, j17, videoInfo));
    }
}
