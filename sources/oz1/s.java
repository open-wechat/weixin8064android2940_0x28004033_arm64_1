package oz1;

import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetect.model.u;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rg0.j1;
import v63.v;
import v63.w;

/* loaded from: classes13.dex */
public class s {

    /* renamed from: r */
    public static volatile s f323243r;

    /* renamed from: s */
    public static final String f323244s = s0.h().concat("/fdv_");

    /* renamed from: t */
    public static final String f323245t;

    /* renamed from: a */
    public w63.m f323246a;

    /* renamed from: c */
    public final q3 f323248c;

    /* renamed from: o */
    public final t63.l f323260o;

    /* renamed from: p */
    public final u f323261p;

    /* renamed from: q */
    public final w63.k f323262q;

    /* renamed from: b */
    public final Object f323247b = new Object();

    /* renamed from: d */
    public q f323249d = q.UNINITIALIZED;

    /* renamed from: e */
    public int f323250e = 0;

    /* renamed from: f */
    public boolean f323251f = false;

    /* renamed from: g */
    public int f323252g = 0;

    /* renamed from: h */
    public boolean f323253h = false;

    /* renamed from: i */
    public r f323254i = null;

    /* renamed from: j */
    public int f323255j = -1;

    /* renamed from: k */
    public int f323256k = -1;

    /* renamed from: l */
    public String f323257l = "";

    /* renamed from: m */
    public String f323258m = "";

    /* renamed from: n */
    public final or4.k f323259n = new or4.k(a3.f181960a);

    static {
        s0.h();
        f323245t = s0.h().concat("/fdv_t_");
    }

    public s() {
        this.f323248c = null;
        ((f11.d) t63.l.f361758a).getClass();
        this.f323260o = new f11.e();
        this.f323261p = new o(this);
        this.f323262q = new d(this);
        this.f323248c = new q3("face_video_handler");
    }

    public static void a(s sVar) {
        sVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f323244s);
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(".mp4");
        sVar.f323257l = sb6.toString();
    }

    public static void b(s sVar) {
        sVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f323245t);
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(".thumb");
        sVar.f323258m = sb6.toString();
    }

    public static void c(s sVar) {
        w6.h(sVar.f323257l);
        w6.h(sVar.f323258m);
    }

    public static s e() {
        s sVar;
        if (f323243r != null) {
            return f323243r;
        }
        synchronized (s.class) {
            if (f323243r == null) {
                f323243r = new s();
            }
            sVar = f323243r;
        }
        return sVar;
    }

    public void d() {
        i("MicroMsg.FaceVideoRecorder", "carson: cancel Record Video", new Object[0]);
        this.f323248c.postToWorker(new l(this));
    }

    public wk.c f() {
        w63.m mVar = this.f323246a;
        if (mVar != null) {
            return mVar.p();
        }
        m2.s("MicroMsg.FaceVideoRecorder", "hy: no media recorder", null);
        return null;
    }

    public boolean g(int i16, int i17, int i18, boolean z16, int i19, int i26, int i27, boolean z17, boolean z18) {
        j("MicroMsg.FaceVideoRecorder", "hy: init record", new Object[0]);
        j("MicroMsg.FaceVideoRecorder", "hy: cameraOrientation: %d, previewWidth: %d, previewHeight: %d,isLandscape: %b,  degree: %d, acceptVoiceFromOutside: %s , compatNotLogin: %b", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Boolean.valueOf(z16), Integer.valueOf(i19), Boolean.valueOf(z17), Boolean.valueOf(z18));
        VideoTransPara videoTransPara = new VideoTransPara();
        videoTransPara.f66765s = true;
        videoTransPara.f66753d = this.f323255j;
        videoTransPara.f66754e = this.f323256k;
        videoTransPara.f66755f = 30;
        videoTransPara.f66756g = 1200000;
        videoTransPara.f66759m = 10;
        videoTransPara.f66760n = 64000;
        videoTransPara.f66763q = 2;
        videoTransPara.f66764r = 1;
        videoTransPara.f66761o = 16000;
        videoTransPara.f66757h = 15;
        j("MicroMsg.FaceVideoRecorder", "hy: init serverProxy start", new Object[0]);
        t63.l lVar = this.f323260o;
        or4.k kVar = this.f323259n;
        if (!z18 || j1.b().n()) {
            f11.e eVar = (f11.e) lVar;
            eVar.getClass();
            if (kVar != null) {
                CaptureMMProxy.createProxy(new CaptureMMProxy(kVar));
            }
            w.e(videoTransPara, v.MMSightCameraConfig);
            eVar.f225454c = videoTransPara;
        } else {
            f11.e eVar2 = (f11.e) lVar;
            eVar2.getClass();
            if (kVar != null) {
                CaptureMMProxy captureMMProxy = new CaptureMMProxy(kVar);
                captureMMProxy.setCompatNotLogin(true);
                CaptureMMProxy.createProxy(captureMMProxy);
            }
            w.e(videoTransPara, v.MMSightCameraNotLoginConfig);
            eVar2.f225454c = videoTransPara;
        }
        j("MicroMsg.FaceVideoRecorder", "hy: init serverProxy end", new Object[0]);
        this.f323248c.postToWorker(new e(this, i16, i18, i17, z16, i19, z17, i26, i27));
        return true;
    }

    public boolean h() {
        boolean z16;
        synchronized (this.f323247b) {
            z16 = this.f323249d == q.STARTED;
        }
        return z16;
    }

    public final void i(String str, String str2, Object... objArr) {
        m2.e(str, "[" + this + "]" + str2, objArr);
    }

    public final void j(String str, String str2, Object... objArr) {
        m2.j(str, "[" + this + "]" + str2, objArr);
    }

    public boolean k() {
        i("MicroMsg.FaceVideoRecorder", "carson: start Record Video", new Object[0]);
        this.f323248c.postToWorker(new k(this));
        return true;
    }

    public void l(r rVar) {
        String filePath;
        String strB;
        i("MicroMsg.FaceVideoRecorder", "carson: stop Record Video", new Object[0]);
        synchronized (this.f323247b) {
            filePath = this.f323246a.getFilePath();
            strB = this.f323246a.b();
        }
        i("MicroMsg.FaceVideoRecorder", "stop video path: " + filePath + " thumbFile: " + strB, new Object[0]);
        this.f323248c.postToWorker(new n(this, rVar, filePath, strB));
    }
}
