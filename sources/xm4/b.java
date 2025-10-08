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
public class b {

    /* renamed from: q, reason: collision with root package name */
    public static final float[] f425394q = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: r, reason: collision with root package name */
    public static final float[] f425395r = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final FloatBuffer f425396a;

    /* renamed from: b, reason: collision with root package name */
    public final FloatBuffer f425397b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f425398c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f425399d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f425400e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f425401f;

    /* renamed from: g, reason: collision with root package name */
    public int f425402g;

    /* renamed from: h, reason: collision with root package name */
    public int f425403h;

    /* renamed from: i, reason: collision with root package name */
    public int f425404i;

    /* renamed from: j, reason: collision with root package name */
    public int f425405j;

    /* renamed from: k, reason: collision with root package name */
    public int f425406k;

    /* renamed from: l, reason: collision with root package name */
    public int f425407l;

    /* renamed from: m, reason: collision with root package name */
    public int f425408m;

    /* renamed from: n, reason: collision with root package name */
    public int f425409n;

    /* renamed from: o, reason: collision with root package name */
    public int f425410o;

    /* renamed from: p, reason: collision with root package name */
    public final int f425411p;

    public b() {
        this.f425398c = new float[16];
        float[] fArr = new float[16];
        this.f425399d = fArr;
        this.f425402g = 0;
        this.f425405j = 0;
        this.f425406k = 0;
        this.f425407l = 0;
        this.f425408m = 0;
        this.f425409n = 0;
        this.f425410o = 0;
        this.f425411p = 0;
        this.f425411p = 0;
        this.f425400e = new int[]{0};
        this.f425401f = new int[]{0};
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425396a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f425394q).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425397b = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f425395r).position(0);
        Matrix.setIdentityM(fArr, 0);
        if (!c() || a("OES2TextureFilter create0") != 0) {
            throw new RuntimeException("sifeng: OES2TextureFilter create0 failed");
        }
    }

    public final int a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return 0;
        }
        m2.j("SharpenFilter.OES2Texture", str + ": EGL error: 0x" + Integer.toHexString(iGlGetError), null);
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
        int iB = b("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 position;\nattribute vec4 texCoord;\nvarying vec2 coordinate;\nvoid main()\n{\n   gl_Position = uMVPMatrix * position;\n   coordinate = (uSTMatrix * texCoord).xy;\n}\n", 35633);
        if (iB == 0) {
            return false;
        }
        int iB2 = this.f425411p == 2 ? b("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying highp vec2 coordinate;\nuniform samplerExternalOES inputImageTexture;\nuniform int outputFormat;\nvec3 RGB2YUV(vec3 rgb)\n{\nvec3 yuv = vec3(0.0);\nyuv.x = rgb.r * 0.257 + rgb.g * 0.504 + rgb.b * 0.098 + 0.0627;\nyuv.y = rgb.r * -0.148 + rgb.g * -0.291 + rgb.b * 0.439 + 0.50196;\nyuv.z = rgb.r * 0.439 + rgb.g * -0.368 + rgb.b * -0.071 + 0.50196;\nreturn yuv;\n}\nvoid main()\n{\nvec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\nvec3 yuvColor = outputFormat==1?RGB2YUV(orgColor):orgColor;\ngl_FragColor = vec4(yuvColor, 1.0);\n}\n", 35632) : b("precision mediump float;\nvarying highp vec2 coordinate;\nuniform sampler2D inputImageTexture;\nuniform int outputFormat;\nvec3 RGB2YUV(vec3 rgb)\n{\nvec3 yuv = vec3(0.0);\nyuv.x = rgb.r * 0.257 + rgb.g * 0.504 + rgb.b * 0.098 + 0.06275;\nyuv.y = rgb.r * -0.148 + rgb.g * -0.291 + rgb.b * 0.439 + 0.50196;\nyuv.z = rgb.r * 0.439 + rgb.g * -0.368 + rgb.b * -0.071 + 0.50196;\nreturn yuv;\n}\nvoid main()\n{\nvec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\nvec3 yuvColor = outputFormat==1?RGB2YUV(orgColor):orgColor;\ngl_FragColor = vec4(yuvColor, 1.0);\n}\n", 35632);
        if (iB2 == 0) {
            return false;
        }
        this.f425402g = GLES20.glCreateProgram();
        if (a("glCreateProgram") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f425402g, iB);
        if (a("glAttachShader") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f425402g, iB2);
        if (a("glAttachShader") != 0) {
            return false;
        }
        GLES20.glLinkProgram(this.f425402g);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.f425402g, 35714, iArr, 0);
        if (iArr[0] != 1) {
            GLES20.glGetProgramInfoLog(this.f425402g);
            GLES20.glDeleteProgram(this.f425402g);
            this.f425402g = 0;
            return false;
        }
        GLES20.glUseProgram(this.f425402g);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f425402g, "position");
        this.f425407l = iGlGetAttribLocation;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f425402g, "texCoord");
        this.f425408m = iGlGetAttribLocation2;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        this.f425409n = GLES20.glGetUniformLocation(this.f425402g, "inputImageTexture");
        this.f425403h = GLES20.glGetUniformLocation(this.f425402g, "uMVPMatrix");
        this.f425404i = GLES20.glGetUniformLocation(this.f425402g, "uSTMatrix");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f425402g, "outputFormat");
        this.f425410o = iGlGetUniformLocation;
        return (this.f425407l == -1 || this.f425408m == -1 || this.f425409n == -1 || this.f425403h == -1 || this.f425404i == -1 || iGlGetUniformLocation == -1) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public int d(int i16, int i17, int i18, int i19) {
        ?? r36;
        int i26;
        int i27 = this.f425405j;
        int[] iArr = this.f425401f;
        int[] iArr2 = this.f425400e;
        if (i27 == i17 && this.f425406k == i18) {
            r36 = 0;
            i26 = 36160;
        } else {
            if (iArr2[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr2, 0);
                iArr2[0] = 0;
            }
            if (iArr[0] != 0) {
                GLES20.glDeleteTextures(1, iArr, 0);
                iArr[0] = 0;
            }
            GLES20.glGenFramebuffers(1, iArr2, 0);
            GLES20.glBindFramebuffer(36160, iArr2[0]);
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i17, i18, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            r36 = 0;
            i26 = 36160;
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[0], 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.f425405j = i17;
            this.f425406k = i18;
        }
        GLES20.glBindFramebuffer(i26, iArr2[r36]);
        GLES20.glUseProgram(this.f425402g);
        GLES20.glViewport(r36, r36, i17, i18);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glActiveTexture(33984);
        if (this.f425411p == 2) {
            GLES20.glBindTexture(36197, i16);
        } else {
            GLES20.glBindTexture(3553, i16);
        }
        GLES20.glUniform1i(this.f425409n, r36);
        GLES20.glUniform1i(this.f425410o, i19);
        float[] fArr = this.f425398c;
        Matrix.setIdentityM(fArr, r36);
        float[] fArr2 = this.f425399d;
        Matrix.setIdentityM(fArr2, r36);
        GLES20.glUniformMatrix4fv(this.f425403h, 1, r36, fArr, r36);
        GLES20.glUniformMatrix4fv(this.f425404i, 1, r36, fArr2, r36);
        GLES20.glEnableVertexAttribArray(this.f425407l);
        GLES20.glEnableVertexAttribArray(this.f425408m);
        this.f425396a.position(r36);
        this.f425397b.position(r36);
        GLES20.glVertexAttribPointer(this.f425407l, 3, 5126, false, 0, (Buffer) this.f425396a);
        GLES20.glVertexAttribPointer(this.f425408m, 2, 5126, false, 0, (Buffer) this.f425397b);
        GLES20.glDrawArrays(5, r36, 4);
        GLES20.glDisableVertexAttribArray(this.f425407l);
        GLES20.glDisableVertexAttribArray(this.f425408m);
        GLES20.glBindFramebuffer(i26, r36);
        if (a("OES2TextureFilter") == 0) {
            return iArr[r36];
        }
        throw new RuntimeException("sifeng: OES2TextureFilter process failed");
    }

    public b(int i16) {
        this.f425398c = new float[16];
        float[] fArr = new float[16];
        this.f425399d = fArr;
        this.f425402g = 0;
        this.f425405j = 0;
        this.f425406k = 0;
        this.f425407l = 0;
        this.f425408m = 0;
        this.f425409n = 0;
        this.f425410o = 0;
        this.f425411p = 0;
        this.f425411p = i16;
        this.f425400e = new int[]{0};
        this.f425401f = new int[]{0};
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425396a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f425394q).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425397b = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f425395r).position(0);
        Matrix.setIdentityM(fArr, 0);
        if (!c() || a("OES2TextureFilter create1") != 0) {
            throw new RuntimeException("sifeng: OES2TextureFilter create1 failed");
        }
    }
}
