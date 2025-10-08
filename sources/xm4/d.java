package xm4;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: t, reason: collision with root package name */
    public static final float[] f425416t = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: u, reason: collision with root package name */
    public static final float[] f425417u = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: v, reason: collision with root package name */
    public static final float[] f425418v = {8.0f, 0.25f, 0.4f, 0.35f, 0.25f, 20.0f, 4.0f, 0.25f, 0.35f, 0.35f, 0.3f, 20.0f};

    /* renamed from: w, reason: collision with root package name */
    public static final float[] f425419w = {4.0f, 0.25f, 0.5f, 0.5f, 0.0f, 25.0f, 4.0f, 0.25f, 0.5f, 0.5f, 0.0f, 30.0f};

    /* renamed from: a, reason: collision with root package name */
    public final FloatBuffer f425420a;

    /* renamed from: b, reason: collision with root package name */
    public final FloatBuffer f425421b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f425422c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f425423d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f425424e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f425425f;

    /* renamed from: g, reason: collision with root package name */
    public int f425426g;

    /* renamed from: h, reason: collision with root package name */
    public int f425427h;

    /* renamed from: i, reason: collision with root package name */
    public int f425428i;

    /* renamed from: j, reason: collision with root package name */
    public int f425429j;

    /* renamed from: k, reason: collision with root package name */
    public int f425430k;

    /* renamed from: l, reason: collision with root package name */
    public int f425431l;

    /* renamed from: m, reason: collision with root package name */
    public int f425432m;

    /* renamed from: n, reason: collision with root package name */
    public int f425433n;

    /* renamed from: o, reason: collision with root package name */
    public int f425434o;

    /* renamed from: p, reason: collision with root package name */
    public int f425435p;

    /* renamed from: q, reason: collision with root package name */
    public int f425436q;

    /* renamed from: r, reason: collision with root package name */
    public int f425437r;

    /* renamed from: s, reason: collision with root package name */
    public final int f425438s;

    public d() {
        this.f425422c = new float[16];
        float[] fArr = new float[16];
        this.f425423d = fArr;
        this.f425426g = 0;
        this.f425429j = 0;
        this.f425430k = 0;
        this.f425431l = 0;
        this.f425432m = 0;
        this.f425433n = 0;
        this.f425434o = 0;
        this.f425435p = 0;
        this.f425436q = 0;
        this.f425437r = 0;
        this.f425438s = 0;
        this.f425438s = 0;
        this.f425424e = new int[]{0};
        this.f425425f = new int[]{0};
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425420a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f425416t).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425421b = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f425417u).position(0);
        Matrix.setIdentityM(fArr, 0);
        if (!c() || a("USM3FusionFilter") != 0) {
            throw new RuntimeException("USM3FusionFilter create failed");
        }
    }

    public final int a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return 0;
        }
        m2.j("SharpenFilter.USM3Fusion", str + ": EGL error: 0x" + Integer.toHexString(iGlGetError), null);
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
        int i16 = this.f425438s;
        int iB2 = i16 == 0 ? b("precision mediump float;\nvarying highp vec2 coordinate;\nuniform float paras[6];\nuniform sampler2D inputImageTexture;\nuniform sampler2D blurredImageTexture1;\nuniform sampler2D blurredImageTexture2;\nuniform sampler2D blurredImageTexture3;\nvec3 YUV2RGB(vec3 yuv)\n{\n  yuv.x = yuv.x - 0.00627;\n  yuv.y = yuv.y - 0.50196;\n  yuv.z = yuv.z - 0.50196;\n  vec3 rgb = vec3(0.0);\n  rgb.r = yuv.x * 1.164 +                 yuv.z * 1.596;\n  rgb.g = yuv.x * 1.164 + yuv.y * -0.392 + yuv.z * -0.813;\n  rgb.b = yuv.x * 1.164 + yuv.y * 2.017;\n  return rgb;\n}\nvoid main()\n{\n    vec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\n\n    float y0 = orgColor.r;\n\n    float y_lowpass1 = texture2D(blurredImageTexture1, coordinate).r;\n\n    float y_lowpass2 = texture2D(blurredImageTexture2, coordinate).r;\n\n    float y_lowpass3 = texture2D(blurredImageTexture3, coordinate).r;\n\n    float para1 = paras[0];\n    float para3 = paras[5];\n    float y_residue = abs(y0-y_lowpass1);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue;  //24\n    float ay_residue = y_residue*255.0;\n    float resw1 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass2);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw2 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass3);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw3 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    float resw;\n   // if ((y0-y_lowpass1)*(y0-y_lowpass2)<0.0 || (y0-y_lowpass1)*(y0-y_lowpass3)<0.0) resw = 0.0; \n    resw = y0-y_lowpass1>=0.0?pow(resw1, paras[2])*pow(resw2, paras[3])*pow(resw3, paras[4]):-pow(resw1, paras[2])*pow(resw2, paras[3])*pow(resw3, paras[4]);\n\n    float cvalue = clamp(y0+resw, 0.0, 1.0);\n\n    float para2 = paras[1];\n    float val_weight = cvalue <= (1.0 - para2)? 1.0 : (resw<0.0?1.0:pow((1.0-cvalue)/para2,3.0));\n    float yres = val_weight*cvalue + (1.0-val_weight)*y0;\n\n    vec3 rgbColor = YUV2RGB(vec3(yres, orgColor.gb));\n    gl_FragColor = vec4(rgbColor, 1.0);\n    // if (coordinate.x<0.2 && coordinate.y<0.2) gl_FragColor = vec4(vec3(paras[4]*2.0), 1.0);\n}\n", 35632) : i16 == 1 ? b("precision mediump float;\nvarying highp vec2 coordinate;\nuniform sampler2D inputImageTexture;\nuniform sampler2D blurredImageTexture1;\nuniform sampler2D blurredImageTexture2;\nuniform sampler2D blurredImageTexture3;\nvec3 YUV2RGB(vec3 yuv)\n{\n  yuv.x = yuv.x - 0.00627;\n  yuv.y = yuv.y - 0.50196;\n  yuv.z = yuv.z - 0.50196;\n  vec3 rgb = vec3(0.0);\n  rgb.r = yuv.x * 1.164 +                 yuv.z * 1.596;\n  rgb.g = yuv.x * 1.164 + yuv.y * -0.392 + yuv.z * -0.813;\n  rgb.b = yuv.x * 1.164 + yuv.y * 2.017;\n  return rgb;\n}\nvoid main()\n{\n    vec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\n\n    float y0 = orgColor.r;\n\n    float y_lowpass1 = texture2D(blurredImageTexture1, coordinate).r;\n\n    float y_lowpass2 = texture2D(blurredImageTexture2, coordinate).r;\n\n    float y_lowpass3 = texture2D(blurredImageTexture3, coordinate).r;\n\n    float y_residue = abs(y0-y_lowpass1);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue;  //24\n    float ay_residue = y_residue*255.0;\n    float resw1 = 20.0/((1.0+exp(-(ay_residue-4.0)))*(ay_residue+4.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass2);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw2 = 20.0/((1.0+exp(-(ay_residue-4.0)))*(ay_residue+4.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass3);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw3 = 20.0/((1.0+exp(-(ay_residue-4.0)))*(ay_residue+4.0))*y_residue;\n\n    float resw;\n   // if ((y0-y_lowpass1)*(y0-y_lowpass2)<0.0 || (y0-y_lowpass1)*(y0-y_lowpass3)<0.0) resw = 0.0; \n    resw = y0-y_lowpass1>=0.0?pow(resw1, 0.4)*pow(resw2, 0.3)*pow(resw3, 0.3):-pow(resw1, 0.4)*pow(resw2, 0.3)*pow(resw3, 0.3);\n\n    float cvalue = clamp(y0+resw, 0.0, 1.0);\n\n    float val_weight = 1.0; //cvalue <= (1.0 - para2)? 1.0 : (resw<0.0?1.0:pow((1.0-cvalue)/para2,3.0));\n    float yres = val_weight*cvalue + (1.0-val_weight)*y0;\n\n    vec3 rgbColor = YUV2RGB(vec3(yres, orgColor.gb));\n    gl_FragColor = vec4(rgbColor, 1.0);\n    // if (coordinate.x<0.2 && coordinate.y<0.2) gl_FragColor = vec4(1.0);\n}\n", 35632) : (i16 == 2 || i16 == 4) ? b("precision mediump float;\nvarying highp vec2 coordinate;\nuniform float paras[6];\nuniform sampler2D inputImageTexture;\nuniform sampler2D blurredImageTexture1;\nuniform sampler2D blurredImageTexture2;\nuniform sampler2D blurredImageTexture3;\nvec3 YUV2RGB(vec3 yuv)\n{\n  yuv.x = yuv.x - 0.06275;\n  yuv.y = yuv.y - 0.50196;\n  yuv.z = yuv.z - 0.50196;\n  vec3 rgb = vec3(0.0);\n  rgb.r = yuv.x * 1.164 +                 yuv.z * 1.596;\n  rgb.g = yuv.x * 1.164 + yuv.y * -0.392 + yuv.z * -0.813;\n  rgb.b = yuv.x * 1.164 + yuv.y * 2.017;\n  return rgb;\n}\nvoid main()\n{\n    vec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\n\n    float y0 = orgColor.r;\n\n    float y_lowpass1 = texture2D(blurredImageTexture1, coordinate).r;\n\n    float y_lowpass2 = texture2D(blurredImageTexture2, coordinate).r;\n\n    float para1 = paras[0];\n    float para3 = paras[5];\n    float y_residue = abs(y0-y_lowpass1);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue;  //24\n    float ay_residue = y_residue*255.0;\n    float resw1 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass2);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw2 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    float resw;\n    resw = y0-y_lowpass1>=0.0?pow(resw1, paras[2])*pow(resw2, paras[3]):-pow(resw1, paras[2])*pow(resw2, paras[3]);\n\n    float cvalue = clamp(y0+resw, 0.0, 1.0);\n\n    float para2 = paras[1];\n    float val_weight = cvalue <= (1.0 - para2)? 1.0 : (resw<0.0?1.0:pow((1.0-cvalue)/para2,3.0));\n    float yres = val_weight*cvalue + (1.0-val_weight)*y0;\n\n    vec3 rgbColor = YUV2RGB(vec3(yres, orgColor.gb));\n    gl_FragColor = vec4(rgbColor, 1.0);\n    // if (coordinate.x<0.2 && coordinate.y<0.2) gl_FragColor = vec4(vec3(paras[4]*2.0), 1.0);\n}\n", 35632) : i16 == 3 ? b("precision mediump float;\nvarying highp vec2 coordinate;\nuniform float paras[6];\nuniform sampler2D inputImageTexture;\nuniform sampler2D blurredImageTexture1;\nuniform sampler2D blurredImageTexture2;\nuniform sampler2D blurredImageTexture3;\nvoid main()\n{\n    float y0 = texture2D(inputImageTexture, coordinate).r;\n\n    float y_lowpass1 = texture2D(blurredImageTexture1, coordinate).r;\n\n    float y_lowpass2 = texture2D(blurredImageTexture2, coordinate).r;\n\n    float para1 = paras[0];\n    float para3 = paras[5];\n    float y_residue = abs(y0-y_lowpass1);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue;  //24\n    float ay_residue = y_residue*255.0;\n    float resw1 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass2);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw2 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    float resw;\n    resw = y0-y_lowpass1>=0.0?pow(resw1, paras[2])*pow(resw2, paras[3]):-pow(resw1, paras[2])*pow(resw2, paras[3]);\n\n    float cvalue = clamp(y0+resw, 0.0, 1.0);\n\n    float para2 = paras[1];\n    float val_weight = cvalue <= (1.0 - para2)? 1.0 : (resw<0.0?1.0:pow((1.0-cvalue)/para2,3.0));\n    float yres = val_weight*cvalue + (1.0-val_weight)*y0;\n\n    gl_FragColor = vec4(yres, vec3(1.0));\n    // if (coordinate.x<0.2 && coordinate.y<0.2) gl_FragColor = vec4(vec3(paras[4]*2.0), 1.0);\n}\n", 35632) : b("precision mediump float;\nvarying highp vec2 coordinate;\nuniform float paras[6];\nuniform sampler2D inputImageTexture;\nuniform sampler2D blurredImageTexture1;\nuniform sampler2D blurredImageTexture2;\nuniform sampler2D blurredImageTexture3;\nvec3 YUV2RGB(vec3 yuv)\n{\n  yuv.x = yuv.x - 0.00627;\n  yuv.y = yuv.y - 0.50196;\n  yuv.z = yuv.z - 0.50196;\n  vec3 rgb = vec3(0.0);\n  rgb.r = yuv.x * 1.164 +                 yuv.z * 1.596;\n  rgb.g = yuv.x * 1.164 + yuv.y * -0.392 + yuv.z * -0.813;\n  rgb.b = yuv.x * 1.164 + yuv.y * 2.017;\n  return rgb;\n}\nvoid main()\n{\n    vec3 orgColor = texture2D(inputImageTexture, coordinate).rgb;\n\n    float y0 = orgColor.r;\n\n    float y_lowpass1 = texture2D(blurredImageTexture1, coordinate).r;\n\n    float y_lowpass2 = texture2D(blurredImageTexture2, coordinate).r;\n\n    float y_lowpass3 = texture2D(blurredImageTexture3, coordinate).r;\n\n    float para1 = paras[0];\n    float para3 = paras[5];\n    float y_residue = abs(y0-y_lowpass1);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue;  //24\n    float ay_residue = y_residue*255.0;\n    float resw1 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass2);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw2 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    y_residue = abs(y0-y_lowpass3);\n    y_residue = y_residue>0.09412?(y_residue<0.18823?0.18823-y_residue:0.0):y_residue; //24\n    ay_residue = y_residue*255.0;\n    float resw3 = para3/((1.0+exp(-(ay_residue-para1)))*(ay_residue+2.0))*y_residue;\n\n    float resw;\n   // if ((y0-y_lowpass1)*(y0-y_lowpass2)<0.0 || (y0-y_lowpass1)*(y0-y_lowpass3)<0.0) resw = 0.0; \n    resw = y0-y_lowpass1>=0.0?pow(resw1, paras[2])*pow(resw2, paras[3])*pow(resw3, paras[4]):-pow(resw1, paras[2])*pow(resw2, paras[3])*pow(resw3, paras[4]);\n\n    float cvalue = clamp(y0+resw, 0.0, 1.0);\n\n    float para2 = paras[1];\n    float val_weight = cvalue <= (1.0 - para2)? 1.0 : (resw<0.0?1.0:pow((1.0-cvalue)/para2,3.0));\n    float yres = val_weight*cvalue + (1.0-val_weight)*y0;\n\n    vec3 rgbColor = YUV2RGB(vec3(yres, orgColor.gb));\n    gl_FragColor = vec4(rgbColor, 1.0);\n    // if (coordinate.x<0.2 && coordinate.y<0.2) gl_FragColor = vec4(vec3(paras[4]*2.0), 1.0);\n}\n", 35632);
        if (iB2 == 0) {
            return false;
        }
        this.f425426g = GLES20.glCreateProgram();
        if (a("glCreateProgram") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f425426g, iB);
        if (a("glAttachShader") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f425426g, iB2);
        if (a("glAttachShader") != 0) {
            return false;
        }
        GLES20.glLinkProgram(this.f425426g);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.f425426g, 35714, iArr, 0);
        if (iArr[0] != 1) {
            GLES20.glGetProgramInfoLog(this.f425426g);
            GLES20.glDeleteProgram(this.f425426g);
            this.f425426g = 0;
            return false;
        }
        GLES20.glUseProgram(this.f425426g);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f425426g, "position");
        this.f425431l = iGlGetAttribLocation;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f425426g, "texCoord");
        this.f425432m = iGlGetAttribLocation2;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        this.f425433n = GLES20.glGetUniformLocation(this.f425426g, "inputImageTexture");
        this.f425434o = GLES20.glGetUniformLocation(this.f425426g, "blurredImageTexture1");
        this.f425435p = GLES20.glGetUniformLocation(this.f425426g, "blurredImageTexture2");
        this.f425436q = GLES20.glGetUniformLocation(this.f425426g, "blurredImageTexture3");
        this.f425437r = GLES20.glGetUniformLocation(this.f425426g, "paras");
        this.f425427h = GLES20.glGetUniformLocation(this.f425426g, "uMVPMatrix");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f425426g, "uSTMatrix");
        this.f425428i = iGlGetUniformLocation;
        return (this.f425431l == -1 || this.f425432m == -1 || this.f425433n == -1 || this.f425427h == -1 || iGlGetUniformLocation == -1 || this.f425434o == -1 || this.f425435p == -1 || ((i16 == 0 || i16 == 1) && this.f425436q == -1) || (i16 != 1 && this.f425437r == -1)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x019a  */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int d(int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm4.d.d(int, int, int, int, int, int, int, int):int");
    }

    public d(int i16) {
        this.f425422c = new float[16];
        float[] fArr = new float[16];
        this.f425423d = fArr;
        this.f425426g = 0;
        this.f425429j = 0;
        this.f425430k = 0;
        this.f425431l = 0;
        this.f425432m = 0;
        this.f425433n = 0;
        this.f425434o = 0;
        this.f425435p = 0;
        this.f425436q = 0;
        this.f425437r = 0;
        this.f425438s = 0;
        this.f425438s = i16;
        this.f425424e = new int[]{0};
        this.f425425f = new int[]{0};
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425420a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f425416t).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f425421b = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f425417u).position(0);
        Matrix.setIdentityM(fArr, 0);
        if (!c() || a("USM3FusionFilter") != 0) {
            throw new RuntimeException("USM3FusionFilter create failed");
        }
    }
}
