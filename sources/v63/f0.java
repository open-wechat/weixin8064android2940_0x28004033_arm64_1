package v63;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tavkit.component.TAVExporter;

/* loaded from: classes13.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    public int f379369a;

    /* renamed from: b, reason: collision with root package name */
    public VideoTransPara f379370b;

    /* renamed from: c, reason: collision with root package name */
    public int f379371c;

    /* renamed from: d, reason: collision with root package name */
    public int f379372d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f379373e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f379374f;

    /* renamed from: g, reason: collision with root package name */
    public int f379375g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f379376h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f379377i;

    public f0() {
        this.f379369a = 2;
        this.f379371c = -1;
        this.f379373e = false;
        this.f379374f = false;
        this.f379375g = -1;
        this.f379376h = true;
        this.f379377i = false;
    }

    public static f0 a(int i16, VideoTransPara videoTransPara) {
        f0 f0Var;
        switch (i16) {
            case 1:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig1", null);
                f0Var = new f0(2, videoTransPara);
                f0Var.f379374f = false;
                break;
            case 2:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig2", null);
                f0Var = new f0(2, videoTransPara);
                f0Var.f379374f = false;
                f0Var.c();
                f0Var.d(TAVExporter.VIDEO_EXPORT_WIDTH);
                break;
            case 3:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig3", null);
                f0Var = new f0(1, videoTransPara);
                f0Var.f379374f = false;
                break;
            case 4:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig4", null);
                f0Var = new f0(1, videoTransPara);
                f0Var.f379374f = false;
                f0Var.c();
                f0Var.d(TAVExporter.VIDEO_EXPORT_WIDTH);
                break;
            case 5:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig5", null);
                f0Var = new f0(2, videoTransPara);
                f0Var.f379374f = true;
                f0Var.f379373e = false;
                f0Var.d(TAVExporter.VIDEO_EXPORT_WIDTH);
                break;
            case 6:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig6", null);
                f0Var = new f0(1, videoTransPara);
                f0Var.f379374f = true;
                f0Var.d(TAVExporter.VIDEO_EXPORT_WIDTH);
                break;
            case 7:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig7", null);
                f0Var = new f0(2, videoTransPara);
                f0Var.f379374f = true;
                f0Var.b();
                f0Var.f379373e = false;
                break;
            case 8:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig8", null);
                f0Var = new f0(2, videoTransPara);
                f0Var.f379374f = true;
                f0Var.b();
                f0Var.f379373e = true;
                break;
            case 9:
                f0Var = new f0(1, videoTransPara);
                f0Var.f379374f = true;
                f0Var.b();
                f0Var.f379373e = false;
                break;
            case 10:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig10", null);
                f0Var = new f0(1, videoTransPara);
                f0Var.f379374f = true;
                f0Var.b();
                f0Var.f379373e = true;
                break;
            case 11:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig10", null);
                f0Var = new f0(2, videoTransPara);
                f0Var.f379374f = true;
                f0Var.b();
                f0Var.f379373e = false;
                f0Var.c();
                break;
            case 12:
                m2.j("MicroMsg.RecoderParameter", "setToPresetConfig10", null);
                f0Var = new f0(2, videoTransPara);
                f0Var.f379374f = true;
                f0Var.f379375g = 1080;
                f0Var.f379373e = false;
                f0Var.c();
                break;
            default:
                return null;
        }
        f0Var.f379371c = i16;
        return f0Var;
    }

    public f0 b() {
        this.f379375g = this.f379370b.f66753d * 2;
        return this;
    }

    public f0 c() {
        this.f379372d = this.f379370b.f66756g * 2;
        this.f379377i = true;
        return this;
    }

    public f0 d(int i16) {
        this.f379375g = i16;
        return this;
    }

    public String toString() {
        return String.format("mediatype %s videoBitrate : %s isEnableLandscapeMode %s needRotateEachFrame %s isNeedRealtimeScale %s resolutionLimit %s videoParams %s", Integer.valueOf(this.f379369a), Integer.valueOf(this.f379372d), Boolean.FALSE, Boolean.valueOf(this.f379373e), Boolean.valueOf(this.f379374f), Integer.valueOf(this.f379375g), this.f379370b);
    }

    public f0(int i16, VideoTransPara videoTransPara) {
        this.f379371c = -1;
        this.f379373e = false;
        this.f379374f = false;
        this.f379375g = -1;
        this.f379376h = true;
        this.f379377i = false;
        this.f379370b = videoTransPara;
        this.f379369a = i16;
        this.f379372d = videoTransPara.f66756g;
        this.f379375g = videoTransPara.f66753d;
    }
}
