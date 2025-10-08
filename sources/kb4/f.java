package kb4;

import android.opengl.EGL14;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import um0.h;
import um0.i;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f f288271d = new f();

    @Override // java.lang.Runnable
    public final void run() {
        h hVarM = um0.g.m(i.f374260a, null, 1, null);
        if (o.b(hVarM.f374258c, EGL14.EGL_NO_CONTEXT)) {
            m2.e("MicroMsg.LocalEffectManager", "tryCreateX3DGlobalContext, create EGLContext failed", null);
            return;
        }
        g.f288272a.i();
        if (!o.b(hVarM.f374257b, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(hVarM.f374256a, hVarM.f374257b);
        }
        EGL14.eglDestroyContext(hVarM.f374256a, hVarM.f374258c);
    }
}
