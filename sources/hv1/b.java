package hv1;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final int a(String shaderSource, int i16) {
        kotlin.jvm.internal.o.g(shaderSource, "shaderSource");
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, shaderSource);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        m2.e("MicroMsg.EmojiCaptureGLUtil", "loadShader error, infoLog: %s", GLES20.glGetShaderInfoLog(iGlCreateShader));
        return 0;
    }

    public final int b(String vertexShaderSource, String fragmentShaderSource) {
        kotlin.jvm.internal.o.g(vertexShaderSource, "vertexShaderSource");
        kotlin.jvm.internal.o.g(fragmentShaderSource, "fragmentShaderSource");
        int[] iArr = new int[1];
        int iA = a(vertexShaderSource, 35633);
        if (iA == 0) {
            m2.e("MicroMsg.EmojiCaptureGLUtil", "load vertex shader failed", null);
            return 0;
        }
        int iA2 = a(fragmentShaderSource, 35632);
        if (iA2 == 0) {
            m2.e("MicroMsg.EmojiCaptureGLUtil", "load fragment shader failed", null);
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iA);
        GLES20.glAttachShader(iGlCreateProgram, iA2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            m2.e("MicroMsg.EmojiCaptureGLUtil", "link program failed", null);
            return 0;
        }
        GLES20.glDeleteShader(iA);
        GLES20.glDeleteShader(iA2);
        return iGlCreateProgram;
    }
}
