package com.tencent.mapsdk.internal;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.map.lib.models.AccessibleTouchItem;
import com.tencent.mapsdk.internal.ua;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class ud extends ua implements bu, on, oy, ua.m {

    /* renamed from: j, reason: collision with root package name */
    private final tr f33816j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f33817k;

    /* renamed from: l, reason: collision with root package name */
    private Object f33818l;

    /* renamed from: m, reason: collision with root package name */
    private bd f33819m;

    /* renamed from: n, reason: collision with root package name */
    private int f33820n;

    /* renamed from: o, reason: collision with root package name */
    private int f33821o;

    public ud(bd bdVar) {
        super(bdVar.getContext());
        this.f33819m = bdVar;
        this.f33818l = bdVar.l();
        this.f33740g = bdVar.r();
        tr trVar = (tr) bdVar.d();
        this.f33816j = trVar;
        this.f33741h = trVar.f30456f;
        setEGLContextClientVersion(2);
        setPreserveEGLContextOnPause(true);
        setEGLConfigChooser(new ua.b(8, 16, 8));
        setEGLContextFactory(new AnonymousClass1());
        if (this.f33818l != null) {
            setEGLWindowSurfaceFactory(new AnonymousClass2());
        }
        a(this, this.f33819m.p());
        setRenderMode(0);
        setPreserveEGLContextOnPause(true);
        this.f33817k = true;
        setContentDescription(AccessibleTouchItem.MAP_DEFAULT_CONTENT_DESCRIPTION);
    }

    private void h() {
        setEGLContextClientVersion(2);
        setPreserveEGLContextOnPause(true);
        setEGLConfigChooser(new ua.b(8, 16, 8));
        setEGLContextFactory(new AnonymousClass1());
        if (this.f33818l != null) {
            setEGLWindowSurfaceFactory(new AnonymousClass2());
        }
    }

    private static boolean k(ua uaVar) {
        uaVar.setPreserveEGLContextOnPause(true);
        return true;
    }

    @Override // com.tencent.mapsdk.internal.ua.m
    public final void ae() {
        tr trVar = this.f33816j;
        if (trVar != null) {
            trVar.ae();
        }
    }

    @Override // com.tencent.mapsdk.internal.ua, com.tencent.mapsdk.internal.bu
    public final void c() {
        super.c();
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void d() {
        if (getVisibility() == 0) {
            this.f33742i.c();
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        tr trVar = this.f33816j;
        if (trVar == null || !trVar.a(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final boolean e() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.on
    public final void f() {
        setEGLContextClientVersion(2);
        setPreserveEGLContextOnPause(true);
        setEGLConfigChooser(new ua.b(8, 16, 8));
        setEGLContextFactory(new AnonymousClass1());
        if (this.f33818l != null) {
            setEGLWindowSurfaceFactory(new AnonymousClass2());
        }
        a(this, this.f33819m.p());
        setRenderMode(0);
        setPreserveEGLContextOnPause(true);
        this.f33817k = true;
    }

    @Override // com.tencent.mapsdk.internal.oy
    public final int getEGLContextHash() {
        tr trVar = this.f33816j;
        if (trVar != null) {
            return trVar.getEGLContextHash();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final int getMapHeight() {
        int i16 = this.f33821o;
        return i16 > 0 ? i16 : getHeight();
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final int getMapWidth() {
        int i16 = this.f33820n;
        return i16 > 0 ? i16 : getWidth();
    }

    public final az getVectorMapDelegate() {
        return this.f33816j;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final View getView() {
        return this;
    }

    @Override // android.view.View, com.tencent.mapsdk.internal.bu
    public final void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f33820n = i16;
        this.f33821o = i17;
        tr trVar = this.f33816j;
        if (trVar != null) {
            trVar.e(i16, i17);
        }
    }

    @Override // android.view.View, com.tencent.mapsdk.internal.bu
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void setMapOpaque(boolean z16) {
    }

    @Override // com.tencent.mapsdk.internal.ua.m
    public final void a(GL10 gl10, EGLConfig eGLConfig) {
        tr trVar = this.f33816j;
        if (trVar != null) {
            trVar.a(gl10, eGLConfig);
        }
    }

    @Override // com.tencent.mapsdk.internal.ua, com.tencent.mapsdk.internal.bu
    public final void b() {
        if (this.f33817k) {
            super.b();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ud$2, reason: invalid class name */
    public class AnonymousClass2 implements ua.g {
        public AnonymousClass2() {
        }

        @Override // com.tencent.mapsdk.internal.ua.g
        public final EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            EGLSurface eGLSurfaceEglCreateWindowSurface = null;
            try {
                eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, ud.this.f33818l, null);
            } catch (IllegalArgumentException | OutOfMemoryError unused) {
            }
            if (ud.this.f33816j != null) {
                ud.this.f33816j.F();
            }
            return eGLSurfaceEglCreateWindowSurface;
        }

        @Override // com.tencent.mapsdk.internal.ua.g
        public final void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) throws InterruptedException {
            if (ud.this.f33816j != null) {
                ud.this.f33816j.G();
            }
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ud$1, reason: invalid class name */
    public class AnonymousClass1 implements ua.f {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.ua.f
        public final void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) throws InterruptedException {
            if (ud.this.f33816j != null) {
                ud.this.f33816j.G();
            }
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }

        @Override // com.tencent.mapsdk.internal.ua.f
        public final EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            if (ud.this.f33816j != null) {
                ud.this.f33816j.F();
            }
            return eGLContextEglCreateContext;
        }
    }

    @Override // com.tencent.mapsdk.internal.ua.m
    public final void a(GL10 gl10, int i16, int i17) {
        tr trVar = this.f33816j;
        if (trVar != null) {
            trVar.a(gl10, i16, i17);
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void a(Object obj, int i16, int i17) {
        this.f33820n = i16;
        this.f33821o = i17;
    }

    @Override // com.tencent.mapsdk.internal.ua, com.tencent.mapsdk.internal.bu
    public final void a() {
        if (this.f33817k) {
            super.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.ua.m
    public final boolean a(GL10 gl10) {
        tr trVar = this.f33816j;
        if (trVar == null) {
            return false;
        }
        return trVar.a(gl10);
    }
}
