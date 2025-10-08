package dn0;

import android.content.Context;
import android.graphics.Point;
import android.opengl.EGLContext;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import hn0.q;
import kn0.o0;
import kn0.s;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class j {

    /* renamed from: a */
    public final jn0.a f215042a;

    /* renamed from: b */
    public final wm0.o f215043b;

    /* renamed from: c */
    public kn0.b f215044c;

    /* renamed from: d */
    public kn0.b f215045d;

    /* renamed from: e */
    public final q3 f215046e;

    /* renamed from: f */
    public boolean f215047f;

    /* renamed from: g */
    public long f215048g;

    /* renamed from: h */
    public boolean f215049h;

    /* renamed from: i */
    public volatile boolean f215050i;

    /* renamed from: j */
    public volatile oh5.o f215051j;

    /* renamed from: k */
    public long f215052k;

    /* renamed from: l */
    public int f215053l;

    /* renamed from: m */
    public boolean f215054m;

    /* renamed from: n */
    public long f215055n;

    /* renamed from: o */
    public final Context f215056o;

    /* renamed from: p */
    public final gn0.b f215057p;

    /* renamed from: q */
    public volatile boolean f215058q;

    /* renamed from: r */
    public boolean f215059r;

    /* renamed from: s */
    public boolean f215060s;

    /* renamed from: t */
    public long f215061t;

    /* renamed from: u */
    public final lf0.g f215062u;

    /* renamed from: v */
    public pm0.c f215063v;

    public j(jn0.a process) {
        kotlin.jvm.internal.o.g(process, "process");
        this.f215042a = process;
        this.f215046e = new q3(Looper.getMainLooper());
        this.f215047f = true;
        this.f215051j = new oh5.o(0, 0, 0);
        this.f215053l = 1;
        this.f215055n = 2000L;
        this.f215060s = true;
        this.f215062u = new lf0.g();
        m2.o("MicroMsg.CameraPreviewContainer", process.toString(), new Object[0]);
        q cameraPreviewView = process.getCameraPreviewView();
        if (process.getPreviewRenderer() != null) {
            this.f215063v = process.getPreviewRenderer();
            pm0.c previewRenderer = process.getPreviewRenderer();
            kotlin.jvm.internal.o.d(previewRenderer);
            cameraPreviewView.u(previewRenderer, process.c());
        } else {
            l lVar = new l(process.c());
            this.f215063v = lVar;
            cameraPreviewView.u(lVar, process.c());
        }
        if (!ln0.c.d(Integer.valueOf(process.getRecordScene())) || process.c()) {
            this.f215043b = new wm0.i(process.getContext());
            g("isUseCamera2", Boolean.FALSE);
        } else {
            ym0.j jVar = new ym0.j(process.getContext());
            this.f215043b = jVar;
            if (ln0.c.e(process.getRecordScene())) {
                jVar.b();
            }
            g("isUseCamera2", Boolean.TRUE);
        }
        boolean z16 = x8.f182599a;
        this.f215052k = SystemClock.elapsedRealtime();
        Context context = process.getContext();
        this.f215056o = context;
        this.f215057p = new gn0.b(context, process);
    }

    public static /* synthetic */ void i(j jVar, boolean z16, Float f16, di5.l lVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = jVar.f215047f;
        }
        if ((i16 & 2) != 0) {
            f16 = null;
        }
        if ((i16 & 4) != 0) {
            lVar = null;
        }
        jVar.h(z16, f16, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        String str;
        long j16;
        String str2;
        String str3;
        String str4;
        wm0.o oVar;
        int i16;
        kn0.b bVarA;
        boolean z16;
        boolean zA;
        boolean z17;
        o0 o0Var;
        boolean z18 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        jn0.a aVar = this.f215042a;
        kn0.b recorder = aVar.getRecorder();
        m2.j("MicroMsg.CameraPreviewContainer", "createRecorder: " + this.f215044c + ", useCpuCrop:" + aVar.c() + ", process.getRecorder():" + recorder + ", mute:" + aVar.isMute(), null);
        kn0.b bVar = this.f215044c;
        if (bVar != null) {
            bVar.cancel();
            bVar.clear();
        }
        kn0.b bVar2 = this.f215045d;
        if (bVar2 != null) {
            bVar2.cancel();
            bVar2.clear();
        }
        fn0.a encodeConfig = aVar.getEncodeConfig();
        if (recorder != null) {
            this.f215044c = recorder;
            j16 = jElapsedRealtime;
        } else {
            boolean zC = aVar.c();
            p pVar = p.f215079a;
            wm0.o camera = this.f215043b;
            if (zC) {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markCpuCrop", null);
                g0.INSTANCE.B(985L, 8L, 1L);
                int iC = encodeConfig.c();
                VideoTransPara videoPara = aVar.getVideoTransPara();
                pm0.c recordRenderer = aVar.getRecordRenderer();
                kotlin.jvm.internal.o.g(videoPara, "videoPara");
                kotlin.jvm.internal.o.g(camera, "camera");
                if (iC == 2) {
                    if (recordRenderer == null) {
                        p.f215080b = new m();
                    } else {
                        p.f215080b = recordRenderer;
                    }
                    pm0.c cVar = p.f215080b;
                    if (cVar != null && camera.z() != null) {
                        Point point = new Point(wm0.c.f393523c, wm0.c.f393522b);
                        cVar.u(point.x, point.y);
                        cVar.r(wm0.c.f393524d);
                        cVar.m(wm0.c.f393528h);
                    }
                    s sVar = new s(videoPara, p.f215080b, null, -1, null);
                    camera.i(sVar.Z);
                    o0Var = sVar;
                } else {
                    o0 o0Var2 = new o0(videoPara);
                    if (camera.z() != null) {
                        o0Var2.setMirror(wm0.c.f393528h);
                    }
                    camera.i(o0Var2.O);
                    o0Var = o0Var2;
                }
                j16 = jElapsedRealtime;
                str2 = "markGpuCrop";
                str3 = "gpu crop, preview view egl context is null!!!";
                str4 = "markGpuCropFailed";
                oVar = camera;
                i16 = 2;
                bVarA = o0Var;
                str = "MicroMsg.MediaEditorIDKeyStat";
            } else {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markGpuCrop", null);
                g0 g0Var = g0.INSTANCE;
                g0Var.B(985L, 7L, 1L);
                if (aVar.getCameraPreviewView().getEGLContext() == null) {
                    m2.e("MicroMsg.CameraPreviewContainer", "gpu crop, preview view egl context is null!!!", null);
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markGpuCropFailed", null);
                    g0Var.B(985L, 10L, 1L);
                    return false;
                }
                int iC2 = encodeConfig.c();
                VideoTransPara videoTransPara = aVar.getVideoTransPara();
                EGLContext eGLContext = aVar.getCameraPreviewView().getEGLContext();
                kotlin.jvm.internal.o.d(eGLContext);
                str = "MicroMsg.MediaEditorIDKeyStat";
                j16 = jElapsedRealtime;
                str2 = "markGpuCrop";
                str3 = "gpu crop, preview view egl context is null!!!";
                str4 = "markGpuCropFailed";
                oVar = camera;
                i16 = 2;
                bVarA = pVar.a(iC2, videoTransPara, camera, eGLContext, aVar.getCameraPreviewView(), aVar.getRecordRenderer());
            }
            this.f215044c = bVarA;
            if (aVar.getEncodeConfig().c() == i16) {
                if (aVar.getVideoTransPara().f66752J == 1) {
                    z17 = true;
                    z16 = false;
                } else {
                    z16 = false;
                    z17 = false;
                }
                zA = com.tencent.mm.plugin.sight.base.c.a(z16, z17);
            } else {
                z16 = false;
                zA = com.tencent.mm.plugin.sight.base.c.a(true, aVar.getVideoTransPara().K == 1);
            }
            g("RecordMuxerType", Boolean.valueOf(zA));
            if (aVar.g() && !aVar.c()) {
                m2.j(str, str2, null);
                g0 g0Var2 = g0.INSTANCE;
                g0Var2.B(985L, 7L, 1L);
                if (aVar.getCameraPreviewView().getEGLContext() == null) {
                    m2.e("MicroMsg.CameraPreviewContainer", str3, null);
                    m2.j(str, str4, null);
                    g0Var2.B(985L, 10L, 1L);
                    return z16;
                }
                int iC3 = encodeConfig.c();
                VideoTransPara daemonVideoTransPara = aVar.getDaemonVideoTransPara();
                EGLContext eGLContext2 = aVar.getCameraPreviewView().getEGLContext();
                kotlin.jvm.internal.o.d(eGLContext2);
                this.f215045d = pVar.a(iC3, daemonVideoTransPara, oVar, eGLContext2, aVar.getCameraPreviewView(), aVar.getRecordRenderer());
            }
        }
        kn0.b bVar3 = this.f215044c;
        if (bVar3 != null) {
            bVar3.setMute(aVar.isMute());
        }
        kn0.b bVar4 = this.f215045d;
        if (bVar4 != null) {
            bVar4.setMute(true);
        }
        aVar.getCameraPreviewView().setOnDrawListener(new b(this));
        m2.j("MicroMsg.CameraPreviewContainer", "create recorder finish", null);
        g("REPORT_CREATE_RECORDER", Long.valueOf(SystemClock.elapsedRealtime() - j16));
        return true;
    }

    public final void b(wm0.c cVar) {
        int i16;
        kn0.b bVar = this.f215044c;
        if (bVar != null) {
            cVar.getClass();
            bVar.r(wm0.c.f393523c, wm0.c.f393522b, wm0.c.f393526f, wm0.c.f393527g);
        }
        jn0.a aVar = this.f215042a;
        if (bVar != null) {
            bVar.f(aVar.getEncodeConfig().getFilePath());
        }
        if (bVar != null) {
            bVar.w(aVar.getEncodeConfig().b());
        }
        StringBuilder sb6 = new StringBuilder("filePath : ");
        sb6.append(bVar != null ? bVar.getFilePath() : null);
        sb6.append("   thumbPath : ");
        sb6.append(bVar != null ? bVar.b() : null);
        m2.o("MicroMsg.CameraPreviewContainer", sb6.toString(), new Object[0]);
        kn0.b bVar2 = this.f215045d;
        if (bVar2 != null) {
            cVar.getClass();
            bVar2.r(wm0.c.f393523c, wm0.c.f393522b, wm0.c.f393526f, wm0.c.f393527g);
        }
        if (bVar2 != null) {
            bVar2.f(aVar.getEncodeConfig().getFilePath() + "_daemon");
        }
        if (bVar2 != null) {
            bVar2.w(aVar.getEncodeConfig().b() + "_daemon");
        }
        StringBuilder sb7 = new StringBuilder("filePath : ");
        sb7.append(bVar2 != null ? bVar2.getFilePath() : null);
        sb7.append("   thumbPath : ");
        sb7.append(bVar2 != null ? bVar2.b() : null);
        m2.o("MicroMsg.CameraPreviewContainer", sb7.toString(), new Object[0]);
        if (wm0.d.f393530a.a()) {
            i16 = 0;
        } else {
            cVar.getClass();
            i16 = wm0.c.f393524d;
        }
        kn0.b bVar3 = this.f215044c;
        boolean zK = bVar3 != null ? bVar3.k(i16) : false;
        kn0.b bVar4 = this.f215045d;
        boolean zK2 = bVar4 != null ? bVar4.k(i16) : false;
        kn0.b bVar5 = this.f215045d;
        if ((bVar5 instanceof s) && (this.f215044c instanceof s)) {
            kotlin.jvm.internal.o.e(bVar5, "null cannot be cast to non-null type com.tencent.mm.media.widget.recorder.MediaCodecMP4MuxRecorder");
            s sVar = (s) bVar5;
            kn0.b bVar6 = this.f215044c;
            kotlin.jvm.internal.o.e(bVar6, "null cannot be cast to non-null type com.tencent.mm.media.widget.recorder.MediaCodecMP4MuxRecorder");
            kn0.a aVar2 = ((s) bVar6).f291697h;
            if (aVar2 != null) {
                sVar.S = true;
                com.tencent.mm.plugin.sight.base.h sightEncode = sVar.f291706q;
                kotlin.jvm.internal.o.g(sightEncode, "sightEncode");
                aVar2.f291597J.add(sightEncode);
            }
        }
        kn0.b bVar7 = this.f215045d;
        if ((bVar7 instanceof o0) && (this.f215044c instanceof o0)) {
            kotlin.jvm.internal.o.e(bVar7, "null cannot be cast to non-null type com.tencent.mm.media.widget.recorder.X264YUVMP4MuxRecorder");
            o0 o0Var = (o0) bVar7;
            kn0.b bVar8 = this.f215044c;
            kotlin.jvm.internal.o.e(bVar8, "null cannot be cast to non-null type com.tencent.mm.media.widget.recorder.X264YUVMP4MuxRecorder");
            kn0.a aVar3 = ((o0) bVar8).f291660a;
            if (aVar3 != null) {
                com.tencent.mm.plugin.sight.base.h sightEncode2 = o0Var.D;
                kotlin.jvm.internal.o.g(sightEncode2, "sightEncode");
                aVar3.f291597J.add(sightEncode2);
            }
        }
        m2.o("MicroMsg.CameraPreviewContainer", "init recorder ret:" + zK + "  daemonRet:" + zK2, new Object[0]);
        this.f215054m = zK;
    }

    public final void c(float f16, float f17, int i16, int i17, long j16) {
        if (this.f215053l == 0) {
            this.f215043b.g(f16, f17, i16, i17, j16);
        }
    }

    public final void d() {
        try {
            m2.j("MicroMsg.CameraPreviewContainer", "release", null);
            wm0.o oVar = this.f215043b;
            ((wm0.b) oVar).H();
            oVar.release();
        } catch (Exception e16) {
            m2.n("MicroMsg.CameraPreviewContainer", e16, "camera release error:" + e16.getMessage(), new Object[0]);
        }
        gn0.b bVar = this.f215057p;
        bVar.f254658d.disable();
        bVar.f254656b = null;
        p.f215080b = null;
        this.f215042a.getCameraPreviewView().release();
        kn0.b bVar2 = this.f215044c;
        if (bVar2 != null) {
            bVar2.cancel();
        }
        kn0.b bVar3 = this.f215044c;
        if (bVar3 != null) {
            bVar3.clear();
        }
        kn0.b bVar4 = this.f215045d;
        if (bVar4 != null) {
            bVar4.cancel();
        }
        kn0.b bVar5 = this.f215045d;
        if (bVar5 != null) {
            bVar5.clear();
        }
        this.f215063v = null;
    }

    public final void e() {
        try {
            m2.j("MicroMsg.CameraPreviewContainer", "cancelRecord", null);
            kn0.b bVar = this.f215044c;
            if (bVar != null) {
                bVar.cancel();
            }
            kn0.b bVar2 = this.f215044c;
            if (bVar2 != null) {
                bVar2.clear();
            }
            kn0.b bVar3 = this.f215045d;
            if (bVar3 != null) {
                bVar3.cancel();
            }
            kn0.b bVar4 = this.f215045d;
            if (bVar4 != null) {
                bVar4.clear();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.CameraPreviewContainer", e16, "cancel record error", new Object[0]);
        }
        wm0.o oVar = this.f215043b;
        if (((wm0.b) oVar).G()) {
            a();
            wm0.c cVarZ = oVar.z();
            if (cVarZ != null) {
                b(cVarZ);
            }
        }
    }

    public final void f(long j16) {
        m2.j("MicroMsg.CameraPreviewContainer", "setRecordMiniTime:" + j16, null);
        this.f215055n = j16;
    }

    public final void g(String str, Object obj) {
        this.f215062u.h(str, obj);
    }

    public final void h(boolean z16, Float f16, di5.l lVar) {
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        g("OpenCameraTimeStamp", Long.valueOf(jElapsedRealtime));
        if (this.f215053l == 0) {
            m2.e("MicroMsg.CameraPreviewContainer", "startPreview, already in preview state", null);
            return;
        }
        this.f215053l = 0;
        StringBuilder sb6 = new StringBuilder("startPreview process.useCpuCrop():");
        jn0.a aVar = this.f215042a;
        sb6.append(aVar.c());
        m2.o("MicroMsg.CameraPreviewContainer", sb6.toString(), new Object[0]);
        this.f215047f = z16;
        if (!z16 && !ln0.c.f298817c) {
            this.f215047f = true;
            m2.j("MicroMsg.CameraPreviewContainer", "force useBackGroundCamera", null);
        }
        if (this.f215047f && !ln0.c.f298818d) {
            this.f215047f = false;
            m2.j("MicroMsg.CameraPreviewContainer", "force useFrontGroundCamera", null);
        }
        wm0.o oVar = this.f215043b;
        oVar.e(aVar.getContext(), this.f215047f);
        if (aVar.c()) {
            oVar.i(aVar.getCameraPreviewView().getFrameDataCallback());
        }
        g("CameraOpenCost", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        aVar.getCameraPreviewView().l(new d(this, f16, lVar));
    }

    public final boolean j(boolean z16, int i16) {
        kn0.b bVar;
        m2.o("MicroMsg.CameraPreviewContainer", b3.NAME, new Object[0]);
        if (this.f215043b.z() == null || (bVar = this.f215044c) == null) {
            m2.o("MicroMsg.CameraPreviewContainer", "cameraConfig is null", new Object[0]);
            return false;
        }
        if (!this.f215054m) {
            m2.j("MicroMsg.CameraPreviewContainer", "startRecord, initRecorder failed", null);
            return false;
        }
        if (bVar != null) {
            bVar.setMirror(wm0.c.f393528h && this.f215060s);
        }
        int i17 = wm0.d.f393530a.a() ? 0 : wm0.c.f393524d;
        kn0.b bVar2 = this.f215044c;
        Integer numValueOf = bVar2 != null ? Integer.valueOf(bVar2.y(i17, z16, i16)) : null;
        m2.j("MicroMsg.CameraPreviewContainer", "start record ret:" + numValueOf, null);
        Integer numValueOf2 = -1;
        if (this.f215042a.g()) {
            kn0.b bVar3 = this.f215045d;
            if (bVar3 != null) {
                bVar3.setMirror(wm0.c.f393528h && this.f215060s);
            }
            kn0.b bVar4 = this.f215045d;
            numValueOf2 = bVar4 != null ? Integer.valueOf(bVar4.y(i17, z16, i16)) : null;
        }
        if ((numValueOf == null || numValueOf.intValue() != 0) && (numValueOf2 == null || numValueOf2.intValue() != 0)) {
            return false;
        }
        m2.j("MicroMsg.CameraPreviewContainer", "start record base ret:" + numValueOf + " daemon ret:" + numValueOf2 + " ,use daemon record:" + this.f215042a.g(), null);
        boolean z17 = x8.f182599a;
        this.f215048g = SystemClock.elapsedRealtime();
        this.f215049h = true;
        this.f215058q = false;
        g0.INSTANCE.idkeyStat(985L, 147L, 1L, false);
        return true;
    }

    public final void k() {
        wm0.o oVar = this.f215043b;
        if (this.f215053l == 1) {
            return;
        }
        this.f215053l = 1;
        m2.o("MicroMsg.CameraPreviewContainer", "stopPreview", new Object[0]);
        try {
            oVar.release();
        } catch (Exception e16) {
            m2.n("MicroMsg.CameraPreviewContainer", e16, "camera relase error:" + e16.getMessage(), new Object[0]);
        }
        jn0.a aVar = this.f215042a;
        oVar.v(aVar.getCameraPreviewView().getFrameDataCallback());
        aVar.getCameraPreviewView().n();
        if (this.f215059r) {
            return;
        }
        this.f215057p.a(false, null);
    }

    public final boolean l(di5.l lVar) {
        if (!this.f215049h) {
            return true;
        }
        this.f215049h = false;
        long j16 = this.f215048g;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 < this.f215055n) {
            m2.o("MicroMsg.CameraPreviewContainer", "stopRecord " + (SystemClock.elapsedRealtime() - this.f215048g), new Object[0]);
            g0.INSTANCE.idkeyStat(985L, 148L, 1L, false);
            e();
            return false;
        }
        m2.o("MicroMsg.CameraPreviewContainer", "stopRecord start", new Object[0]);
        um0.a aVar = new um0.a(j3.NAME);
        f0 f0Var = new f0();
        h0 h0Var = new h0();
        h0Var.f292782d = new fn0.b(null, null, false, 0, 0, null, null, 0, 0, null, null, null, false, null, null, 0, 65535, null);
        h0 h0Var2 = new h0();
        h0Var2.f292782d = new g(h0Var, this, lVar);
        if (this.f215042a.g()) {
            g0.INSTANCE.idkeyStat(985L, 149L, 1L, false);
        }
        h0 h0Var3 = new h0();
        kn0.b bVar = this.f215044c;
        h0Var3.f292782d = bVar;
        if (bVar != null) {
            bVar.g(new e(this, h0Var3, aVar, h0Var, f0Var, h0Var2, lVar));
        }
        kn0.b bVar2 = this.f215045d;
        if (bVar2 == null) {
            return true;
        }
        bVar2.g(new f(this, aVar, h0Var, f0Var, h0Var2, lVar));
        return true;
    }

    public final boolean m(boolean z16) {
        if (!ln0.c.a()) {
            m2.j("MicroMsg.CameraPreviewContainer", "only one camera,forbid switch", null);
            return !ln0.c.f298817c;
        }
        StringBuilder sb6 = new StringBuilder("flipCamera time space:");
        long j16 = this.f215052k;
        boolean z17 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - j16);
        m2.j("MicroMsg.CameraPreviewContainer", sb6.toString(), null);
        if (!z16) {
            if (SystemClock.elapsedRealtime() - this.f215052k < 1000) {
                return this.f215047f;
            }
        }
        this.f215052k = SystemClock.elapsedRealtime();
        if (this.f215049h) {
            kn0.b bVar = this.f215044c;
            if (bVar != null) {
                bVar.pause();
            }
            kn0.b bVar2 = this.f215045d;
            if (bVar2 != null) {
                bVar2.pause();
            }
        }
        this.f215042a.getCameraPreviewView().z();
        this.f215047f = ((wm0.b) this.f215043b).M();
        wm0.c cVarZ = this.f215043b.z();
        boolean z18 = false;
        if (!this.f215059r) {
            this.f215057p.a(!this.f215047f && this.f215042a.n(), cVarZ);
        }
        if (cVarZ != null) {
            this.f215042a.getCameraPreviewView().p(cVarZ);
            if (!wm0.d.f393530a.a()) {
                pm0.c cVar = p.f215080b;
                if (cVar != null) {
                    cVar.u(wm0.c.f393523c, wm0.c.f393522b);
                }
                pm0.c cVar2 = p.f215080b;
                if (cVar2 != null) {
                    cVar2.r(wm0.c.f393524d);
                }
                pm0.c cVar3 = p.f215080b;
                if (cVar3 != null) {
                    cVar3.m(wm0.c.f393528h);
                }
                kn0.b bVar3 = this.f215044c;
                if (bVar3 != null) {
                    bVar3.setMirror(wm0.c.f393528h && this.f215060s);
                }
                kn0.b bVar4 = this.f215045d;
                if (bVar4 != null) {
                    if (wm0.c.f393528h && this.f215060s) {
                        z18 = true;
                    }
                    bVar4.setMirror(z18);
                }
            }
            kn0.b bVar5 = this.f215044c;
            if (bVar5 != null) {
                bVar5.r(wm0.c.f393523c, wm0.c.f393522b, wm0.c.f393526f, wm0.c.f393527g);
            }
            kn0.b bVar6 = this.f215045d;
            if (bVar6 != null) {
                bVar6.r(wm0.c.f393523c, wm0.c.f393522b, wm0.c.f393526f, wm0.c.f393527g);
            }
            if (this.f215049h) {
                this.f215051j = new oh5.o(Integer.valueOf(wm0.c.f393524d), Integer.valueOf(wm0.c.f393523c), Integer.valueOf(wm0.c.f393522b));
                this.f215050i = true;
            }
        }
        return this.f215047f;
    }

    public final void n(String tag, boolean z16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f215043b.j(tag, z16);
    }

    public final void o(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        wm0.o oVar = this.f215043b;
        if (!((wm0.b) oVar).G()) {
            m2.e("MicroMsg.CameraPreviewContainer", "camera.isCameraPreviewing : false", null);
            callback.invoke(null);
            return;
        }
        int[] iArr = ln0.c.f298815a;
        jn0.a process = this.f215042a;
        kotlin.jvm.internal.o.g(process, "process");
        int recordScene = process.getRecordScene();
        if (((recordScene == 1 || recordScene == 2 || recordScene == 9) && ln0.c.c() && ln0.c.d(Integer.valueOf(process.getRecordScene())) && ln0.c.b()) && !ln0.c.e(process.getRecordScene())) {
            boolean z16 = x8.f182599a;
            oVar.h(new h(this, SystemClock.elapsedRealtime(), callback));
            return;
        }
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        pm0.c cVar = this.f215063v;
        if (cVar != null) {
            cVar.q(new i(this, callback, jElapsedRealtime));
            cVar.s();
        }
    }

    public final void p(boolean z16, boolean z17, int i16) {
        if (this.f215053l == 0) {
            this.f215043b.t(z16, z17, i16);
        }
    }
}
