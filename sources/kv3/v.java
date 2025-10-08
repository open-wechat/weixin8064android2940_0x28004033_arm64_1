package kv3;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Objects;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.flow.q2;
import rd5.t0;

/* loaded from: classes13.dex */
public class v extends a0 implements SurfaceTexture.OnFrameAvailableListener {
    public static final float[] G = {-1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f};
    public static final short[] H = {0, 1, 2, 0, 2, 3};
    public static final float[] I = {0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.75f, 0.0f, 0.0f, 1.0f, 0.75f, 1.0f, 0.0f, 1.0f};

    /* renamed from: J */
    public static final float[] f294304J = {0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f, 0.0f, 1.0f};
    public boolean A;
    public final int B;
    public final h2 C;
    public long D;
    public int E;
    public long F;

    /* renamed from: r */
    public final Context f294305r;

    /* renamed from: s */
    public FloatBuffer f294306s;

    /* renamed from: t */
    public final int[] f294307t;

    /* renamed from: u */
    public int f294308u;

    /* renamed from: v */
    public FloatBuffer f294309v;

    /* renamed from: w */
    public ShortBuffer f294310w;

    /* renamed from: x */
    public SurfaceTexture f294311x;

    /* renamed from: y */
    public final float[] f294312y;

    /* renamed from: z */
    public boolean f294313z;

    public v(Context context, SurfaceTexture surfaceTexture, int i16, int i17, int i18) {
        super(surfaceTexture, i16, i17);
        this.f294307t = new int[1];
        this.f294313z = false;
        this.A = false;
        this.C = q2.a(0, 1, zk5.u.DROP_OLDEST);
        this.D = 0L;
        this.F = 0L;
        this.f294305r = context;
        this.f294312y = new float[16];
        this.B = i18;
        ((t0) t0.f344539d).a(this);
    }

