package com.tencent.maas.internal;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes11.dex */
class EGLUtils {
    public static Object getCurrentEGLContext() {
        return ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
    }
}
