package td4;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class f {
    public static int a(String str, String str2) {
        int iB;
        int iB2 = b(35633, str);
        if (iB2 == 0 || (iB = b(35632, str2)) == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram == 0) {
            m2.e("MicroMsg.VoipRenderUtils", "Could not create program", null);
        }
        GLES20.glAttachShader(iGlCreateProgram, iB2);
        GLES20.glAttachShader(iGlCreateProgram, iB);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return iGlCreateProgram;
        }
        m2.e("MicroMsg.VoipRenderUtils", "Could not link program: ", null);
        m2.e("MicroMsg.VoipRenderUtils", GLES20.glGetProgramInfoLog(iGlCreateProgram), null);
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public static int b(int i16, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        m2.e("MicroMsg.VoipRenderUtils", "Could not compile shader %s and shader info is %s", Integer.valueOf(i16), GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
