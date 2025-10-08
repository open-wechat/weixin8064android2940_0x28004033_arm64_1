package hv1;

import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.q3;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f265271a;

    /* renamed from: b, reason: collision with root package name */
    public final ou4.j f265272b;

    /* renamed from: c, reason: collision with root package name */
    public final EGL10 f265273c;

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f265274d;

    /* renamed from: e, reason: collision with root package name */
    public EGLContext f265275e;

    /* renamed from: f, reason: collision with root package name */
    public EGLSurface f265276f;

    /* renamed from: g, reason: collision with root package name */
    public EGLConfig f265277g;

    /* renamed from: h, reason: collision with root package name */
    public GL10 f265278h;

    /* renamed from: i, reason: collision with root package name */
    public k f265279i;

    /* renamed from: j, reason: collision with root package name */
    public Surface f265280j;

    /* renamed from: k, reason: collision with root package name */
    public final q3 f265281k;

    /* renamed from: l, reason: collision with root package name */
    public final HandlerThread f265282l;

    /* renamed from: m, reason: collision with root package name */
    public di5.a f265283m;

    public j(int i16, int i17, boolean z16, ou4.j jVar) {
        this.f265271a = z16;
        this.f265272b = jVar;
        EGL egl = EGLContext.getEGL();
        kotlin.jvm.internal.o.e(egl, "null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
        this.f265273c = (EGL10) egl;
        this.f265274d = EGL10.EGL_NO_DISPLAY;
        this.f265275e = EGL10.EGL_NO_CONTEXT;
        this.f265276f = EGL10.EGL_NO_SURFACE;
        int i18 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("EmojiCaptureMixEGLPixelBuffer_GLThread", 5);
        this.f265282l = handlerThreadA;
        handlerThreadA.start();
        q3 q3Var = new q3(handlerThreadA.getLooper());
        this.f265281k = q3Var;
        q3Var.post(new d(this));
    }
}
