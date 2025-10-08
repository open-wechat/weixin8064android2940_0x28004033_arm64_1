package as0;

import bv4.n0;
import com.tencent.maas.instamovie.MJExportSettings;
import com.tencent.maas.instamovie.mediafoundation.FrameRate;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a implements os0.e {

    /* renamed from: a */
    public static final a f8838a = new a();

    @Override // os0.e
    public Object a(List list, Continuation continuation) {
        VideoTransPara videoTransParaMa = mu0.r.Ka().Ma();
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_maas_export_video_fps, 30);
        int iSa2 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_maas_export_video_bitrate, 0);
        int i16 = (iSa2 == 0 ? videoTransParaMa.f66756g : iSa2) / iSa;
        int iSa3 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_maas_export_dimension_level, 0);
        if (iSa3 == 0) {
            iSa3 = videoTransParaMa.f66753d;
        }
        yf.c cVar = iSa3 > 1080 ? yf.c.DIMENSION_LEVEL_1440 : iSa3 > 720 ? yf.c.DIMENSION_LEVEL_1080 : iSa3 > 540 ? yf.c.DIMENSION_LEVEL_720 : yf.c.DIMENSION_LEVEL_540;
        m2.j("FinderMaasMovieSessionConfigProviderImpl", "provideExportSettings: fps: " + iSa + ", iframeInterval: " + (videoTransParaMa.f66759m * iSa) + ", videoBitrate: " + i16 + ", xVideoBitrate:" + iSa2 + ", configBitrate:" + videoTransParaMa.f66756g + ", audioBitrate: " + videoTransParaMa.f66760n + ", dimension: " + iSa3, null);
        return new MJExportSettings(iSa == 60 ? FrameRate.f29649h : FrameRate.f29646e, i16, videoTransParaMa.f66760n, yf.e.H264, yf.a.MPEG4AAC, yf.d.MP4, cVar, videoTransParaMa.f66759m * iSa);
    }
}
