package com.tencent.maas.instamovie;

import com.tencent.maas.instamovie.mediafoundation.FrameRate;
import com.tencent.maas.model.time.MJTime;
import com.tencent.tav.decoder.EncoderWriter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class MJExportSettings {

    /* renamed from: a, reason: collision with root package name */
    public final FrameRate f29557a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29558b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29559c;

    /* renamed from: d, reason: collision with root package name */
    public final yf.e f29560d;

    /* renamed from: e, reason: collision with root package name */
    public final yf.a f29561e;

    /* renamed from: f, reason: collision with root package name */
    public final yf.d f29562f;

    /* renamed from: g, reason: collision with root package name */
    public final yf.c f29563g;

    /* renamed from: h, reason: collision with root package name */
    public final int f29564h;

    /* renamed from: i, reason: collision with root package name */
    public String f29565i;

    /* renamed from: j, reason: collision with root package name */
    public final String f29566j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f29567k;

    /* renamed from: l, reason: collision with root package name */
    public int f29568l;

    /* renamed from: m, reason: collision with root package name */
    public MJTime f29569m;

    /* renamed from: n, reason: collision with root package name */
    public float f29570n;

    /* renamed from: o, reason: collision with root package name */
    public float f29571o;

    /* renamed from: p, reason: collision with root package name */
    public yf.b f29572p;

    /* renamed from: q, reason: collision with root package name */
    public Map f29573q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f29574r;

    public MJExportSettings(FrameRate frameRate, int i16, int i17, yf.e eVar, yf.a aVar, yf.d dVar, yf.c cVar, int i18) {
        this.f29557a = frameRate;
        this.f29558b = i16;
        this.f29559c = i17;
        this.f29560d = eVar;
        this.f29561e = aVar;
        this.f29562f = dVar;
        this.f29563g = cVar;
        this.f29564h = i18;
        this.f29565i = "";
        this.f29566j = null;
        this.f29567k = false;
        this.f29568l = 15;
        this.f29569m = MJTime.fromSeconds(5.0d);
        this.f29570n = 0.0f;
        this.f29571o = Float.POSITIVE_INFINITY;
        this.f29572p = yf.b.None;
    }

    public static MJExportSettings getDefault1080pSettings() {
        return new MJExportSettings(FrameRate.f29646e, 300000, EncoderWriter.OUTPUT_AUDIO_BIT_RATE, yf.e.H264, yf.a.MPEG4AAC, yf.d.MP4, yf.c.DIMENSION_LEVEL_1080, 30);
    }

    public static MJExportSettings getHEVC1080pSettings() {
        return new MJExportSettings(FrameRate.f29646e, 300000, EncoderWriter.OUTPUT_AUDIO_BIT_RATE, yf.e.HEVC, yf.a.MPEG4AAC, yf.d.MP4, yf.c.DIMENSION_LEVEL_1080, 30);
    }

    public int getAudioCodecID() {
        return this.f29561e.f435265d;
    }

    public int getAverageAudioBitRate() {
        return this.f29559c;
    }

    public int getChecksumType() {
        return this.f29572p.f435269d;
    }

    public String getCopyrightMetadata() {
        return this.f29566j;
    }

    public float getCoverImageClarityThreshold() {
        return this.f29571o;
    }

    public float getCoverImageDetectionDarknessRatioThreshold() {
        return this.f29570n;
    }

    public int getCoverImageDetectionFrameInterval() {
        return this.f29568l;
    }

    public MJTime getCoverImageDetectionMaxDuration() {
        return this.f29569m;
    }

    public FrameRate getFrameRate() {
        return this.f29557a;
    }

    public int getMaxKeyframeInterval() {
        return this.f29564h;
    }

    public int getMediaContainerType() {
        return this.f29562f.f435282d;
    }

    public Map<String, String> getMetaData() {
        return this.f29573q;
    }

    public int getVideoBitsPerFrame() {
        return this.f29558b;
    }

    public int getVideoCodecID() {
        return this.f29560d.f435287d;
    }

    public int getVideoDimensionLevel() {
        return this.f29563g.f435278d;
    }

    public String getVideoEncoderName() {
        return this.f29565i;
    }

    public boolean isCoverImageDetectionEnabled() {
        return this.f29567k;
    }

    public boolean isUseMetadataTags() {
        return this.f29574r;
    }

    public MJExportSettings(FrameRate frameRate, int i16, int i17, yf.e eVar, yf.a aVar, yf.d dVar, yf.c cVar, int i18, String str) {
        this.f29557a = frameRate;
        this.f29558b = i16;
        this.f29559c = i17;
        this.f29560d = eVar;
        this.f29561e = aVar;
        this.f29562f = dVar;
        this.f29563g = cVar;
        this.f29564h = i18;
        this.f29565i = str;
        this.f29566j = null;
        this.f29567k = false;
        this.f29568l = 15;
        this.f29569m = MJTime.fromSeconds(5.0d);
        this.f29570n = 0.0f;
        this.f29571o = Float.POSITIVE_INFINITY;
        this.f29572p = yf.b.None;
    }

    public MJExportSettings(FrameRate frameRate, int i16, int i17, yf.e eVar, yf.a aVar, yf.d dVar, yf.c cVar, int i18, String str, String str2) {
        this.f29557a = frameRate;
        this.f29558b = i16;
        this.f29559c = i17;
        this.f29560d = eVar;
        this.f29561e = aVar;
        this.f29562f = dVar;
        this.f29563g = cVar;
        this.f29564h = i18;
        this.f29565i = str;
        this.f29566j = str2;
        this.f29567k = false;
        this.f29568l = 15;
        this.f29569m = MJTime.fromSeconds(5.0d);
        this.f29570n = 0.0f;
        this.f29571o = Float.POSITIVE_INFINITY;
        this.f29572p = yf.b.None;
    }

    public MJExportSettings(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, String str, String str2) {
        FrameRate.FrameRateType frameRateType = (FrameRate.FrameRateType) ((HashMap) FrameRate.FrameRateType.f29658o).get(Integer.valueOf(i17));
        this.f29557a = new FrameRate(frameRateType == null ? null : frameRateType);
        this.f29558b = i27;
        this.f29559c = i28;
        yf.e eVar = (yf.e) ((HashMap) yf.e.f435285g).get(Integer.valueOf(i18));
        this.f29560d = eVar == null ? null : eVar;
        yf.a aVar = (yf.a) ((HashMap) yf.a.f435263f).get(Integer.valueOf(i19));
        this.f29561e = aVar == null ? null : aVar;
        yf.d dVar = (yf.d) ((HashMap) yf.d.f435280f).get(Integer.valueOf(i26));
        this.f29562f = dVar != null ? dVar : null;
        this.f29563g = yf.c.a(i16);
        this.f29564h = i29;
        this.f29565i = str;
        this.f29566j = str2;
    }
}
