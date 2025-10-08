package com.tencent.mm.plugin.api.recordView;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class e {
    public static int a() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        return iArr[0];
    }

    public static int b(String str, int i16) {
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        m2.e("loadShader error, infoLog: %s", GLES20.glGetShaderInfoLog(iGlCreateShader), null);
        return 0;
    }

    public static int c(String str, String str2) {
        int[] iArr = new int[1];
        int iB = b(str, 35633);
        if (iB == 0) {
            m2.e("MicroMsg.MMSightCameraGLUtil", "load vertex shader failed", null);
            return 0;
        }
        int iB2 = b(str2, 35632);
        if (iB2 == 0) {
            m2.e("MicroMsg.MMSightCameraGLUtil", "load fragment shader failed", null);
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iB);
        GLES20.glAttachShader(iGlCreateProgram, iB2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            m2.e("MicroMsg.MMSightCameraGLUtil", "link program failed", null);
            return 0;
        }
        GLES20.glDeleteShader(iB);
        GLES20.glDeleteShader(iB2);
        return iGlCreateProgram;
    }
}
