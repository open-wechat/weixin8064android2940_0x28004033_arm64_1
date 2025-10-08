package com.tencent.mm.plugin.api.recordView;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EGLContext f70417d;

    /* renamed from: e */
    public final /* synthetic */ m f70418e;

    public j(m mVar, EGLContext eGLContext) {
        this.f70418e = mVar;
        this.f70417d = eGLContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f70418e;
        int i16 = mVar.f70427e;
        int i17 = mVar.f70428f;
        mVar.getClass();
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        mVar.f70434l = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            mVar.f70434l = null;
            throw new RuntimeException("eglInitialize failed");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(mVar.f70434l, mVar.f70433k, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLConfig == null) {
            throw new RuntimeException("chooseConfig failed");
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(mVar.f70434l, eGLConfig, this.f70417d, new int[]{12440, 2, 12344}, 0);
        mVar.f70436n = eGLContextEglCreateContext;
        if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
            throw new RuntimeException("EGL error " + EGL14.eglGetError());
        }
        mVar.a("eglCreateContext");
        int[] iArr2 = {12375, i16, 12374, i17, 12344};
        mVar.f70435m = null;
        try {
            mVar.f70435m = EGL14.eglCreatePbufferSurface(mVar.f70434l, eGLConfigArr[0], iArr2, 0);
        } catch (IllegalArgumentException e16) {
            m2.e("MicroMsg.YUVDateRenderToRBGBufferThread", "eglCreateWindowSurface", e16);
        }
        mVar.a("eglCreatePbufferSurface");
        EGLSurface eGLSurface = mVar.f70435m;
        if ((eGLSurface == null || eGLSurface == EGL14.EGL_NO_SURFACE) && EGL14.eglGetError() == 12299) {
            m2.e("MicroMsg.YUVDateRenderToRBGBufferThread", "makeMyEGLCurrentSurface:returned EGL_BAD_NATIVE_WINDOW.", null);
        }
        EGLDisplay eGLDisplay = mVar.f70434l;
        EGLSurface eGLSurface2 = mVar.f70435m;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, mVar.f70436n)) {
            m2.s("MicroMsg.YUVDateRenderToRBGBufferThread", "eglMakeCurrent:" + EGL14.eglGetError(), null);
        }
        int i18 = mVar.f70427e;
        int i19 = mVar.f70428f;
        int i26 = mVar.f70430h;
        int i27 = mVar.f70431i;
        mVar.getClass();
        o oVar = new o(i18, i19, i26, i27);
        mVar.f70425c = oVar;
        oVar.onSurfaceCreated(null, null);
        mVar.f70425c.onSurfaceChanged(null, i26, i27);
        n nVar = mVar.f70426d;
        if (nVar != null) {
            o oVar2 = mVar.f70425c;
            ByteBuffer byteBuffer = ((wh3.h) nVar).f392095b;
            kotlin.jvm.internal.o.d(byteBuffer);
            oVar2.f70461w = byteBuffer;
        }
    }
}
