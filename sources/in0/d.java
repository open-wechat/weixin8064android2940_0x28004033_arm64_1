package in0;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.SystemClock;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import di5.l;
import hn0.r;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public abstract class d {

    /* renamed from: a */
    public final r f271215a;

    /* renamed from: b */
    public final String f271216b;

    /* renamed from: c */
    public pm0.c f271217c;

    /* renamed from: d */
    public EGLContext f271218d;

    /* renamed from: e */
    public l f271219e;

    /* renamed from: f */
    public final int f271220f;

    /* renamed from: g */
    public final Object f271221g;

    public d(r view) {
        o.g(view, "view");
        this.f271215a = view;
        this.f271216b = "MicroMsg.AbsPreviewController";
        this.f271220f = v2helper.VOIP_ENC_HEIGHT_LV1;
        this.f271221g = new Object();
    }

    public static /* synthetic */ void h(d dVar, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: release");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        dVar.g(z16, z17);
    }

    public v63.o a() {
        return null;
    }

    public final SurfaceTexture b() {
        SurfaceTexture surfaceTexture;
        pm0.c cVar = this.f271217c;
        if (cVar == null) {
            return null;
        }
        synchronized (cVar) {
            surfaceTexture = cVar.f328717i;
        }
        return surfaceTexture;
    }

    public final lm0.c c() {
        pm0.c cVar = this.f271217c;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public final void d(GL10 gl10) {
        pm0.c cVar = this.f271217c;
        if (cVar != null) {
            cVar.onDrawFrame(gl10);
        }
    }

    public final void e(GL10 gl10, int i16, int i17) {
        pm0.c cVar = this.f271217c;
        if (cVar != null) {
            cVar.onSurfaceChanged(gl10, i16, i17);
        }
    }

    public final void f(GL10 gl10, EGLConfig eGLConfig) {
        this.f271218d = EGL14.eglGetCurrentContext();
        EGL14.eglGetCurrentSurface(12377);
        pm0.c cVar = this.f271217c;
        if (cVar != null) {
            cVar.onSurfaceCreated(gl10, eGLConfig);
        }
    }

    public final void g(boolean z16, boolean z17) {
        m2.j(this.f271216b, "release, needPostRenderThread:" + z16 + ", block:" + z17, null);
        b bVar = new b(this, z16, z17);
        if (!z16) {
            bVar.invoke();
            return;
        }
        boolean z18 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j(this.f271216b, "start post release", null);
        this.f271215a.t(bVar);
        if (z17) {
            synchronized (this.f271221g) {
                try {
                    this.f271221g.wait(100L);
                } catch (Exception e16) {
                    m2.n(this.f271216b, e16, "wait release error", new Object[0]);
                }
            }
            m2.j(this.f271216b, "wait release finished cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
        }
    }

    public void i(pm0.c renderer) {
        o.g(renderer, "renderer");
        this.f271217c = renderer;
        renderer.f328726r = new c(this, renderer);
    }

    public void j(wm0.c cameraConfig) {
        o.g(cameraConfig, "cameraConfig");
        int i16 = 0;
        m2.o(this.f271216b, "updateCameraConfig: " + cameraConfig, new Object[0]);
        Point point = new Point(wm0.c.f393523c, wm0.c.f393522b);
        pm0.c cVar = this.f271217c;
        if (cVar != null) {
            cVar.u(point.x, point.y);
        }
        pm0.c cVar2 = this.f271217c;
        if (cVar2 != null) {
            int rotation = wm0.c.f393525e;
            if (rotation == -1) {
                Object systemService = a3.f181960a.getSystemService("window");
                o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
            }
            if (rotation != 0) {
                if (rotation == 1) {
                    i16 = 90;
                } else if (rotation == 2) {
                    i16 = 180;
                } else if (rotation == 3) {
                    i16 = 270;
                }
            }
            int i17 = wm0.c.f393524d - i16;
            int i18 = this.f271220f;
            cVar2.r((i17 + i18) % i18);
        }
        pm0.c cVar3 = this.f271217c;
        if (cVar3 != null) {
            cVar3.m(wm0.c.f393528h);
        }
    }
}
