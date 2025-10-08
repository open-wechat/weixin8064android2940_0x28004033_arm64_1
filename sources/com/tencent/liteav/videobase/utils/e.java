package com.tencent.liteav.videobase.utils;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f28352a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28353b;

    public e(String str, String str2) {
        this.f28352a = str;
        this.f28353b = str2;
    }

    public static int a(String str, int i16) {
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        OpenGlUtils.checkGlError("glCompileShader");
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
