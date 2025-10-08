package ei3;

import android.content.Context;
import android.opengl.EGLContext;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.y2;
import kk3.c0;
import rg0.j1;

/* loaded from: classes13.dex */
public class e implements jn0.a {

    /* renamed from: d, reason: collision with root package name */
    public final RecordConfigProvider f221616d;

    /* renamed from: e, reason: collision with root package name */
    public final CameraPreviewGLSurfaceView f221617e;

    /* renamed from: f, reason: collision with root package name */
    public final VideoTransPara f221618f;

    /* renamed from: g, reason: collision with root package name */
    public final en0.a f221619g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f221620h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f221621i;

    /* renamed from: m, reason: collision with root package name */
    public xi3.b f221622m;

    /* renamed from: n, reason: collision with root package name */
    public xi3.a f221623n;

    public e(RecordConfigProvider configProvider, CameraPreviewGLSurfaceView previewPlugin) {
        VideoTransPara videoTransPara;
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        kotlin.jvm.internal.o.g(previewPlugin, "previewPlugin");
        this.f221616d = configProvider;
        this.f221617e = previewPlugin;
        Context context = previewPlugin.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f221619g = new en0.a(context);
        c0.f290904a.a(configProvider);
        Object objClone = configProvider.f146462n.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type com.tencent.mm.modelcontrol.VideoTransPara");
        this.f221618f = (VideoTransPara) objClone;
        if (t.f221692e && (videoTransPara = t.f221689b) != null) {
            Object objClone2 = videoTransPara.clone();
            kotlin.jvm.internal.o.e(objClone2, "null cannot be cast to non-null type com.tencent.mm.modelcontrol.VideoTransPara");
            this.f221618f = (VideoTransPara) objClone2;
        }
        boolean z16 = true;
        if (configProvider.f146459h == 1) {
            if (!t.f221692e) {
                int i16 = hi3.p.f261969a;
                int i17 = hi3.p.f261970b;
                int i18 = hi3.p.f261969a;
                VideoTransPara videoTransPara2 = this.f221618f;
                videoTransPara2.f66753d = (videoTransPara2.f66754e * i18) / i17;
                m2.j("MicroMsg.CameraContainerProcess", "SightRecordConfig init failed, fix videoPara", null);
            }
            if (!hm0.b.f263307a) {
                int i19 = configProvider.F;
                if (i19 == 2) {
                    this.f221618f.f66756g = (int) (r8.f66756g * 6.0f);
                    m2.j("MicroMsg.CameraContainerProcess", "final kbps: 6.0  " + this.f221618f.f66756g, null);
                } else if (i19 == 1) {
                    this.f221618f.f66756g = (int) (r8.f66756g * 8.0f);
                    m2.j("MicroMsg.CameraContainerProcess", "final kbps: 8.0  " + this.f221618f.f66756g, null);
                } else {
                    this.f221618f.f66756g = 8000000;
                    m2.j("MicroMsg.CameraContainerProcess", "final kbps: $2  " + this.f221618f.f66756g, null);
                }
            }
        }
        XEffectConfig xEffectConfig = configProvider.Q;
        if (!xEffectConfig.f178381e && !xEffectConfig.f178382f) {
            z16 = false;
        }
        this.f221620h = z16;
        wm0.d.f393531b = configProvider.F;
        m2.j("MicroMsg.CameraContainerProcess", "init CameraContainerProcess, scene: " + configProvider.F + "   " + this.f221618f, null);
    }

