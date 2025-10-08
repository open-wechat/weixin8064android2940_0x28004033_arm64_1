package td4;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f363728a;

    /* renamed from: d, reason: collision with root package name */
    public FloatBuffer f363731d;

    /* renamed from: e, reason: collision with root package name */
    public FloatBuffer f363732e;

    /* renamed from: f, reason: collision with root package name */
    public a f363733f;

    /* renamed from: g, reason: collision with root package name */
    public k65.f f363734g;

    /* renamed from: h, reason: collision with root package name */
    public lm0.c f363735h;

    /* renamed from: i, reason: collision with root package name */
    public lm0.c f363736i;

    /* renamed from: j, reason: collision with root package name */
    public lm0.a f363737j;

    /* renamed from: s, reason: collision with root package name */
    public FloatBuffer f363746s;

    /* renamed from: t, reason: collision with root package name */
    public FloatBuffer f363747t;

    /* renamed from: b, reason: collision with root package name */
    public final lm0.c[] f363729b = new lm0.c[3];

    /* renamed from: c, reason: collision with root package name */
    public final int[] f363730c = new int[3];

    /* renamed from: k, reason: collision with root package name */
    public boolean f363738k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f363739l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f363740m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f363741n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f363742o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f363743p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f363744q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f363745r = 0;

    /* renamed from: u, reason: collision with root package name */
    public final float[] f363748u = new float[8];

    /* renamed from: v, reason: collision with root package name */
    public final float[] f363749v = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: w, reason: collision with root package name */
    public final float[] f363750w = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: x, reason: collision with root package name */
    public final float[] f363751x = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: y, reason: collision with root package name */
    public final float[] f363752y = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    public c() {
        this.f363728a = 0;
        this.f363735h = null;
        this.f363736i = null;
        this.f363737j = null;
        f();
        this.f363728a = f.a("attribute vec4 vPosition;attribute vec2 vTexCoord;varying vec2 tc;void main() {  gl_Position = vPosition;  tc = vTexCoord;}", "precision highp float;uniform sampler2D samplerY;uniform sampler2D samplerU;uniform sampler2D samplerV;uniform sampler2D samplerUV;uniform int yuvType;varying vec2 tc;void main() {  vec4 c = vec4((texture2D(samplerY, tc).r - 16./255.) * 1.164);  vec4 U; vec4 V; if (yuvType == 0 || yuvType == 1){      U = vec4(texture2D(samplerU, tc).r - 128./255.);      V = vec4(texture2D(samplerV, tc).r - 128./255.);  } else {      U = vec4(texture2D(samplerUV, tc).a - 128./255.);      V = vec4(texture2D(samplerUV, tc).r - 128./255.);  }   c += V * vec4(1.596, -0.813, 0, 0);  c += U * vec4(0, -0.392, 2.017, 0);  c.a = 1.0;  gl_FragColor = c;}");
        int i16 = 0;
        while (true) {
            lm0.c[] cVarArr = this.f363729b;
            if (i16 >= cVarArr.length) {
                break;
            }
            cVarArr[i16] = lm0.b.b(true, 14L);
            i16++;
        }
        a aVar = new a();
        this.f363733f = aVar;
        aVar.e();
        aVar.f363701a = f.a("attribute vec4 vPosition;attribute vec2 vTexCoord;varying vec2 tc;void main() {  gl_Position = vPosition;  tc = vTexCoord;}", "varying highp vec2 tc;\nuniform sampler2D inputImageTexture;\nuniform mediump float smoothDegree;\nuniform mediump int showCounter;\nuniform mediump int showMode;\n\nuniform mediump float brightness;\nuniform mediump float texelWidth;\nuniform mediump float texelHeight;\n\nprecision highp float;\nconst mat3 RGBtoYUV = mat3(0.299,  0.587, 0.114, 0.5, -0.4187, -0.0813, -0.169, -0.3313,  0.5 );    //full range\nconst mat3 YUVtoRGB = mat3(1.1643, 1.5958, 0.0, 1.1643, -0.8129, -0.3917, 1.1643, 0.0, 2.017 );\n\nconst highp mat3 saturateMatrix = mat3(\n1.1102, -0.0598, -0.061,\n-0.0774, 1.0826, -0.1186,\n-0.0228, -0.0228, 1.1772);\n\n\nvec3 rgb2hsv(vec3 c)\n{\n    vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);\n    vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));\n    vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));\n\n    float d = q.x - min(q.w, q.y);\n    float e = 1.0e-10;\n    return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);\n}\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\n\nvec3 yuv2rgb(vec3 c)\n{\n    vec3 rgb = YUVtoRGB*c;\n    return rgb;\n}\nvec3 rgb2yuv(vec3 c)\n{\n    vec3 yuv = c*RGBtoYUV;\n    return yuv;\n}\nmediump float hardLight(mediump float color){\n    if (color <= 0.5)\n    color = color * color * 2.0;\n    else\n    color = 1.0 - ((1.0 - color)*(1.0 - color) * 2.0);\n    return color;\n}\n\nfloat lum(vec3 v)\n{\n    return dot(v, vec3(0.299, 0.587, 0.114));\n}\n\nvec4 getValue(vec4 newValue, vec4 originValue)\n{\n    return mix(newValue, originValue, step(lum(newValue.rgb), lum(originValue.rgb)));\n}\n\nvec4 Sobel2()\n{\n    vec2 samplerSteps = vec2(1.0/texelWidth, 1.0/texelHeight);\n    vec2 coords[8];\n    coords[0] = tc - samplerSteps * 2.0;\n    coords[1] = tc + vec2(0.0, -samplerSteps.y) * 2.0;\n    coords[2] = tc + vec2(samplerSteps.x, -samplerSteps.y) * 2.0;\n\n    coords[3] = tc - vec2(samplerSteps.x, 0.0) * 2.0;\n    coords[4] = tc + vec2(samplerSteps.x, 0.0) * 2.0;\n\n    coords[5] = tc + vec2(-samplerSteps.x, samplerSteps.y) * 2.0;\n    coords[6] = tc + vec2(0.0, samplerSteps.y) * 2.0;\n    coords[7] = tc + vec2(samplerSteps.x, samplerSteps.y) * 2.0;\n\n    vec3 colors[8];\n    for(int i = 0; i < 8; ++i)\n    {\n        colors[i] = texture2D(inputImageTexture, coords[i]).rgb;\n    }\n\n    vec4 src = texture2D(inputImageTexture, tc);\n    vec3 h = -colors[0] - 2.0 * colors[1] - colors[2] + colors[5] + 2.0 * colors[6] + colors[7];\n    vec3 v = -colors[0] + colors[2] - 2.0 * colors[3] + 2.0 * colors[4] - colors[5] + colors[7];\n    return vec4(mix(src.rgb, sqrt(h * h + v * v), 1.0), src.a);\n}\n\nvec4 maxFilter()\n{\n    vec2 samplerSteps = vec2(1.0/texelWidth, 1.0/texelHeight);\n    vec2 texCoord[13];\n    vec4 vMin;\n    vec2 thisCoord = tc;\n\n    texCoord[0] = thisCoord + vec2(0, -samplerSteps.y * 2.0);\n    texCoord[1] = thisCoord - samplerSteps;\n    texCoord[2] = thisCoord + vec2(0, -samplerSteps.y);\n    texCoord[3] = thisCoord + vec2(samplerSteps.x, -samplerSteps.y);\n    texCoord[4] = thisCoord + vec2(-samplerSteps.x * 2.0, 0.0);\n    texCoord[5] = thisCoord + vec2(-samplerSteps.x, 0.0);\n    texCoord[6] = thisCoord;\n    texCoord[7] = thisCoord + vec2(samplerSteps.x, 0.0);\n    texCoord[8] = thisCoord + vec2(samplerSteps.x * 2.0, 0.0);\n    texCoord[9] = thisCoord + vec2(-samplerSteps.x, samplerSteps.y);\n    texCoord[10] = thisCoord + vec2(0.0, samplerSteps.y);\n    texCoord[11] = thisCoord + samplerSteps;\n    texCoord[12] = thisCoord + vec2(0.0, 2.0* samplerSteps.y);\n\n\n\n    {\n        vec4 vTemp;\n\n        vMin = texture2D(inputImageTexture, texCoord[0]);\n\n        vTemp = texture2D(inputImageTexture, texCoord[1]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[2]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[3]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[4]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[5]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[6]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[7]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[8]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[9]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[10]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[11]);\n        vMin = getValue(vTemp, vMin);\n\n        vTemp = texture2D(inputImageTexture, texCoord[12]);\n        vMin = getValue(vTemp, vMin);\n    }\n    return vMin;\n}\n\nvoid main()\n{\n    //highp vec4 smoothNew;\n    highp vec3 yuv;\n    highp vec3 rgb;\n\n    vec3 centralColor = texture2D(inputImageTexture,  tc ).rgb;\n    //vec3 maxFilt = texture2D(inputImageTexture3, tc).rgb;  //canny\n    //vec3 lunkuo  = texture2D(inputImageTexture3, tc).rgb;\n\n    vec2 blurCoordinates[20];\n    vec2 imageStep = vec2(1.5/texelWidth, 1.5/texelHeight);\n\n    //\u91cd\u65b0\u8c03\u6574\u4e86\u6ee4\u6ce2\u7684\u8303\u56f4\u548c\u6743\u91cd\uff0c\u51cf\u5c11\u6c34\u6ce2\u7eb9\n    blurCoordinates[0] = tc + vec2(0.0, -4.0) * imageStep;\n    blurCoordinates[1] = tc + vec2(2.0, -3.0) * imageStep;\n    blurCoordinates[2] = tc + vec2(3.0, -2.0) * imageStep;\n    blurCoordinates[3] = tc + vec2(4.0, 0.0) * imageStep;\n    blurCoordinates[4] = tc + vec2(3.0, 2.0) * imageStep;\n    blurCoordinates[5] = tc + vec2(2.0, 3.0) * imageStep;\n    blurCoordinates[6] = tc + vec2(0.0, 4.0) * imageStep;\n    blurCoordinates[7] = tc + vec2(-2.0, 3.0) * imageStep;\n    blurCoordinates[8] = tc + vec2(-3.0, 2.0) * imageStep;\n    blurCoordinates[9] = tc + vec2(-4.0, 0.0) * imageStep;\n    blurCoordinates[10] = tc + vec2(-3.0, -2.0) * imageStep;\n    blurCoordinates[11] = tc + vec2(-2.0, -3.0) * imageStep;\n\n    blurCoordinates[12] = tc + vec2(0.0, -2.0) * imageStep;\n    blurCoordinates[13] = tc + vec2(-1.0, -1.0) * imageStep;\n    blurCoordinates[14] = tc + vec2(-2.0, 0.0) * imageStep;\n    blurCoordinates[15] = tc + vec2(-1.0, 1.0) * imageStep;\n    blurCoordinates[16] = tc + vec2(0.0, 2.0) * imageStep;\n    blurCoordinates[17] = tc + vec2(1.0, 1.0) * imageStep;\n    blurCoordinates[18] = tc + vec2(2.0, 0.0) * imageStep;\n    blurCoordinates[19] = tc + vec2(1.0, -1.0) * imageStep;\n\n    //vec3 centralColor = texture2D(inputImageTexture, tc).rgb;\n    //float sampleColor = centralColor.g * 24.0;\n    vec3 sampleColor = centralColor * 24.0;\n\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[0]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[1]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[2]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[3]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[4]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[5]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[6]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[7]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[8]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[9]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[10]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[11]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[12]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[13]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[14]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[15]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[16]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[17]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[18]).rgb;\n    sampleColor += texture2D(inputImageTexture, blurCoordinates[19]).rgb;\n\n    sampleColor = sampleColor/44.0;\n\n    float dis = centralColor.g - sampleColor.g + 0.5;   //high\n\n    for (int i = 0; i < 5; i++) {\n        dis = hardLight(dis);\n    }\n\n    // 0.065 -> 1.125, \u52a0\u5927\u6ee4\u6ce2\u5f3a\u5ea6\n    vec3 result = centralColor * 1.125 - dis * 0.125; //central+(central-dis)*0.065\n\n    float hue = dot(result, vec3(0.299,0.587,0.114)) - 0.3;   //luminance\n    hue = pow(clamp(hue, 0.0, 1.0), 0.3);\n\n    yuv= rgb2yuv(sampleColor);\n    float cr=yuv.y-0.094;\n    float cb=yuv.z+0.0745;\n\n    float tx = ((25.59*cr-19.19*cb)*255.0 + 51.0)*0.04;\n    float ty = ((25.59*cr+19.19*cb)*255.0 + 77.0)*0.07;\n    float val0 = tx*tx + ty*ty;\n\n    float chroma_sum=yuv.y+yuv.z+1.0;\n    float chroma_diff=yuv.y-yuv.z;\n    float chroma_diff_th = 0.1-(yuv.x/10.0);\n\n    float face = 1.0;\n    if(yuv.z>-0.1667 && yuv.z<0.0294 && chroma_sum>0.7804 && chroma_sum<1.098 && chroma_diff>chroma_diff_th){\n        if(yuv.x<0.3922) {\n            if(val0<1700.0) {\n                face = 0.0;\n            } else {\n                hue = 0.0;\n            }\n        } else {\n            if(val0<3150.0) {\n                face = 0.0;\n            } else {\n                hue = 0.0;\n            }\n        }\n    } else {\n        hue = 0.0;\n    }\n\n    result = centralColor * (1.0 - hue) + result * hue;\n    result = result+vec3(brightness*0.1);\n\n    // \u8fd9\u91cc\u53ef\u4ee5\u8fdb\u4e00\u6b65\u7b80\u5316\u8ba1\u7b97\n    if(showMode == 1 /*|| showMode == 2*/)\n    {\n         result = vec3(hue);\n    }\n    else if(showMode == 0)\n    {\n        result = centralColor;\n    }\n\n    vec3 smoothNew = mix(centralColor, result, smoothDegree);\n\n\n//showCounter\u7528\u4e8e\u663e\u793amask\nif(showCounter == 1)\n{\n    smoothNew =vec3(face);\n}\n\n//mode3:\u663e\u793a\u8fb9\u7f18\nif(showMode == 3)\n{\n    vec3 maxValue = maxFilter().rgb;\n    float lumOrigin = lum(centralColor);\n    float lumMax = lum(maxValue) + 0.001;\n    float blendColor = min(lumOrigin / lumMax, 1.0);\n\n    float smoothDegree2 =  0.8 + (smoothDegree/5.0); //\u7ea6\u675f\u8303\u56f4\uff1a0.8~1.0\n    smoothNew =mix(centralColor, vec3(blendColor), smoothDegree2);\n}\n\n//mode4:\u663e\u793a\u8f6e\u5ed3\nif(showMode == 4)\n{\n    vec4 src  = Sobel2();\n    // saturation\u5408\u5e76\u5230level\u4e2d\n    max(src.r, src.g);\n    float lum = (max(max(src.r, src.g),src.b) + min(min(src.r, src.g), src.b)) / 2.0;\n    src = vec4(mix(vec3(lum), src.rgb, 0.0), src.a);  //intensity = 0.0\n\n    // level filter: colorLevel.x = dark = 0.33, colorLevel.y = light = 0.60\n    float colorLevelx = 0.3;\n    float colorLevely = 0.60;\n    //float gamma = 0.99;\n    float gamma = smoothDegree;\n    src.rgb = clamp((src.rgb - colorLevelx) / (colorLevely - colorLevelx), 0.0, 1.0);\n    src.rgb = clamp(pow(src.rgb, vec3(gamma)), 0.0, 1.0);\n    smoothNew = src.rgb;\n}\n\ngl_FragColor = vec4(smoothNew, 1.0);\n}");
        aVar.f363702b = f.a("attribute vec4 vPosition;attribute vec2 vTexCoord;varying vec2 tc;void main() {  gl_Position = vPosition;  tc = vTexCoord;}", "precision mediump float;\nvarying vec2 tc;\nuniform sampler2D inputImageTexture;\nvoid main() {\n    vec4 color = texture2D(inputImageTexture, tc);\n    gl_FragColor = color;\n}");
        this.f363735h = lm0.b.b(true, 14L);
        lm0.a aVarA = lm0.b.f298742a.a(14L);
        this.f363737j = aVarA;
        m2.j("MicroMsg.VoipGLSProgram", "initRenderOutputFbo, texture:%s, fbo:%s", this.f363735h, aVarA);
        lm0.c cVarB = lm0.b.b(true, 14L);
        this.f363736i = cVarB;
        m2.j("MicroMsg.VoipGLSProgram", "init stFilterOutputTexture, texture:%s ", cVarB);
        a aVar2 = this.f363733f;
        int i17 = this.f363736i.f298746e;
        aVar2.getClass();
        m2.j("MicroMsg.VoipGLSProgram", "initData, texture:%s", Integer.valueOf(i17));
        aVar2.f363703c = i17;
        float[] fArr = aVar2.f363719s;
        aVar2.g(2, fArr);
        float[] fArr2 = aVar2.f363718r;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        aVar2.f363710j = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr2);
        aVar2.f363710j.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        aVar2.f363720t = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(fArr);
        aVar2.f363720t.position(0);
        k65.f fVar = new k65.f(false);
        this.f363734g = fVar;
        fVar.e();
        this.f363734g.f(this.f363744q, this.f363745r);
        k65.f fVar2 = this.f363734g;
        int i18 = this.f363736i.f298746e;
        if (fVar2.A) {
            return;
        }
        fVar2.f286652t = i18;
        fVar2.i();
    }

    public final void a() {
        GLES20.glFinish();
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(0);
    }

    public void b(float[] fArr, float[] fArr2) {
        FloatBuffer floatBuffer = this.f363731d;
        if (floatBuffer == null || floatBuffer.capacity() != fArr.length) {
            this.f363731d = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        this.f363731d.put(fArr);
        this.f363731d.position(0);
        FloatBuffer floatBuffer2 = this.f363732e;
        if (floatBuffer2 == null || floatBuffer2.capacity() != fArr2.length) {
            this.f363732e = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        this.f363732e.put(fArr2);
        this.f363732e.position(0);
    }

    public void c(float[] fArr, float[] fArr2, float[] fArr3) {
        FloatBuffer floatBuffer = this.f363746s;
        if (floatBuffer == null || floatBuffer.capacity() != fArr.length) {
            this.f363746s = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        this.f363746s.put(fArr);
        this.f363746s.position(0);
        this.f363734g.l(2, fArr2, fArr3);
        FloatBuffer floatBuffer2 = this.f363747t;
        if (floatBuffer2 == null || floatBuffer2.capacity() != fArr3.length) {
            this.f363747t = ByteBuffer.allocateDirect(fArr3.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        this.f363747t.put(fArr3);
        this.f363747t.position(0);
    }

    public void d(int i16, int i17, int i18, boolean z16) {
        boolean z17;
        if (i16 == 0 || i16 == 1) {
            this.f363738k = false;
            this.f363740m = false;
        } else {
            this.f363738k = (i17 & 8) != 0;
            this.f363740m = (i17 & 32) != 0;
        }
        if (z16 && ((z17 = this.f363738k) != this.f363739l || this.f363740m != this.f363741n)) {
            this.f363739l = z17;
            boolean z18 = this.f363740m;
            this.f363741n = z18;
            if (z18 && z17) {
                a aVar = this.f363733f;
                int i19 = this.f363736i.f298746e;
                aVar.getClass();
                m2.j("MicroMsg.VoipGLSProgram", "set input texture:%s", Integer.valueOf(i19));
                aVar.f363703c = i19;
                k65.f fVar = this.f363734g;
                int i26 = this.f363736i.f298746e;
                if (!fVar.A) {
                    fVar.f286652t = i26;
                    fVar.i();
                }
                this.f363734g.m(false);
            } else if (z18 && !z17) {
                this.f363734g.m(true);
            } else if (!z18 && z17) {
                a aVar2 = this.f363733f;
                int i27 = this.f363735h.f298746e;
                aVar2.getClass();
                m2.j("MicroMsg.VoipGLSProgram", "set input texture:%s", Integer.valueOf(i27));
                aVar2.f363703c = i27;
            }
        }
        boolean z19 = this.f363740m;
        float[] fArr = this.f363748u;
        float[] fArr2 = this.f363750w;
        float[] fArr3 = this.f363749v;
        float[] fArr4 = this.f363752y;
        float[] fArr5 = this.f363751x;
        if (z19 && this.f363738k) {
            this.f363735h.i(this.f363737j, this.f363744q, this.f363745r);
            b(fArr5, fArr4);
            GLES20.glViewport(0, 0, this.f363744q, this.f363745r);
            e(i16);
            a();
            k65.f fVar2 = this.f363734g;
            int i28 = this.f363736i.f298746e;
            if (!fVar2.A) {
                fVar2.f286652t = i28;
                fVar2.i();
            }
            int i29 = this.f363735h.f298746e;
            c(fArr3, fArr2, fArr);
            this.f363734g.b(this.f363735h.f298746e, i29, i29, this.f363746s, this.f363747t);
            a();
            this.f363733f.h(fArr3, fArr2);
            this.f363733f.c();
            a();
        } else if (z19 && !this.f363738k) {
            this.f363735h.i(this.f363737j, this.f363744q, this.f363745r);
            b(fArr5, fArr4);
            GLES20.glViewport(0, 0, this.f363744q, this.f363745r);
            e(i16);
            a();
            int i36 = this.f363735h.f298746e;
            c(fArr3, fArr2, fArr);
            this.f363734g.b(this.f363735h.f298746e, i36, i36, this.f363746s, this.f363747t);
            a();
        } else if (z19 || !this.f363738k) {
            e(i16);
        } else {
            this.f363735h.i(this.f363737j, this.f363744q, this.f363745r);
            b(fArr5, fArr4);
            GLES20.glViewport(0, 0, this.f363744q, this.f363745r);
            e(i16);
            a();
            this.f363733f.h(fArr3, fArr2);
            this.f363733f.c();
            a();
        }
        a();
    }

    public final void e(int i16) {
        int i17;
        GLES20.glUseProgram(this.f363728a);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f363728a, "vPosition");
        if (iGlGetAttribLocation < 0) {
            m2.e("MicroMsg.VoipGLSProgram", "int mPositionHandle error: %s, reinit program", Integer.valueOf(iGlGetAttribLocation));
            GLES20.glDeleteProgram(this.f363728a);
            int iA = f.a("attribute vec4 vPosition;attribute vec2 vTexCoord;varying vec2 tc;void main() {  gl_Position = vPosition;  tc = vTexCoord;}", "precision highp float;uniform sampler2D samplerY;uniform sampler2D samplerU;uniform sampler2D samplerV;uniform sampler2D samplerUV;uniform int yuvType;varying vec2 tc;void main() {  vec4 c = vec4((texture2D(samplerY, tc).r - 16./255.) * 1.164);  vec4 U; vec4 V; if (yuvType == 0 || yuvType == 1){      U = vec4(texture2D(samplerU, tc).r - 128./255.);      V = vec4(texture2D(samplerV, tc).r - 128./255.);  } else {      U = vec4(texture2D(samplerUV, tc).a - 128./255.);      V = vec4(texture2D(samplerUV, tc).r - 128./255.);  }   c += V * vec4(1.596, -0.813, 0, 0);  c += U * vec4(0, -0.392, 2.017, 0);  c.a = 1.0;  gl_FragColor = c;}");
            this.f363728a = iA;
            iGlGetAttribLocation = GLES20.glGetAttribLocation(iA, "vPosition");
        }
        int i18 = iGlGetAttribLocation;
        GLES20.glEnableVertexAttribArray(i18);
        GLES20.glVertexAttribPointer(i18, 2, 5126, false, 8, (Buffer) this.f363731d);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f363728a, "vTexCoord");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 8, (Buffer) this.f363732e);
        int i19 = 2;
        int[] iArr = this.f363730c;
        if (i16 == 0 || i16 == 1) {
            iArr[0] = GLES20.glGetUniformLocation(this.f363728a, "samplerY");
            iArr[1] = GLES20.glGetUniformLocation(this.f363728a, "samplerU");
            iArr[2] = GLES20.glGetUniformLocation(this.f363728a, "samplerV");
            i17 = 0;
            i19 = 3;
        } else if (i16 == 3) {
            iArr[0] = GLES20.glGetUniformLocation(this.f363728a, "samplerY");
            iArr[1] = GLES20.glGetUniformLocation(this.f363728a, "samplerUV");
            i17 = 0;
        } else {
            i17 = 0;
            i19 = 0;
        }
        while (i17 < i19) {
            GLES20.glActiveTexture(33984 + i17);
            GLES20.glBindTexture(3553, this.f363729b[i17].f298746e);
            GLES20.glUniform1i(iArr[i17], i17);
            i17++;
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f363728a, "yuvType");
        if (iGlGetUniformLocation >= 0) {
            GLES20.glUniform1i(iGlGetUniformLocation, i16);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    public synchronized void f() {
        m2.j("MicroMsg.VoipGLSProgram", "%s do destroy", Integer.valueOf(hashCode()));
        lm0.c cVar = this.f363735h;
        if (cVar != null) {
            cVar.close();
        }
        lm0.c cVar2 = this.f363736i;
        if (cVar2 != null) {
            cVar2.close();
        }
        for (lm0.c cVar3 : this.f363729b) {
            if (cVar3 != null) {
                cVar3.close();
            }
        }
        lm0.a aVar = this.f363737j;
        if (aVar != null) {
            aVar.close();
        }
        GLES20.glDeleteProgram(this.f363728a);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        GLES20.glFinish();
        FloatBuffer floatBuffer = this.f363732e;
        if (floatBuffer != null) {
            floatBuffer.clear();
        }
        FloatBuffer floatBuffer2 = this.f363731d;
        if (floatBuffer2 != null) {
            floatBuffer2.clear();
        }
        this.f363735h = null;
        this.f363736i = null;
        this.f363737j = null;
        this.f363731d = null;
        this.f363732e = null;
        this.f363728a = 0;
        a aVar2 = this.f363733f;
        if (aVar2 != null) {
            aVar2.e();
        }
        k65.f fVar = this.f363734g;
        if (fVar != null) {
            fVar.a();
        }
    }

    public final void g(ByteBuffer byteBuffer, int i16, int i17, int i18) {
        this.f363729b[i18].a(i16, i17, 6409, byteBuffer, 9729, 33071);
    }
}
