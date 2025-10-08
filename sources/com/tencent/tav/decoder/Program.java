package com.tencent.tav.decoder;

import android.opengl.EGL14;
import android.opengl.GLES20;
import com.tencent.tav.decoder.logger.Logger;

/* loaded from: classes13.dex */
public class Program {
    private static final String TAG = "Program";

    public static void checkEglError(String str) {
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = false;
        while (true) {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12288) {
                break;
            }
            Logger.e(TAG, str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
            sb6.append(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
            z16 = true;
        }
        if (z16) {
            new RuntimeException("EGL error encountered (see log): " + sb6.toString());
        }
    }

    public static synchronized int createProgram(String str, String str2) {
        return createProgram(str, str2, null);
    }

    private static synchronized int loadShader(int i16, String str) {
        int iGlCreateShader;
        iGlCreateShader = GLES20.glCreateShader(i16);
        checkEglError("glCreateShader type=" + i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            Logger.e(TAG, "Could not compile shader " + i16 + ":");
            StringBuilder sb6 = new StringBuilder(" ");
            sb6.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
            Logger.e(TAG, sb6.toString());
            GLES20.glDeleteShader(iGlCreateShader);
            iGlCreateShader = 0;
        }
        return iGlCreateShader;
    }

    public static synchronized int createProgram(String str, String str2, int[] iArr) {
        GLES20.glEnable(3042);
        GLES20.glBlendEquationSeparate(32774, 32774);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        int iLoadShader = loadShader(35633, str);
        int i16 = 0;
        if (iLoadShader == 0) {
            return 0;
        }
        int iLoadShader2 = loadShader(35632, str2);
        if (iLoadShader2 == 0) {
            return 0;
        }
        if (iArr != null && iArr.length >= 2) {
            iArr[0] = iLoadShader;
            iArr[1] = iLoadShader2;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        checkEglError("glCreateProgram");
        if (iGlCreateProgram == 0) {
            Logger.e(TAG, "Could not create program");
        }
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        checkEglError("glAttachShader");
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
        checkEglError("glAttachShader");
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
        if (iArr2[0] != 1) {
            Logger.e(TAG, "Could not link program: ");
            Logger.e(TAG, GLES20.glGetProgramInfoLog(iGlCreateProgram));
            GLES20.glDeleteProgram(iGlCreateProgram);
        } else {
            i16 = iGlCreateProgram;
        }
        return i16;
    }
}
