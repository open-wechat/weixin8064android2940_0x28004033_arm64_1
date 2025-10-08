package com.tencent.liteav.videobase.a;

import android.opengl.GLES20;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.videobase.frame.c;
import com.tencent.liteav.videobase.frame.d;
import com.tencent.liteav.videobase.frame.e;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: i */
    private static final float[] f28154i = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: j */
    private static final AtomicInteger f28155j = new AtomicInteger();

    /* renamed from: a */
    protected final com.tencent.liteav.videobase.utils.a f28156a;

    /* renamed from: b */
    protected final Size f28157b;

    /* renamed from: c */
    protected int f28158c;

    /* renamed from: d */
    protected int f28159d;

    /* renamed from: e */
    protected int f28160e;

    /* renamed from: f */
    protected e f28161f;

    /* renamed from: g */
    public int f28162g;

    /* renamed from: h */
    public float[] f28163h;

    /* renamed from: k */
    private final com.tencent.liteav.videobase.utils.e f28164k;

    /* renamed from: l */
    private int f28165l;

    /* renamed from: m */
    private final c f28166m;

    /* renamed from: n */
    private boolean f28167n;

    public a() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nuniform mat4 textureTransform;\nvarying highp vec2 textureCoordinate;\nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    public void a(int i16) {
    }

    public int b() {
        return 3553;
    }

    public final void c() {
        if (this.f28167n) {
            this.f28156a.a();
            d();
            this.f28167n = false;
            this.f28166m.d();
            int i16 = this.f28162g;
            if (i16 != -1) {
                GLES20.glDeleteProgram(i16);
                this.f28162g = -1;
            }
            LiteavLog.d("TXCGPUImageFilter", "%s uninitialized, count: %d", this, Integer.valueOf(f28155j.decrementAndGet()));
        }
    }

    public void d() {
    }

    public a(String str, String str2) {
        this.f28157b = new Size(-1, -1);
        this.f28162g = -1;
        this.f28166m = new c();
        this.f28156a = new com.tencent.liteav.videobase.utils.a();
        this.f28164k = new com.tencent.liteav.videobase.utils.e(str, str2);
    }

    public final void a() {
        if (this.f28167n) {
            return;
        }
        this.f28166m.a();
        com.tencent.liteav.videobase.utils.e eVar = this.f28164k;
        int iA = com.tencent.liteav.videobase.utils.e.a(eVar.f28352a, 35633);
        int i16 = -1;
        if (iA == 0) {
            LiteavLog.e("Program", "load vertex shader failed.");
        } else {
            int iA2 = com.tencent.liteav.videobase.utils.e.a(eVar.f28353b, 35632);
            if (iA2 == 0) {
                LiteavLog.e("Program", "load fragment shader failed.");
                GLES20.glDeleteShader(iA);
            } else {
                int iGlCreateProgram = GLES20.glCreateProgram();
                GLES20.glAttachShader(iGlCreateProgram, iA);
                GLES20.glAttachShader(iGlCreateProgram, iA2);
                GLES20.glLinkProgram(iGlCreateProgram);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] == 0) {
                    LiteavLog.e("Program", "link program failed. status: " + iArr[0]);
                    GLES20.glDeleteShader(iA);
                    GLES20.glDeleteShader(iA2);
                    GLES20.glDeleteProgram(iGlCreateProgram);
                } else {
                    GLES20.glDeleteShader(iA);
                    GLES20.glDeleteShader(iA2);
                    i16 = iGlCreateProgram;
                }
            }
        }
        this.f28162g = i16;
        this.f28158c = GLES20.glGetAttribLocation(i16, "position");
        this.f28159d = GLES20.glGetUniformLocation(this.f28162g, "inputImageTexture");
        this.f28160e = GLES20.glGetAttribLocation(this.f28162g, "inputTextureCoordinate");
        this.f28165l = GLES20.glGetUniformLocation(this.f28162g, "textureTransform");
        a((e) null);
        this.f28167n = true;
        LiteavLog.d("TXCGPUImageFilter", "%s initialized, count: %d", this, Integer.valueOf(f28155j.incrementAndGet()));
    }

    public final void a(int i16, int i17) {
        Size size = this.f28157b;
        size.width = i16;
        size.height = i17;
    }

    public void a(int i16, d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (this.f28167n) {
            GLES20.glUseProgram(this.f28162g);
            this.f28156a.a();
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f28158c, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f28158c);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f28160e, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f28160e);
            if (i16 != -1) {
                GLES20.glActiveTexture(33984);
                OpenGlUtils.bindTexture(b(), i16);
                GLES20.glUniform1i(this.f28159d, 0);
            }
            if (dVar != null) {
                this.f28166m.a(dVar.a());
                this.f28166m.b();
            } else {
                OpenGlUtils.bindFramebuffer(36160, 0);
            }
            float[] fArr = this.f28163h;
            if (fArr == null) {
                fArr = f28154i;
            }
            GLES20.glUniformMatrix4fv(this.f28165l, 1, false, fArr, 0);
            a(i16);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f28158c);
            GLES20.glDisableVertexAttribArray(this.f28160e);
            GLES20.glActiveTexture(33984);
            OpenGlUtils.bindTexture(b(), 0);
            if (dVar != null) {
                OpenGlUtils.bindFramebuffer(36160, 0);
                this.f28166m.c();
            }
        }
    }

    public void a(e eVar) {
        this.f28161f = eVar;
    }
}
