package com.tencent.mm.plugin.api.recordView;

import android.graphics.SurfaceTexture;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes13.dex */
public class f extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public final SurfaceTexture f70396d;

    /* renamed from: e, reason: collision with root package name */
    public final g f70397e;

    /* renamed from: f, reason: collision with root package name */
    public EGL10 f70398f;

    /* renamed from: g, reason: collision with root package name */
    public EGLDisplay f70399g = EGL10.EGL_NO_DISPLAY;

    /* renamed from: h, reason: collision with root package name */
    public EGLContext f70400h = EGL10.EGL_NO_CONTEXT;

    /* renamed from: i, reason: collision with root package name */
    public EGLSurface f70401i = EGL10.EGL_NO_SURFACE;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f70402m;

    public f(SurfaceTexture surfaceTexture, g gVar) {
        this.f70396d = surfaceTexture;
        this.f70397e = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.api.recordView.f.run():void");
    }
}
