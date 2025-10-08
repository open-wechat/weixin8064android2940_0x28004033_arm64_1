package xm4;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: p, reason: collision with root package name */
    public static final float[] f425377p = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: q, reason: collision with root package name */
    public static final float[] f425378q = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final FloatBuffer f425379a;

    /* renamed from: b, reason: collision with root package name */
    public final FloatBuffer f425380b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f425381c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f425382d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f425383e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f425384f;

    /* renamed from: g, reason: collision with root package name */
    public int f425385g;

    /* renamed from: h, reason: collision with root package name */
    public int f425386h;

    /* renamed from: i, reason: collision with root package name */
    public int f425387i;

    /* renamed from: j, reason: collision with root package name */
    public int f425388j;

    /* renamed from: k, reason: collision with root package name */
    public int f425389k;

    /* renamed from: l, reason: collision with root package name */
    public int f425390l;

    /* renamed from: m, reason: collision with root package name */
    public int f425391m;

    /* renamed from: n, reason: collision with root package name */
    public int f425392n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f425393o;

    public a() {
        this.f425381c = new float[16];
        this.f425382d = new float[16];
        this.f425385g = 0;
        this.f425388j = 0;
        this.f425389k = 0;
        this.f425390l = 0;
        this.f425391m = 0;
        this.f425392n = 0;
        this.f425393o = false;
        this.f425383e = new int[3];
        this.f425384f = new int[3];
        for (int i16 = 0; i16 < 3; i16++) {
            this.f425383e[i16] = 0;
            this.f425384f[i16] = 0;
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425379a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f425377p).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425380b = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f425378q).position(0);
        Matrix.setIdentityM(this.f425382d, 0);
        if (!c() || a("BlurFilter") != 0) {
            throw new RuntimeException("sifeng: BlurFilter create failed");
        }
    }

    public final int a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return 0;
        }
        m2.j("BlurFilter.OES2Texture", str + ": EGL error: 0x" + Integer.toHexString(iGlGetError), null);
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
        GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public boolean c() {
        int iB;
        int iB2 = b("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 position;\nattribute vec4 texCoord;\nuniform highp vec2 texSize;\nuniform highp float Offset;\nvarying vec2 TexCoord;\nvoid main()\n{\n   gl_Position = uMVPMatrix * position;\n   TexCoord = (uSTMatrix * texCoord).xy;\n}\n", 35633);
        if (iB2 == 0 || (iB = b("precision mediump float;\nvarying vec2 TexCoord;\nuniform sampler2D inputImageTexture;\nvoid main()\n{\ngl_FragColor = vec4(texture2D(inputImageTexture, TexCoord).rgb, 1.0);\n}\n", 35632)) == 0) {
            return false;
        }
        this.f425385g = GLES20.glCreateProgram();
        if (a("glCreateProgram") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f425385g, iB2);
        if (a("glAttachShader") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f425385g, iB);
        if (a("glAttachShader") != 0) {
            return false;
        }
        GLES20.glLinkProgram(this.f425385g);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.f425385g, 35714, iArr, 0);
        if (iArr[0] != 1) {
            GLES20.glGetProgramInfoLog(this.f425385g);
            GLES20.glDeleteProgram(this.f425385g);
            this.f425385g = 0;
            return false;
        }
        GLES20.glUseProgram(this.f425385g);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f425385g, "position");
        this.f425390l = iGlGetAttribLocation;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f425385g, "texCoord");
        this.f425391m = iGlGetAttribLocation2;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        this.f425392n = GLES20.glGetUniformLocation(this.f425385g, "inputImageTexture");
        this.f425386h = GLES20.glGetUniformLocation(this.f425385g, "uMVPMatrix");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f425385g, "uSTMatrix");
        this.f425387i = iGlGetUniformLocation;
        return (this.f425390l == -1 || this.f425391m == -1 || this.f425392n == -1 || this.f425386h == -1 || iGlGetUniformLocation == -1) ? false : true;
    }

    public void d(int i16, int i17, int i18, int i19) {
        int i26 = this.f425388j;
        int i27 = 3553;
        float f16 = 1.5f;
        boolean z16 = this.f425393o;
        int[] iArr = this.f425384f;
        int[] iArr2 = this.f425383e;
        int i28 = 1;
        if ((i26 != i17 || this.f425389k != i18) && (i26 != i17 || this.f425389k != i18)) {
            float[] fArr = {1.25f, 1.5f, 3.0f};
            int i29 = 0;
            float f17 = 1.0f;
            while (i29 < 3) {
                if (iArr2[i29] != 0) {
                    GLES20.glDeleteFramebuffers(i28, iArr2, i29);
                    iArr2[i29] = 0;
                }
                if (iArr[i29] != 0) {
                    GLES20.glDeleteTextures(i28, iArr, i29);
                    iArr[i29] = 0;
                }
                f17 = z16 ? fArr[i29] : f17 * 1.5f;
                GLES20.glGenFramebuffers(i28, iArr2, i29);
                GLES20.glBindFramebuffer(36160, iArr2[i29]);
                GLES20.glGenTextures(i28, iArr, i29);
                GLES20.glBindTexture(3553, iArr[i29]);
                GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, (int) (i17 / f17), (int) (i18 / f17), 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[i29], 0);
                GLES20.glBindTexture(3553, 0);
                GLES20.glBindFramebuffer(36160, 0);
                i29++;
                i28 = 1;
            }
            this.f425388j = i17;
            this.f425389k = i18;
        }
        float[] fArr2 = {1.25f, 1.5f, 3.0f};
        int i36 = i16;
        int i37 = 0;
        float f18 = 1.0f;
        while (i37 < 3) {
            f18 = z16 ? fArr2[i37] : f18 * f16;
            GLES20.glBindFramebuffer(36160, iArr2[i37]);
            GLES20.glUseProgram(this.f425385g);
            GLES20.glViewport(0, 0, (int) (i17 / f18), (int) (i18 / f18));
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(i27, i36);
            GLES20.glUniform1i(this.f425392n, 0);
            float[] fArr3 = this.f425381c;
            Matrix.setIdentityM(fArr3, 0);
            GLES20.glUniformMatrix4fv(this.f425386h, 1, false, fArr3, 0);
            GLES20.glUniformMatrix4fv(this.f425387i, 1, false, this.f425382d, 0);
            GLES20.glEnableVertexAttribArray(this.f425390l);
            GLES20.glEnableVertexAttribArray(this.f425391m);
            this.f425379a.position(0);
            this.f425380b.position(0);
            GLES20.glVertexAttribPointer(this.f425390l, 3, 5126, false, 0, (Buffer) this.f425379a);
            GLES20.glVertexAttribPointer(this.f425391m, 2, 5126, false, 0, (Buffer) this.f425380b);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f425390l);
            GLES20.glDisableVertexAttribArray(this.f425391m);
            i36 = iArr[i37];
            if (a("BlurFilter") != 0) {
                throw new RuntimeException("sifeng: BlurFilter process failed");
            }
            GLES20.glBindFramebuffer(36160, 0);
            i37++;
            i27 = 3553;
            f16 = 1.5f;
        }
    }

    public a(int i16) {
        this.f425381c = new float[16];
        this.f425382d = new float[16];
        this.f425385g = 0;
        this.f425388j = 0;
        this.f425389k = 0;
        this.f425390l = 0;
        this.f425391m = 0;
        this.f425392n = 0;
        this.f425393o = false;
        if (i16 != 2 && i16 != 3 && i16 != 4) {
            this.f425393o = false;
        } else {
            this.f425393o = true;
        }
        this.f425383e = new int[3];
        this.f425384f = new int[3];
        for (int i17 = 0; i17 < 3; i17++) {
            this.f425383e[i17] = 0;
            this.f425384f[i17] = 0;
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425379a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f425377p).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425380b = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f425378q).position(0);
        Matrix.setIdentityM(this.f425382d, 0);
        if (!c() || a("BlurFilter") != 0) {
            throw new RuntimeException("sifeng: BlurFilter create failed");
        }
    }
}