    @Override // kv3.a0
    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("draw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        try {
        } catch (Throwable th6) {
            w.c("AlphaTextureRenderer", "draw called error", th6);
        }
        synchronized (this) {
            try {
                if (this.f294313z) {
                    try {
                        this.f294311x.updateTexImage();
                        this.f294311x.getTransformMatrix(this.f294312y);
                        g();
                        this.f294313z = false;
                    } catch (Exception e16) {
                        w.d("AlphaTextureRenderer", e16);
                        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
                        return false;
                    }
                } else {
                    h2 h2Var = this.C;
                    if (h2Var != null) {
                        ((p2) h2Var).e(Boolean.FALSE);
                    }
                    Context context = this.f294305r;
                    boolean zIsPaused = context instanceof MMActivity ? ((MMActivity) context).isPaused() : false;
                    if (System.currentTimeMillis() - this.F < 500 || zIsPaused) {
                        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
                        return false;
                    }
                    w.e("AlphaTextureRenderer", "flush without input! mFrameHasAvailabled = " + this.A);
                    if (!this.A) {
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        GLES20.glClear(16384);
                        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
                        return true;
                    }
                }
                f("gl draw texture");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16384);
                f("gl draw texture");
                GLES20.glUseProgram(this.f294308u);
                f("gl draw texture");
                int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f294308u, "texture");
                int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f294308u, "vTexCoordinate");
                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f294308u, "vPosition");
                int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f294308u, "textureTransform");
                GLES20.glUniform2f(GLES20.glGetUniformLocation(this.f294308u, "vSurfaceWidth"), this.f294279i, this.f294280m);
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 3, 5126, false, 0, (Buffer) this.f294309v);
                f("gl draw texture");
                GLES20.glBindTexture(36197, this.f294307t[0]);
                GLES20.glActiveTexture(33984);
                GLES20.glUniform1i(iGlGetUniformLocation, 0);
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                GLES20.glVertexAttribPointer(iGlGetAttribLocation, 4, 5126, false, 0, (Buffer) this.f294306s);
                GLES20.glUniformMatrix4fv(iGlGetUniformLocation2, 1, false, this.f294312y, 0);
                f("gl draw texture");
                GLES20.glDrawElements(4, 6, 5123, this.f294310w);
                f("gl draw texture");
                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(1, 771);
                f("gl draw texture");
                this.F = System.currentTimeMillis();
                h2 h2Var2 = this.C;
                if (h2Var2 != null) {
                    ((p2) h2Var2).e(Boolean.TRUE);
                }
                SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
                return true;
            } catch (Throwable th7) {
                SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
                throw th7;
            }
        }
    }

    @Override // kv3.a0
    public void b() throws IOException {
        SnsMethodCalculate.markStartTimeMs("initGLComponents", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        SnsMethodCalculate.markStartTimeMs("setupVertexBuffer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(12);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect.asShortBuffer();
        this.f294310w = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.put(H);
        this.f294310w.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(48);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect2.asFloatBuffer();
        this.f294309v = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(G);
        this.f294309v.position(0);
        SnsMethodCalculate.markEndTimeMs("setupVertexBuffer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        SnsMethodCalculate.markStartTimeMs("setupTexture", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        int i16 = this.B;
        boolean z16 = i16 == 0;
        float[] fArr = I;
        float[] fArr2 = f294304J;
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect((z16 ? fArr : fArr2).length * 4);
        byteBufferAllocateDirect3.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect3.asFloatBuffer();
        this.f294306s = floatBufferAsFloatBuffer2;
        if (!z16) {
            fArr = fArr2;
        }
        floatBufferAsFloatBuffer2.put(fArr);
        this.f294306s.position(0);
        GLES20.glActiveTexture(33984);
        int[] iArr = this.f294307t;
        GLES20.glGenTextures(1, iArr, 0);
        f("gl generate texture");
        GLES20.glBindTexture(36197, iArr[0]);
        f("gl bind texture");
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        this.f294311x = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        SnsMethodCalculate.markEndTimeMs("setupTexture", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        SnsMethodCalculate.markStartTimeMs("loadShaders", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        boolean z17 = i16 == 0;
        int i17 = z17 ? R.raw.montage_horizontal_vertext_3_to_1 : R.raw.montage_horizontal_vertext_1_to_1;
        Context context = this.f294305r;
        String strA = y.a(context, i17);
        String strA2 = y.a(context, z17 ? R.raw.montage_alpha_shader_3_to_1 : R.raw.montage_alpha_shader_1_to_1);
        SnsMethodCalculate.markStartTimeMs("loadProgram", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, strA);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr2 = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr2, 0);
        if (iArr2[0] != 1) {
            IllegalStateException illegalStateException = new IllegalStateException("load vertex shader:" + GLES20.glGetShaderInfoLog(iGlCreateShader));
            SnsMethodCalculate.markEndTimeMs("loadProgram", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
            throw illegalStateException;
        }
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader2, strA2);
        GLES20.glCompileShader(iGlCreateShader2);
        GLES20.glGetShaderiv(iGlCreateShader2, 35713, iArr2, 0);
        if (iArr2[0] != 1) {
            IllegalStateException illegalStateException2 = new IllegalStateException("load fragment shader:" + GLES20.glGetShaderInfoLog(iGlCreateShader));
            SnsMethodCalculate.markEndTimeMs("loadProgram", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
            throw illegalStateException2;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
        if (iArr2[0] != 1) {
            IllegalStateException illegalStateException3 = new IllegalStateException("link program:" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
            SnsMethodCalculate.markEndTimeMs("loadProgram", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
            throw illegalStateException3;
        }
        GLES20.glDeleteShader(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader2);
        SnsMethodCalculate.markEndTimeMs("loadProgram", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
        this.f294308u = iGlCreateProgram;
        SnsMethodCalculate.markEndTimeMs("loadShaders", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        w.a("AlphaTextureRenderer", "initGLComponents");
        SnsMethodCalculate.markEndTimeMs("initGLComponents", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
    }

    public void f(String str) {
        SnsMethodCalculate.markStartTimeMs("checkOpenGLError", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                SnsMethodCalculate.markEndTimeMs("checkOpenGLError", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
                return;
            }
            w.b("AlphaTextureRenderer", str + ": glError " + GLUtils.getEGLErrorString(iGlGetError));
        }
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("pingFps", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        if (this.D == 0) {
            this.D = System.currentTimeMillis();
        }
        this.E++;
        if (System.currentTimeMillis() - this.D > 1000) {
            w.a("AlphaTextureRenderer", "FPS: " + this.E);
            this.D = System.currentTimeMillis();
            this.E = 0;
        }
        SnsMethodCalculate.markEndTimeMs("pingFps", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SnsMethodCalculate.markStartTimeMs("onFrameAvailable", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        synchronized (this) {
            try {
                Objects.toString(surfaceTexture);
                this.f294313z = true;
                this.A = true;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("onFrameAvailable", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFrameAvailable", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
    }
}
