package com.tencent.matrix.openglleak.hook;

import android.opengl.EGL14;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import th.a;
import th.b;
import th.c;
import th.d;
import vh.e;
import vh.h;
import vi.j;
import wh.f;

/* loaded from: classes11.dex */
public class OpenGLHook {
    private static final String TAG = "MicroMsg.OpenGLHook";
    private static final OpenGLHook mInstance;
    private byte _hellAccFlag_;
    private a mBindListener;
    private b mErrorListener;
    private c mMemoryListener;
    private d mResourceListener;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("matrix-opengl-leak");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/matrix/openglleak/hook/OpenGLHook", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/matrix/openglleak/hook/OpenGLHook", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        mInstance = new OpenGLHook();
    }

    private OpenGLHook() {
    }

    public static native String dumpBriefNativeStack(long j16);

    public static native String dumpNativeStack(long j16);

    public static OpenGLHook getInstance() {
        return mInstance;
    }

    public static int getThrowable() {
        Map map = f.f391950a;
        Throwable th6 = new Throwable();
        int iHashCode = th6.hashCode();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f.f391950a;
        concurrentHashMap.get(Integer.valueOf(iHashCode));
        concurrentHashMap.put(Integer.valueOf(iHashCode), th6);
        return iHashCode;
    }

    public static native boolean hookEgl();

    private static native boolean hookGlBindBuffer(int i16);

    private static native boolean hookGlBindFramebuffer(int i16);

    private static native boolean hookGlBindRenderbuffer(int i16);

    private static native boolean hookGlBindTexture(int i16);

    private static native boolean hookGlBufferData(int i16);

    private static native boolean hookGlDeleteBuffers(int i16);

    private static native boolean hookGlDeleteFramebuffers(int i16);

    private static native boolean hookGlDeleteRenderbuffers(int i16);

    private static native boolean hookGlDeleteTextures(int i16);

    private static native boolean hookGlGenBuffers(int i16);

    private static native boolean hookGlGenFramebuffers(int i16);

    private static native boolean hookGlGenRenderbuffers(int i16);

    private static native boolean hookGlGenTextures(int i16);

    private static native boolean hookGlGetError(int i16);

    private static native boolean hookGlRenderbufferStorage(int i16);

    private static native boolean hookGlTexImage2D(int i16);

    private static native boolean hookGlTexImage3D(int i16);

    public static native boolean isEglContextAlive(long j16);

    public static native boolean isEglSurfaceAlive(long j16);

    public static void onEglContextCreate(String str, int i16, long j16, long j17, long j18, long j19, String str2) {
        AtomicInteger atomicInteger = new AtomicInteger(1);
        e eVar = new e(vh.d.EGL_CONTEXT, -1, str, j17, j19, 0L, 0L, f.a(i16), j16, wh.b.b(str2), atomicInteger);
        h hVar = h.f381634e;
        hVar.d(eVar);
        Long lValueOf = Long.valueOf(j18);
        Long lValueOf2 = Long.valueOf(j17);
        synchronized (hVar.f381638d) {
            ((ArrayList) hVar.f381638d).add(lValueOf2);
        }
        j.c("Matrix.ResRecordManager", "shareContext: %s, newContext: %s", lValueOf, lValueOf2);
        getInstance().getClass();
    }

    public static void onEglContextDestroy(String str, long j16, long j17, int i16) {
        e eVar = new e(vh.d.EGL_CONTEXT, -1, str, j16, j17);
        if (i16 == 0) {
            j.b(TAG, "eglContextDestroy failed: thread=%s, context=%s, ret=%s, errno=%s", str, Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(EGL14.eglGetError()));
            return;
        }
        h hVar = h.f381634e;
        hVar.a(eVar);
        Long lValueOf = Long.valueOf(j16);
        synchronized (hVar.f381638d) {
            ((ArrayList) hVar.f381638d).remove(lValueOf);
        }
        j.c("Matrix.ResRecordManager", "destroyContext: %s", lValueOf);
        getInstance().getClass();
    }

    public static void onGetError(int i16) {
        getInstance().getClass();
    }

    public static void onGlBindBuffer(int i16, int i17, long j16, long j17) {
        vh.d dVar = vh.d.BUFFER;
        uh.a.f372939a.b(dVar, i16, j16, i17 != 0 ? h.f381634e.c(dVar, j16, j17, i17) : null);
        getInstance().getClass();
    }

    public static void onGlBindFramebuffer(int i16, int i17, long j16, long j17) {
        vh.d dVar = vh.d.FRAME_BUFFERS;
        uh.a.f372939a.b(dVar, i16, j16, i17 != 0 ? h.f381634e.c(dVar, j16, j17, i17) : null);
        getInstance().getClass();
    }

    public static void onGlBindRenderbuffer(int i16, int i17, long j16, long j17) {
        vh.d dVar = vh.d.RENDER_BUFFERS;
        uh.a.f372939a.b(dVar, i16, j16, i17 != 0 ? h.f381634e.c(dVar, j16, j17, i17) : null);
        getInstance().getClass();
    }

    public static void onGlBindTexture(int i16, int i17, long j16, long j17) {
        vh.d dVar = vh.d.TEXTURE;
        uh.a.f372939a.b(dVar, i16, j16, i17 != 0 ? h.f381634e.c(dVar, j16, j17, i17) : null);
        getInstance().getClass();
    }

    public static void onGlBufferData(int i16, int i17, long j16, int i18, long j17, long j18, long j19) {
        uh.a aVar = uh.a.f372939a;
        vh.d dVar = vh.d.BUFFER;
        e eVarA = aVar.a(dVar, j18, i16);
        if (eVarA == null) {
            j.b(TAG, "onGlBufferData: getCurrentResourceIdByTarget result == null, maybe didn't call glBindBuffer()", new Object[0]);
            return;
        }
        if (i16 == 35052) {
            j16 *= 2;
        }
        wh.e eVarA2 = f.a(i18);
        vh.b bVar = eVarA.f381627f;
        if (bVar == null) {
            bVar = new vh.b(dVar);
        }
        bVar.f381599a = i16;
        bVar.f381605g = i17;
        bVar.f381603e = eVarA.f381623b;
        bVar.f381604f = eVarA.f381628g;
        bVar.f381609k = j16;
        wh.e eVar = bVar.f381606h;
        if (eVar != null) {
            eVar.a();
        }
        long j26 = bVar.f381607i;
        if (j26 != 0) {
            releaseNative(j26);
        }
        bVar.f381606h = eVarA2;
        bVar.f381607i = j17;
        if (eVarA.f381627f != bVar) {
            eVarA.f381627f = bVar;
        }
        getInstance().getClass();
    }

    public static void onGlDeleteBuffers(int[] iArr, String str, long j16, long j17) {
        if (iArr.length > 0) {
            for (int i16 : iArr) {
                h.f381634e.a(new e(vh.d.BUFFER, i16, str, j16, j17));
                getInstance().getClass();
            }
        }
    }

    public static void onGlDeleteFramebuffers(int[] iArr, String str, long j16, long j17) {
        if (iArr.length > 0) {
            for (int i16 : iArr) {
                h.f381634e.a(new e(vh.d.FRAME_BUFFERS, i16, str, j16, j17));
                getInstance().getClass();
            }
        }
    }

    public static void onGlDeleteRenderbuffers(int[] iArr, String str, long j16, long j17) {
        for (int i16 : iArr) {
            h.f381634e.a(new e(vh.d.RENDER_BUFFERS, i16, str, j16, j17));
            getInstance().getClass();
        }
    }

    public static void onGlDeleteTextures(int[] iArr, String str, long j16, long j17) {
        if (iArr.length > 0) {
            for (int i16 : iArr) {
                h.f381634e.a(new e(vh.d.TEXTURE, i16, str, j16, j17));
                getInstance().getClass();
            }
        }
    }

    public static void onGlGenBuffers(int[] iArr, String str, int i16, long j16, long j17, long j18, long j19, long j26, String str2) {
        int[] iArr2 = iArr;
        if (iArr2.length > 0) {
            AtomicInteger atomicInteger = new AtomicInteger(iArr2.length);
            wh.e eVarA = f.a(i16);
            int i17 = 0;
            for (int length = iArr2.length; i17 < length; length = length) {
                h.f381634e.d(new e(vh.d.BUFFER, iArr2[i17], str, j17, j18, j19, j26, eVarA, j16, wh.b.b(str2), atomicInteger));
                getInstance().getClass();
                i17++;
                iArr2 = iArr;
            }
        }
    }

    public static void onGlGenFramebuffers(int[] iArr, String str, int i16, long j16, long j17, long j18, long j19, long j26, String str2) {
        int[] iArr2 = iArr;
        if (iArr2.length > 0) {
            AtomicInteger atomicInteger = new AtomicInteger(iArr2.length);
            wh.e eVarA = f.a(i16);
            int i17 = 0;
            for (int length = iArr2.length; i17 < length; length = length) {
                h.f381634e.d(new e(vh.d.FRAME_BUFFERS, iArr2[i17], str, j17, j18, j19, j26, eVarA, j16, wh.b.b(str2), atomicInteger));
                getInstance().getClass();
                i17++;
                iArr2 = iArr;
            }
        }
    }

    public static void onGlGenRenderbuffers(int[] iArr, String str, int i16, long j16, long j17, long j18, long j19, long j26, String str2) {
        int[] iArr2 = iArr;
        if (iArr2.length > 0) {
            AtomicInteger atomicInteger = new AtomicInteger(iArr2.length);
            wh.e eVarA = f.a(i16);
            int i17 = 0;
            for (int length = iArr2.length; i17 < length; length = length) {
                h.f381634e.d(new e(vh.d.RENDER_BUFFERS, iArr2[i17], str, j17, j18, j19, j26, eVarA, j16, wh.b.b(str2), atomicInteger));
                getInstance().getClass();
                i17++;
                iArr2 = iArr;
            }
        }
    }

    public static void onGlGenTextures(int[] iArr, String str, int i16, long j16, long j17, long j18, long j19, long j26, String str2) {
        int[] iArr2 = iArr;
        if (iArr2.length > 0) {
            AtomicInteger atomicInteger = new AtomicInteger(iArr2.length);
            wh.e eVarA = f.a(i16);
            int i17 = 0;
            for (int length = iArr2.length; i17 < length; length = length) {
                h.f381634e.d(new e(vh.d.TEXTURE, iArr2[i17], str, j17, j18, j19, j26, eVarA, j16, wh.b.b(str2), atomicInteger));
                getInstance().getClass();
                i17++;
                iArr2 = iArr;
            }
        }
    }

    public static void onGlRenderbufferStorage(int i16, int i17, int i18, int i19, long j16, int i26, long j17, long j18, long j19) {
        uh.a aVar = uh.a.f372939a;
        vh.d dVar = vh.d.RENDER_BUFFERS;
        e eVarA = aVar.a(dVar, j18, i16);
        if (eVarA == null) {
            j.b(TAG, "onGlRenderbufferStorage: getCurrentResourceIdByTarget result == null, maybe didn't call glBindRenderbuffer()", new Object[0]);
            return;
        }
        wh.e eVarA2 = f.a(i26);
        vh.b bVar = eVarA.f381627f;
        if (bVar == null) {
            bVar = new vh.b(dVar);
        }
        bVar.f381599a = i16;
        bVar.f381601c = i18;
        bVar.f381602d = i19;
        bVar.f381600b = i17;
        bVar.f381603e = eVarA.f381623b;
        bVar.f381604f = eVarA.f381628g;
        bVar.f381609k = j16;
        wh.e eVar = bVar.f381606h;
        if (eVar != null) {
            eVar.a();
        }
        long j26 = bVar.f381607i;
        if (j26 != 0) {
            releaseNative(j26);
        }
        bVar.f381606h = eVarA2;
        bVar.f381607i = j17;
        if (eVarA.f381627f != bVar) {
            eVarA.f381627f = bVar;
        }
        getInstance().getClass();
    }

    public static void onGlTexImage2D(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, long j16, int i36, long j17, long j18, long j19) {
        uh.a aVar = uh.a.f372939a;
        vh.d dVar = vh.d.TEXTURE;
        e eVarA = aVar.a(dVar, j18, i16);
        if (eVarA == null) {
            j.b(TAG, "onGlTexImage2D: getCurrentResourceIdByTarget openGLID == null, maybe didn't call glBindTextures()", new Object[0]);
            return;
        }
        wh.e eVarA2 = f.a(i36);
        vh.b bVar = eVarA.f381627f;
        if (bVar == null) {
            bVar = new vh.b(dVar);
        }
        vh.b bVar2 = bVar;
        bVar2.c(i16, i17, i18, i19, i26, 0, i27, i28, i29, eVarA.f381623b, eVarA.f381628g, j16, eVarA2, j17);
        if (eVarA.f381627f != bVar2) {
            eVarA.f381627f = bVar2;
        }
        getInstance().getClass();
    }

    public static void onGlTexImage3D(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, long j16, int i37, long j17, long j18, long j19) {
        uh.a aVar = uh.a.f372939a;
        vh.d dVar = vh.d.TEXTURE;
        e eVarA = aVar.a(dVar, j18, i16);
        if (eVarA == null) {
            j.b(TAG, "onGlTexImage3D: getCurrentResourceIdByTarget result == null, maybe didn't call glBindTextures()", new Object[0]);
            return;
        }
        wh.e eVarA2 = f.a(i37);
        vh.b bVar = eVarA.f381627f;
        if (bVar == null) {
            bVar = new vh.b(dVar);
        }
        vh.b bVar2 = bVar;
        bVar2.c(i16, i17, i18, i19, i26, i27, i28, i29, i36, eVarA.f381623b, eVarA.f381628g, j16, eVarA2, j17);
        if (eVarA.f381627f != bVar2) {
            eVarA.f381627f = bVar2;
        }
        getInstance().getClass();
    }

    public static native void releaseNative(long j16);

    public native int getResidualQueueSize();

    public boolean hook(String str, int i16) {
        str.getClass();
        switch (str) {
            case "glDeleteBuffers":
                return hookGlDeleteBuffers(i16);
            case "glBindRenderbuffer":
                return hookGlBindRenderbuffer(i16);
            case "glDeleteTextures":
                return hookGlDeleteTextures(i16);
            case "glBufferData":
                return hookGlBufferData(i16);
            case "glGenRenderbuffers":
                return hookGlGenRenderbuffers(i16);
            case "glTexImage2D":
                return hookGlTexImage2D(i16);
            case "glTexImage3D":
                return hookGlTexImage3D(i16);
            case "glBindTexture":
                return hookGlBindTexture(i16);
            case "glDeleteFramebuffers":
                return hookGlDeleteFramebuffers(i16);
            case "glRenderbufferStorage":
                return hookGlRenderbufferStorage(i16);
            case "glGenBuffers":
                return hookGlGenBuffers(i16);
            case "glGenFramebuffers":
                return hookGlGenFramebuffers(i16);
            case "glGetError":
                return hookGlGetError(i16);
            case "glBindFramebuffer":
                return hookGlBindFramebuffer(i16);
            case "glGenTextures":
                return hookGlGenTextures(i16);
            case "glDeleteRenderbuffers":
                return hookGlDeleteRenderbuffers(i16);
            case "glBindBuffer":
                return hookGlBindBuffer(i16);
            default:
                return false;
        }
    }

    public native boolean init();

    public void setBindListener(a aVar) {
    }

    public void setErrorListener(b bVar) {
    }

    public native void setJavaStackDump(boolean z16);

    public void setMemoryListener(c cVar) {
    }

    public native void setNativeStackDump(boolean z16);

    public void setResourceListener(d dVar) {
    }

    public native void updateCurrActivity(String str);
}
