package m95;

import android.opengl.EGL14;
import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.webrtc.EglBase;

/* loaded from: classes13.dex */
public final class b implements e {

    /* renamed from: a */
    public final int[] f303662a = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    public static boolean a(b bVar, String str, String str2, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = "MicroMsg.GLEnvOp";
        }
        bVar.getClass();
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return false;
        }
        m2.o(str2, str + ": EGL error: 0x" + Integer.toHexString(iEglGetError), new Object[0]);
        return true;
    }

    public final void b(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            m2.o("MicroMsg.GLEnvOp", str + ": GL error: 0x" + Integer.toHexString(iGlGetError), new Object[0]);
        }
    }

    public final int c(String shaderSource, int i16) {
        o.g(shaderSource, "shaderSource");
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, shaderSource);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        m2.e("MicroMsg.GLEnvOp", "loadShader error, infoLog: " + GLES20.glGetShaderInfoLog(iGlCreateShader), null);
        return 0;
    }
}
