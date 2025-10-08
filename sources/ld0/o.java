package ld0;

import android.opengl.EGL14;
import io.flutter.Log;
import org.webrtc.EglBase;

/* loaded from: classes13.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f297536a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f297537b = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    public static boolean a(o oVar, String str, String str2, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = "PreRenderGLUtil";
        }
        oVar.getClass();
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return false;
        }
        Log.i(str2, str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
        return true;
    }
}
