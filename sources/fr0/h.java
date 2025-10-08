package fr0;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class h {

    /* renamed from: m, reason: collision with root package name */
    public static final float[] f232913m = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: a, reason: collision with root package name */
    public final FloatBuffer f232914a;

    /* renamed from: b, reason: collision with root package name */
    public final FloatBuffer f232915b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f232916c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f232917d;

    /* renamed from: e, reason: collision with root package name */
    public int f232918e;

    /* renamed from: f, reason: collision with root package name */
    public int f232919f;

    /* renamed from: g, reason: collision with root package name */
    public int f232920g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f232921h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f232922i;

    /* renamed from: j, reason: collision with root package name */
    public int f232923j;

    /* renamed from: k, reason: collision with root package name */
    public int f232924k;

    /* renamed from: l, reason: collision with root package name */
    public final g f232925l;

    public h(g gVar, boolean z16) {
        float[] fArr = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        float[] fArr2 = new float[16];
        this.f232916c = fArr2;
        boolean z17 = false;
        this.f232918e = 0;
        this.f232922i = 0;
        this.f232923j = 0;
        this.f232924k = 0;
        this.f232925l = gVar;
        if (z16) {
            fArr[1] = 1.0f;
            fArr[3] = 1.0f;
            fArr[5] = 0.0f;
            fArr[7] = 0.0f;
        }
        this.f232917d = new int[1];
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f232914a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f232913m).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f232915b = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(fArr).position(0);
        Matrix.setIdentityM(fArr2, 0);
        int iB = b("uniform mat4 uSTMatrix;\nattribute vec4 position;\nattribute vec4 texCoord;\nvarying vec2 coordinate;\nvoid main()\n{\n   gl_Position = position;\n   coordinate = (uSTMatrix * texCoord).xy;\n}\n", 35633);
        if (iB != 0) {
            int iB2 = gVar == g.TEXTURE_OES ? b("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying highp vec2 coordinate;\nuniform samplerExternalOES inputImageTexture;\nvoid main()\n{\nvec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\ngl_FragColor = vec4(orgColor, 1.0);\n}\n", 35632) : b("precision mediump float;\nvarying highp vec2 coordinate;\nuniform sampler2D inputImageTexture;\nvoid main()\n{\nvec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\ngl_FragColor = vec4(orgColor, 1.0);\n}\n", 35632);
            if (iB2 != 0) {
                this.f232918e = GLES20.glCreateProgram();
                if (a("glCreateProgram") == 0) {
                    GLES20.glAttachShader(this.f232918e, iB);
                    if (a("glAttachShader") == 0) {
                        GLES20.glAttachShader(this.f232918e, iB2);
                        if (a("glAttachShader") == 0) {
                            GLES20.glLinkProgram(this.f232918e);
                            int[] iArr = new int[1];
                            GLES20.glGetProgramiv(this.f232918e, 35714, iArr, 0);
                            if (iArr[0] != 1) {
                                m2.e("TextureBlitter", "Could not link program: ", null);
                                m2.e("TextureBlitter", GLES20.glGetProgramInfoLog(this.f232918e), null);
                                GLES20.glDeleteProgram(this.f232918e);
                                this.f232918e = 0;
                            } else {
                                GLES20.glUseProgram(this.f232918e);
                                int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f232918e, "position");
                                this.f232922i = iGlGetAttribLocation;
                                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f232918e, "texCoord");
                                this.f232923j = iGlGetAttribLocation2;
                                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                                this.f232924k = GLES20.glGetUniformLocation(this.f232918e, "inputImageTexture");
                                int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f232918e, "uSTMatrix");
                                this.f232919f = iGlGetUniformLocation;
                                if (this.f232922i != -1 && this.f232923j != -1 && this.f232924k != -1 && iGlGetUniformLocation != -1) {
                                    z17 = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!z17 || a("TextureBlitter create") != 0) {
            throw new RuntimeException("TextureBlitter create failed");
        }
    }

    public final int a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return 0;
        }
        m2.j("TextureBlitter", str + ": EGL error: 0x" + Integer.toHexString(iGlGetError), null);
        return iGlGetError;
    }

    public int b(String str, int i16) {
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        m2.e("TextureBlitter", "Could not compile shader " + i16 + ":", null);
        StringBuilder sb6 = new StringBuilder(" ");
        sb6.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
        m2.e("TextureBlitter", sb6.toString(), null);
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public boolean c(int i16, int i17, int i18, int i19) {
        int i26 = this.f232920g;
        int[] iArr = this.f232917d;
        if (i26 != i18 || this.f232921h != i19) {
            if (iArr[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                iArr[0] = 0;
            }
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.f232920g = i18;
            this.f232921h = i19;
        }
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glBindTexture(3553, i17);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i17, 0);
        GLES20.glUseProgram(this.f232918e);
        GLES20.glViewport(0, 0, i18, i19);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glActiveTexture(33984);
        if (this.f232925l == g.TEXTURE_OES) {
            GLES20.glBindTexture(36197, i16);
        } else {
            GLES20.glBindTexture(3553, i16);
        }
        GLES20.glUniform1i(this.f232924k, 0);
        GLES20.glUniformMatrix4fv(this.f232919f, 1, false, this.f232916c, 0);
        GLES20.glEnableVertexAttribArray(this.f232922i);
        GLES20.glEnableVertexAttribArray(this.f232923j);
        this.f232914a.position(0);
        this.f232915b.position(0);
        GLES20.glVertexAttribPointer(this.f232922i, 3, 5126, false, 0, (Buffer) this.f232914a);
        GLES20.glVertexAttribPointer(this.f232923j, 2, 5126, false, 0, (Buffer) this.f232915b);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f232922i);
        GLES20.glDisableVertexAttribArray(this.f232923j);
        GLES20.glBindFramebuffer(36160, 0);
        return a("OES2TextureRenderer") == 0;
    }
}
