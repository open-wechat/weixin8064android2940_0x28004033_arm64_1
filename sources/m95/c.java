package m95;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final c f303663a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final e f303664b = new b();

    public int a(String vertexShaderSource, String fragmentShaderSource) {
        o.g(vertexShaderSource, "vertexShaderSource");
        o.g(fragmentShaderSource, "fragmentShaderSource");
        b bVar = (b) f303664b;
        bVar.getClass();
        int[] iArr = new int[1];
        int iC = bVar.c(vertexShaderSource, 35633);
        if (iC == 0) {
            m2.e("MicroMsg.GLEnvOp", "load vertex shader failed", null);
            return 0;
        }
        int iC2 = bVar.c(fragmentShaderSource, 35632);
        if (iC2 == 0) {
            m2.e("MicroMsg.GLEnvOp", "load fragment shader failed", null);
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iC);
        GLES20.glAttachShader(iGlCreateProgram, iC2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            m2.e("MicroMsg.GLEnvOp", "link program failed", null);
            return 0;
        }
        GLES20.glDeleteShader(iC);
        GLES20.glDeleteShader(iC2);
        return iGlCreateProgram;
    }
}
