package com.tencent.maas.instamovie;

import com.tencent.maas.model.time.MJTime;
import com.tencent.tav.decoder.EncoderWriter;
import java.util.Map;

/* loaded from: classes6.dex */
public class MJRecordingSettings {

    /* renamed from: a, reason: collision with root package name */
    public final yf.e f29596a;

    /* renamed from: b, reason: collision with root package name */
    public final yf.a f29597b;

    /* renamed from: c, reason: collision with root package name */
    public final yf.d f29598c;

    /* renamed from: d, reason: collision with root package name */
    public final yf.c f29599d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29600e;

    /* renamed from: f, reason: collision with root package name */
    public final int f29601f;

    /* renamed from: g, reason: collision with root package name */
    public final int f29602g;

    /* renamed from: h, reason: collision with root package name */
    public final MJTime f29603h;

    /* renamed from: i, reason: collision with root package name */
    public Map f29604i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f29605j;

    /* renamed from: k, reason: collision with root package name */
    public d f29606k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f29607l;

    /* renamed from: m, reason: collision with root package name */
    public int f29608m;

    /* renamed from: n, reason: collision with root package name */
    public yf.b f29609n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f29610o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f29611p;

    public MJRecordingSettings(yf.e eVar, yf.a aVar, yf.d dVar, yf.c cVar, int i16, int i17, int i18) {
        this.f29603h = MJTime.PositiveInfinityTime;
        this.f29606k = d.FollowTemplate;
        this.f29607l = true;
        this.f29609n = yf.b.None;
        this.f29610o = false;
        this.f29611p = false;
        this.f29596a = eVar;
        this.f29597b = aVar;
        this.f29598c = dVar;
        this.f29599d = cVar;
        this.f29600e = i16;
        this.f29601f = i17;
        this.f29602g = i18;
    }

    public static MJRecordingSettings getDefault1080pSettings() {
        return new MJRecordingSettings(yf.e.H264, yf.a.MPEG4AAC, yf.d.MP4, yf.c.DIMENSION_LEVEL_1080, 300000, EncoderWriter.OUTPUT_AUDIO_BIT_RATE, 30);
    }

    public int getAudioCodecID() {
        return this.f29597b.f435265d;
    }

    public int getAverageAudioBitRate() {
        return this.f29601f;
    }

    public d getCamOSTMode() {
        return this.f29606k;
    }

    public int getCamOSTModeValue() {
        return this.f29606k.f29639d;
    }

    public int getChecksumType() {
        return this.f29609n.f435269d;
    }

    public int getMaxKeyframeInterval() {
        return this.f29602g;
    }

    public MJTime getMaxRecordingDuration() {
        return this.f29603h;
    }

    public int getMediaContainerType() {
        return this.f29598c.f435282d;
    }

    public Map<String, String> getMetaData() {
        return this.f29604i;
    }

    public int getVideoBitsPerFrame() {
        return this.f29600e;
    }

    public int getVideoCWAngle() {
        return this.f29608m;
    }

    public int getVideoCodecID() {
        return this.f29596a.f435287d;
    }

    public int getVideoDimensionLevel() {
        return this.f29599d.f435278d;
    }

    public boolean isDisableExportingAtPreviewing() {
        return this.f29610o;
    }

    public boolean isExportPhoto() {
        return this.f29611p;
    }

    public boolean isGenerateCoverImage() {
        return false;
    }

    public boolean isOutputMixedWithBGM() {
        return this.f29607l;
    }

    public boolean isUseMetadataTags() {
        return this.f29605j;
    }

    public MJRecordingSettings(yf.e eVar, yf.a aVar, yf.d dVar, yf.c cVar, int i16, int i17, int i18, MJTime mJTime) {
        this.f29603h = MJTime.PositiveInfinityTime;
        this.f29606k = d.FollowTemplate;
        this.f29607l = true;
        this.f29609n = yf.b.None;
        this.f29610o = false;
        this.f29611p = false;
        this.f29596a = eVar;
        this.f29597b = aVar;
        this.f29598c = dVar;
        this.f29599d = cVar;
        this.f29600e = i16;
        this.f29601f = i17;
        this.f29602g = i18;
        this.f29603h = mJTime;
    }
}