    @Override // jn0.a
    public boolean c() {
        Object objM = j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_PREVIEW_CROP_INT_SYNC, -1);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        m2.j("MicroMsg.CameraContainerProcess", "cuttype : " + iIntValue, null);
        if (iIntValue == 1) {
            kk3.f.f290925a = false;
            return false;
        }
        if (iIntValue == 2) {
            kk3.f.f290925a = true;
            return true;
        }
        if (r4.G().getBoolean("mediacodec_create_error", false)) {
            kk3.f.f290925a = true;
            return true;
        }
        Boolean boolValueOf = t.f221692e ? Boolean.valueOf(t.f221688a.b()) : this.f221616d.f146456e;
        kotlin.jvm.internal.o.d(boolValueOf);
        kk3.f.f290925a = boolValueOf.booleanValue();
        return boolValueOf.booleanValue();
    }

    @Override // jn0.a
    public boolean g() {
        boolean z16 = false;
        if (c()) {
            m2.j("MicroMsg.CameraContainerProcess", "useDaemonRecorder false", null);
            kk3.f.f290926b = false;
            return false;
        }
        RecordConfigProvider recordConfigProvider = this.f221616d;
        int i16 = recordConfigProvider.F;
        if (i16 != 2 && i16 != 1) {
            kk3.f.f290926b = false;
            m2.j("MicroMsg.CameraContainerProcess", "scene " + recordConfigProvider.F + " not use DaemonRecorder", null);
            return false;
        }
        if (getEncodeConfig().c() == 1) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("info: enable:[");
        en0.a aVar = this.f221619g;
        boolean z17 = aVar.f222179b;
        sb6.append(z17);
        sb6.append("] ramConfig:[");
        sb6.append(aVar.f222180c);
        sb6.append("] blackModelList:[");
        sb6.append(aVar.f222181d);
        sb6.append(']');
        m2.j("MicroMsg.DaemonChecker", sb6.toString(), null);
        if (z17 && aVar.a()) {
            z16 = true;
        }
        m2.j("MicroMsg.CameraContainerProcess", "useDaemonRecorder " + z16, null);
        kk3.f.f290926b = z16;
        return z16;
    }

    @Override // jn0.a
    public hn0.q getCameraPreviewView() {
        return this.f221617e;
    }

    @Override // jn0.a
    public Context getContext() {
        Context context = this.f221617e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // jn0.a
    public VideoTransPara getDaemonVideoTransPara() {
        VideoTransPara videoParam = this.f221616d.f146462n;
        kotlin.jvm.internal.o.f(videoParam, "videoParam");
        return videoParam;
    }

    @Override // jn0.a
    public fn0.a getEncodeConfig() {
        return new c(this);
    }

    @Override // jn0.a
    public pm0.c getPreviewRenderer() {
        boolean z16 = this.f221620h;
        if (!z16) {
            this.f221622m = null;
            this.f221623n = null;
        } else if (this.f221622m == null) {
            this.f221622m = new xi3.b(2);
            this.f221623n = new xi3.a();
            xi3.b bVar = this.f221622m;
            if (bVar != null) {
                bVar.f424029y = new d(this);
            }
        }
        if (z16) {
            return this.f221622m;
        }
        return null;
    }

    @Override // jn0.a
    public pm0.c getRecordRenderer() {
        if (this.f221620h) {
            return this.f221623n;
        }
        return null;
    }

    @Override // jn0.d
    public int getRecordScene() {
        return this.f221616d.F;
    }

    @Override // jn0.a
    public kn0.b getRecorder() {
        if (!this.f221620h) {
            return null;
        }
        VideoTransPara videoTransPara = getVideoTransPara();
        xi3.a aVar = this.f221623n;
        EGLContext eGLContext = this.f221617e.getEGLContext();
        kotlin.jvm.internal.o.d(eGLContext);
        xi3.b bVar = this.f221622m;
        lm0.c cVar = bVar != null ? bVar.f424027w : null;
        kotlin.jvm.internal.o.d(cVar);
        return new kn0.s(videoTransPara, aVar, eGLContext, cVar.f298746e);
    }

    @Override // jn0.d
    public int getResolutionLimit() {
        return t.f221692e ? t.f221690c : this.f221616d.f146457f;
    }

    @Override // jn0.a
    public VideoTransPara getVideoTransPara() {
        VideoTransPara videoTransPara;
        int i16;
        boolean z16 = t.f221692e;
        VideoTransPara videoTransPara2 = this.f221618f;
        if (z16 && (videoTransPara = t.f221689b) != null && ((i16 = videoTransPara.f66753d) != videoTransPara2.f66753d || videoTransPara.f66754e != videoTransPara2.f66754e)) {
            videoTransPara2.f66753d = i16;
            videoTransPara2.f66754e = videoTransPara.f66754e;
        }
        return videoTransPara2;
    }

    @Override // jn0.a
    public boolean isMute() {
        return this.f221621i;
    }
}
