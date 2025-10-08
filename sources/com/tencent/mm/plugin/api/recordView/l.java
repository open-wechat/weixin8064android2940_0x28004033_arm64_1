package com.tencent.mm.plugin.api.recordView;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f70422d;

    public l(m mVar) {
        this.f70422d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        EGLDisplay eGLDisplay;
        m mVar = this.f70422d;
        o oVar = mVar.f70425c;
        int i16 = oVar.f70459u;
        if (i16 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i16}, 0);
        }
        int i17 = oVar.f70460v;
        if (i17 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i17}, 0);
        }
        EGLDisplay eGLDisplay2 = mVar.f70434l;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGLSurface eGLSurface2 = mVar.f70435m;
        if (eGLSurface2 != null && mVar.f70436n != null && (eGLDisplay = mVar.f70434l) != null) {
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface2);
            EGL14.eglDestroyContext(mVar.f70434l, mVar.f70436n);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(mVar.f70434l);
            mVar.f70436n = null;
            mVar.f70434l = null;
            mVar.f70435m = null;
        }
        mVar.f70424b.removeCallbacksAndMessages(null);
        mVar.f70423a.quitSafely();
    }
}
