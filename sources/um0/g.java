package um0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import wk5.n0;

/* loaded from: classes13.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ h l(g gVar, Surface surface, SurfaceTexture surfaceTexture, int i16, int i17, EGLContext eGLContext, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            surfaceTexture = null;
        }
        SurfaceTexture surfaceTexture2 = surfaceTexture;
        int i19 = (i18 & 4) != 0 ? 0 : i16;
        int i26 = (i18 & 8) != 0 ? 0 : i17;
        if ((i18 & 16) != 0) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        return gVar.k(surface, surfaceTexture2, i19, i26, eGLContext);
    }

    public static h m(g gVar, EGLContext eGLContext, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        gVar.getClass();
        m2.j("MicroMsg.GLEnvironmentUtil", "eglSetupWithoutSurface", null);
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, i.f374266g, 0, eGLConfigArr, 0, 1, new int[1], 0);
        gVar.c("eglCreateContext RGB888+recordable ES2", "MicroMsg.GLEnvironmentUtil");
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], eGLContext, new int[]{12440, r4.H("mmkv_gl_key").n("support_egl_context_client_version", 3), 12344}, 0);
        gVar.c("eglCreateContext", "MicroMsg.GLEnvironmentUtil");
        m2.j("MicroMsg.GLEnvironmentUtil", "create eglContext: " + eGLContextEglCreateContext.getNativeHandle() + ", stack:" + new c4(), null);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, eGLContextEglCreateContext);
        gVar.c("eglMakeCurrent", "MicroMsg.GLEnvironmentUtil");
        kotlin.jvm.internal.o.d(eGLDisplayEglGetDisplay);
        return new h(eGLDisplayEglGetDisplay, EGL14.EGL_NO_SURFACE, eGLContextEglCreateContext);
    }

    public final h a(EGLContext eglContext, Object obj, int i16, int i17) {
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        kotlin.jvm.internal.o.g(eglContext, "eglContext");
        m2.j("MicroMsg.GLEnvironmentUtil", "bindContextAndSurface", null);
        if (obj != null && !(obj instanceof SurfaceView) && !(obj instanceof Surface) && !(obj instanceof SurfaceHolder) && !(obj instanceof SurfaceTexture)) {
            throw new IllegalArgumentException("unsupported surface");
        }
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new RuntimeException("eglInitialize failed");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, i.f374265f, 0, eGLConfigArr, 0, 1, new int[1], 0);
        if (eGLConfigArr[0] == null) {
            throw new RuntimeException("chooseConfig failed");
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], eglContext, new int[]{12440, r4.H("mmkv_gl_key").n("support_egl_context_client_version", 3), 12344}, 0);
        if (kotlin.jvm.internal.o.b(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
            throw new RuntimeException("EGL error " + EGL14.eglGetError());
        }
        c("eglCreateContext", "MicroMsg.GLEnvironmentUtil");
        m2.j("MicroMsg.GLEnvironmentUtil", "create eglContext: " + eGLContextEglCreateContext.getNativeHandle() + ", stack:" + new c4(), null);
        int[] iArr2 = (i16 <= 0 || i17 <= 0) ? new int[]{12344} : new int[]{12375, i16, 12374, i17, 12344};
        try {
            eGLSurfaceEglCreateWindowSurface = obj != null ? EGL14.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], obj, iArr2, 0) : EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], iArr2, 0);
        } catch (IllegalArgumentException e16) {
            m2.e("MicroMsg.GLEnvironmentUtil", "eglCreateWindowSurface", e16);
            eGLSurfaceEglCreateWindowSurface = null;
        }
        if (obj != null) {
            c("eglCreateWindowSurface", "MicroMsg.GLEnvironmentUtil");
        } else {
            c("eglCreatePbufferSurface", "MicroMsg.GLEnvironmentUtil");
        }
        if ((eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) && EGL14.eglGetError() == 12299) {
            m2.e("MicroMsg.GLEnvironmentUtil", "makeMyEGLCurrentSurface:returned EGL_BAD_NATIVE_WINDOW.", null);
        }
        if (eGLSurfaceEglCreateWindowSurface != null) {
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
            c("eglMakeCurrent", "MicroMsg.GLEnvironmentUtil");
        }
        kotlin.jvm.internal.o.d(eGLDisplayEglGetDisplay);
        kotlin.jvm.internal.o.d(eGLSurfaceEglCreateWindowSurface);
        return new h(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
    }

    public final void b(lm0.a aVar, lm0.c cVar, int i16, int i17) {
        if (aVar == null) {
            m2.e("MicroMsg.GLEnvironmentUtil", "fbo is null !", null);
            return;
        }
        if (cVar == null) {
            m2.e("MicroMsg.GLEnvironmentUtil", "texture is null", null);
            return;
        }
        GLES20.glBindFramebuffer(36160, aVar.f298738e);
        if (i16 > 0 && i17 > 0) {
            lm0.c.b(cVar, i16, i17, 0, null, 0, 0, 60, null);
        }
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, cVar.f298746e, 0);
        GLES20.glBindTexture(3553, 0);
    }

    public final boolean c(String msg, String tag) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(tag, "tag");
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return false;
        }
        m2.o(tag, msg + ": EGL error: 0x" + Integer.toHexString(iEglGetError), new Object[0]);
        return true;
    }

    public final boolean d(String extension) {
        kotlin.jvm.internal.o.g(extension, "extension");
        String string = n.f374270d.d().getString("gl_extension_support_list", "");
        return n0.y(string != null ? string : "", extension, false);
    }

    public final void e(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            m2.o("MicroMsg.GLEnvironmentUtil", str + ": GL error: 0x" + Integer.toHexString(iGlGetError), new Object[0]);
        }
    }

    public final void f() {
        GLES20.glClear(16640);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final int g(int i16, int i17) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexImage2D(3553, 0, 32856, i16, i17, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }

    public final h h(EGLContext mEGLContext, EGLDisplay mEGLDisplay, Object obj) {
        kotlin.jvm.internal.o.g(mEGLContext, "mEGLContext");
        kotlin.jvm.internal.o.g(mEGLDisplay, "mEGLDisplay");
        m2.j("MicroMsg.GLEnvironmentUtil", "eglBind Surface", null);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(mEGLDisplay, i.f374265f, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(mEGLDisplay, eGLConfigArr[0], obj, new int[]{12344}, 0);
        c("eglCreateWindowSurface", "MicroMsg.GLEnvironmentUtil");
        EGL14.eglMakeCurrent(mEGLDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, mEGLContext);
        c("eglMakeCurrent", "MicroMsg.GLEnvironmentUtil");
        return new h(mEGLDisplay, eGLSurfaceEglCreateWindowSurface, mEGLContext);
    }

    public final EGLSurface i(EGLDisplay mEGLDisplay, Object obj) {
        kotlin.jvm.internal.o.g(mEGLDisplay, "mEGLDisplay");
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(mEGLDisplay, i.f374265f, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(mEGLDisplay, eGLConfigArr[0], obj, new int[]{12344}, 0);
        kotlin.jvm.internal.o.f(eGLSurfaceEglCreateWindowSurface, "eglCreateWindowSurface(...)");
        return eGLSurfaceEglCreateWindowSurface;
    }

    public final h j(int i16, int i17, EGLContext eGLContext) {
        m2.j("MicroMsg.GLEnvironmentUtil", "eglSetupByPbufferSurface, width:" + i16 + ", height:" + i17, null);
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, i.f374265f, 0, eGLConfigArr, 0, 1, new int[1], 0);
        c("eglCreateContext RGB888+recordable ES2", "MicroMsg.GLEnvironmentUtil");
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], eGLContext, new int[]{12440, r4.H("mmkv_gl_key").n("support_egl_context_client_version", 3), 12344}, 0);
        c("eglCreateContext", "MicroMsg.GLEnvironmentUtil");
        m2.j("MicroMsg.GLEnvironmentUtil", "create eglContext: " + eGLContextEglCreateContext.getNativeHandle() + ", stack:" + new c4(), null);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], (i16 <= 0 || i17 <= 0) ? new int[]{12344} : new int[]{12375, i16, 12374, i17, 12344}, 0);
        c("eglCreatePbufferSurface", "MicroMsg.GLEnvironmentUtil");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
            c("eglMakeCurrent", "MicroMsg.GLEnvironmentUtil");
        }
        kotlin.jvm.internal.o.d(eGLDisplayEglGetDisplay);
        return new h(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
    }

    public final h k(Surface surface, SurfaceTexture surfaceTexture, int i16, int i17, EGLContext eGLContext) {
        EGLConfig[] eGLConfigArr;
        char c16;
        int i18;
        EGLDisplay eGLDisplay;
        String str = "MicroMsg.GLEnvironmentUtil";
        m2.j("MicroMsg.GLEnvironmentUtil", "eglSetupBySurface, surface:" + surface + ", surfaceTexture:" + surfaceTexture + ", width:" + i16 + ", height:" + i17, null);
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr2 = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (surface == null && surfaceTexture == null) {
            eGLConfigArr = eGLConfigArr2;
            c16 = 1;
            i18 = 2;
            eGLDisplay = eGLDisplayEglGetDisplay;
            EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, i.f374265f, 0, eGLConfigArr2, 0, 1, iArr2, 0);
        } else {
            eGLConfigArr = eGLConfigArr2;
            c16 = 1;
            i18 = 2;
            eGLDisplay = eGLDisplayEglGetDisplay;
            EGL14.eglChooseConfig(eGLDisplay, i.f374265f, 0, eGLConfigArr, 0, 1, iArr2, 0);
        }
        c("eglCreateContext RGB888+recordable ES2", "MicroMsg.GLEnvironmentUtil");
        int iN = r4.H("mmkv_gl_key").n("support_egl_context_client_version", 3);
        int[] iArr3 = {12440, iN, 12344};
        EGLDisplay eGLDisplay2 = eGLDisplay;
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay2, eGLConfigArr[0], eGLContext, iArr3, 0);
        c("eglCreateContext", "MicroMsg.GLEnvironmentUtil");
        m2.j("MicroMsg.GLEnvironmentUtil", "create eglContext: " + eGLContextEglCreateContext.getNativeHandle() + ", stack:" + new c4(), null);
        if (kotlin.jvm.internal.o.b(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
            m2.e("MicroMsg.GLEnvironmentUtil", "create " + iN + " EGL context failed", null);
            if (iN == 3) {
                m2.j("MicroMsg.GLEnvironmentUtil", "retry create EGL 2.0 context", null);
                iArr3[c16] = i18;
                eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay2, eGLConfigArr[0], eGLContext, iArr3, 0);
                c("eglCreateContext fallback", "MicroMsg.GLEnvironmentUtil");
                str = "MicroMsg.GLEnvironmentUtil";
                m2.j(str, "create eglContext: " + eGLContextEglCreateContext.getNativeHandle() + ", stack:" + new c4(), null);
            }
        }
        if (!kotlin.jvm.internal.o.b(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
            ql3.f.INSTANCE.t(985L, 189L, 1L);
        }
        int[] iArr4 = (i16 <= 0 || i17 <= 0) ? new int[]{12344} : new int[]{12375, i16, 12374, i17, 12344};
        EGLSurface eGLSurfaceEglCreateWindowSurface = surface != null ? EGL14.eglCreateWindowSurface(eGLDisplay2, eGLConfigArr[0], surface, iArr4, 0) : surfaceTexture != null ? EGL14.eglCreateWindowSurface(eGLDisplay2, eGLConfigArr[0], surfaceTexture, iArr4, 0) : EGL14.eglCreatePbufferSurface(eGLDisplay2, eGLConfigArr[0], iArr4, 0);
        if (surface != null) {
            c("eglCreateWindowSurface", str);
        } else {
            c("eglCreatePbufferSurface", str);
        }
        if (eGLSurfaceEglCreateWindowSurface != null) {
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
            c("eglMakeCurrent", str);
        }
        kotlin.jvm.internal.o.d(eGLDisplay2);
        h hVar = new h(eGLDisplay2, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
        hVar.f374259d = eGLContext;
        return hVar;
    }

    public final void n(h hVar, EGLSurface backupSurface) {
        kotlin.jvm.internal.o.g(backupSurface, "backupSurface");
        if (hVar != null) {
            m2.j("MicroMsg.GLEnvironmentUtil", "eglUnbindSurface", null);
            EGL14.eglDestroySurface(hVar.f374256a, hVar.f374257b);
            EGL14.eglMakeCurrent(hVar.f374256a, backupSurface, backupSurface, hVar.f374258c);
        }
    }

    public final int o() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i16 = iArr[0];
        if (i16 != 0) {
            return i16;
        }
        m2.e("MicroMsg.GLEnvironmentUtil", "gen frame buffer error", null);
        return 0;
    }

    public final int p() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindTexture(3553, 0);
        e("genTexture");
        return iArr[0];
    }

    public final int q(String shaderSource, int i16) {
        kotlin.jvm.internal.o.g(shaderSource, "shaderSource");
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, shaderSource);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        m2.e("MicroMsg.GLEnvironmentUtil", "loadShader error, infoLog: " + GLES20.glGetShaderInfoLog(iGlCreateShader), null);
        return 0;
    }

    public final int r(String vertexShaderSource, String fragmentShaderSource) {
        kotlin.jvm.internal.o.g(vertexShaderSource, "vertexShaderSource");
        kotlin.jvm.internal.o.g(fragmentShaderSource, "fragmentShaderSource");
        int[] iArr = new int[1];
        int iQ = q(vertexShaderSource, 35633);
        if (iQ == 0) {
            m2.e("MicroMsg.GLEnvironmentUtil", "load vertex shader failed", null);
            return 0;
        }
        int iQ2 = q(fragmentShaderSource, 35632);
        if (iQ2 == 0) {
            m2.e("MicroMsg.GLEnvironmentUtil", "load fragment shader failed", null);
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iQ);
        GLES20.glAttachShader(iGlCreateProgram, iQ2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            m2.e("MicroMsg.GLEnvironmentUtil", "link program failed", null);
            return 0;
        }
        GLES20.glDeleteShader(iQ);
        GLES20.glDeleteShader(iQ2);
        return iGlCreateProgram;
    }

    public final void s(h hVar) {
        if (hVar == null) {
            return;
        }
        if (hVar.f374257b != EGL14.EGL_NO_DISPLAY) {
            EGLDisplay eGLDisplay = hVar.f374256a;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(hVar.f374256a, hVar.f374257b);
            StringBuilder sb6 = new StringBuilder("destroy eglContext: ");
            sb6.append(hVar.f374258c.getNativeHandle());
            sb6.append(", stack:");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.j("MicroMsg.GLEnvironmentUtil", sb6.toString(), null);
            EGL14.eglDestroyContext(hVar.f374256a, hVar.f374258c);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(hVar.f374256a);
        }
        EGLDisplay EGL_NO_DISPLAY = EGL14.EGL_NO_DISPLAY;
        kotlin.jvm.internal.o.f(EGL_NO_DISPLAY, "EGL_NO_DISPLAY");
        hVar.f374256a = EGL_NO_DISPLAY;
        EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
        kotlin.jvm.internal.o.f(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
        hVar.f374258c = EGL_NO_CONTEXT;
        hVar.f374257b = EGL14.EGL_NO_SURFACE;
    }

    public final Bitmap t(int i16, int i17, int i18) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i16, 0);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i17 * i18 * 4);
        GLES20.glReadPixels(0, 0, i17, i18, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferAllocate);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/media/util/GLEnvironmentUtil$Companion", "saveTexture", "(III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/media/util/GLEnvironmentUtil$Companion", "saveTexture", "(III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocate);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        return bitmapCreateBitmap;
    }

    public final void u(float[] textureCoords, int i16, int i17) {
        kotlin.jvm.internal.o.g(textureCoords, "textureCoords");
        float f16 = textureCoords[i16];
        textureCoords[i16] = textureCoords[i17];
        textureCoords[i17] = f16;
    }

    public final boolean v(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        if (eGLDisplay == null || eGLSurface == null) {
            return false;
        }
        boolean zEglSwapBuffers = EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        c("eglSwapBuffers", "MicroMsg.GLEnvironmentUtil");
        return zEglSwapBuffers;
    }
}
