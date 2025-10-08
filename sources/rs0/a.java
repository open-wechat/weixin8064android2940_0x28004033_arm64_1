package rs0;

import bv4.n0;
import com.tencent.maas.instamovie.MJExportSettings;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;

/* loaded from: classes6.dex */
public abstract class a {
    public static final void a(MJExportSettings mJExportSettings) {
        kotlin.jvm.internal.o.g(mJExportSettings, "<this>");
        mJExportSettings.f29567k = true;
        mJExportSettings.f29570n = ((oy1.e) ((e0) n0.c(e0.class))).ma(c0.clicfg_sns_template_cover_blackness_ratio_threshold, 0.0f);
        mJExportSettings.f29569m = MJTime.fromMilliseconds(((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_sns_template_cover_frame_max_duration, 1500L));
        mJExportSettings.f29568l = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_template_cover_frame_interval, 15);
        float fMa = ((oy1.e) ((e0) n0.c(e0.class))).ma(c0.clicfg_sns_template_cover_clarity_threshold, -1.0f);
        mJExportSettings.f29571o = fMa < 0.0f ? Float.POSITIVE_INFINITY : fMa;
        m2.j("MicroMsg.SnsTemplate.SnsMaasMovieSessionConfigProviderImpl", "provideExportSettings: Cover DetectionEnable=" + mJExportSettings.isCoverImageDetectionEnabled() + ", DarkThreshold=" + mJExportSettings.getCoverImageDetectionDarknessRatioThreshold() + ", MaxDuration=" + mJExportSettings.getCoverImageDetectionMaxDuration() + ", FrameInterval=" + mJExportSettings.getCoverImageDetectionFrameInterval() + ", ClarityThreshold=" + fMa, null);
    }
}
