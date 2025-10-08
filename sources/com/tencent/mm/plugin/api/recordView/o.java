package com.tencent.mm.plugin.api.recordView;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.SystemClock;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public class o implements GLSurfaceView.Renderer {

    /* renamed from: x, reason: collision with root package name */
    public static final float[] f70437x = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: y, reason: collision with root package name */
    public static final float[] f70438y = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f70445g;

    /* renamed from: h, reason: collision with root package name */
    public ByteBuffer f70446h;

    /* renamed from: i, reason: collision with root package name */
    public int f70447i;

    /* renamed from: j, reason: collision with root package name */
    public int f70448j;

    /* renamed from: k, reason: collision with root package name */
    public int f70449k;

    /* renamed from: l, reason: collision with root package name */
    public int f70450l;

    /* renamed from: m, reason: collision with root package name */
    public int f70451m;

    /* renamed from: n, reason: collision with root package name */
    public int f70452n;

    /* renamed from: o, reason: collision with root package name */
    public int f70453o;

    /* renamed from: p, reason: collision with root package name */
    public int f70454p;

    /* renamed from: q, reason: collision with root package name */
    public FloatBuffer f70455q;

    /* renamed from: r, reason: collision with root package name */
    public FloatBuffer f70456r;

    /* renamed from: t, reason: collision with root package name */
    public int f70458t;

    /* renamed from: u, reason: collision with root package name */
    public final int f70459u;

    /* renamed from: v, reason: collision with root package name */
    public final int f70460v;

    /* renamed from: w, reason: collision with root package name */
    public ByteBuffer f70461w;

    /* renamed from: a, reason: collision with root package name */
    public int f70439a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f70440b = 0;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f70441c = null;

    /* renamed from: d, reason: collision with root package name */
    public int f70442d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f70443e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f70444f = 0;

    /* renamed from: s, reason: collision with root package name */
    public final float[] f70457s = new float[16];

    public o(int i16, int i17, int i18, int i19) {
        Arrays.copyOf(f70438y, 8);
        this.f70458t = 0;
        this.f70459u = 0;
        this.f70460v = 0;
        this.f70461w = null;
        int iA = e.a();
        this.f70459u = iA;
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i26 = iArr[0];
        if (i26 == 0) {
            m2.e("MicroMsg.MMSightCameraGLUtil", "gen frame buffer error", null);
            i26 = 0;
        }
        this.f70460v = i26;
        GLES20.glBindFramebuffer(36160, i26);
        GLES20.glBindTexture(3553, iA);
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i18, i19, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iA, 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glViewport(0, 0, i18, i19);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (this.f70461w == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        if (this.f70449k != 0 && this.f70447i != -1 && this.f70448j != -1 && this.f70442d > 0 && this.f70443e > 0 && this.f70441c != null) {
            GLES20.glBindFramebuffer(36160, this.f70460v);
            int i16 = this.f70459u;
            GLES20.glBindTexture(3553, i16);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, this.f70439a, this.f70440b, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i16, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glViewport(0, 0, this.f70439a, this.f70440b);
            GLES20.glUseProgram(this.f70449k);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f70447i);
            GLES20.glTexImage2D(3553, 0, 6409, this.f70442d, this.f70443e, 0, 6409, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f70445g);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glUniform1i(this.f70452n, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.f70448j);
            GLES20.glTexImage2D(3553, 0, 6410, this.f70442d / 2, this.f70443e / 2, 0, 6410, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f70446h);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glUniform1i(this.f70453o, 1);
            float[] fArr = this.f70457s;
            Matrix.setIdentityM(fArr, 0);
            int i17 = this.f70444f;
            int i18 = this.f70458t;
            if (i18 == 90 || i18 == 270) {
                i17 = (((i17 - i18) + v2helper.VOIP_ENC_HEIGHT_LV1) + 180) % v2helper.VOIP_ENC_HEIGHT_LV1;
            }
            Matrix.setRotateM(this.f70457s, 0, i17, 0.0f, 0.0f, -1.0f);
            int i19 = this.f70444f;
            if (i19 == 90 || i19 == 270) {
                Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            } else {
                Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
            }
            GLES20.glUniformMatrix4fv(this.f70454p, 1, false, fArr, 0);
            this.f70455q.position(0);
            GLES20.glVertexAttribPointer(this.f70451m, 2, 5126, false, 0, (Buffer) this.f70455q);
            GLES20.glEnableVertexAttribArray(this.f70451m);
            this.f70456r.position(0);
            GLES20.glVertexAttribPointer(this.f70450l, 2, 5126, false, 0, (Buffer) this.f70456r);
            GLES20.glEnableVertexAttribArray(this.f70450l);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f70451m);
            GLES20.glDisableVertexAttribArray(this.f70450l);
            GLES20.glBindTexture(3553, 0);
            GLES20.glFinish();
            this.f70461w.position(0);
            GLES20.glReadPixels(0, 0, this.f70439a, this.f70440b, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f70461w);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glUseProgram(0);
        }
        SystemClock.elapsedRealtime();
        SystemClock.elapsedRealtime();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        m2.j("MicroMsg.YUVDateRenderToRGBBufferRenderer", "onSurfaceChanged, surfaceWidth: %s, height: %s this %s", Integer.valueOf(i16), Integer.valueOf(i17), this);
        if (i16 == this.f70439a && i17 == this.f70440b) {
            return;
        }
        m2.j("MicroMsg.YUVDateRenderToRGBBufferRenderer", "onSurfaceChanged change viewpoint", null);
        GLES20.glViewport(0, 0, i16, i17);
        this.f70439a = i16;
        this.f70440b = i17;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        m2.j("MicroMsg.YUVDateRenderToRGBBufferRenderer", "onSurfaceCreated this %s", this);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glDisable(2929);
        int iC = e.c("attribute vec4 a_position;                         \nattribute vec2 a_texCoord;                         \nvarying vec2 v_texCoord;                           \nuniform mat4 uMatrix;                              \nvoid main() {                                      \n   gl_Position = uMatrix * a_position;             \n   v_texCoord = a_texCoord;                        \n}                                                  \n", "#ifdef GL_ES                                       \nprecision highp float;                             \n#endif                                             \nvarying vec2 v_texCoord;                           \nuniform sampler2D y_texture;                       \nuniform sampler2D uv_texture;                      \nvoid main (void) {                                 \n   float r, g, b, y, u, v;                         \n   y = texture2D(y_texture, v_texCoord).r;         \n   u = texture2D(uv_texture, v_texCoord).a;        \n   v = texture2D(uv_texture, v_texCoord).r;        \n   u = u - 0.5;                                    \n   v = v - 0.5;                                    \n   r = y + 1.370705 * v;                           \n   g = y - 0.337633 * u - 0.698001 * v;            \n   b = y + 1.732446 * u;                           \n   gl_FragColor = vec4(r, g, b, 1.0);              \n}                                                  \n");
        this.f70449k = iC;
        if (iC == 0) {
            m2.e("MicroMsg.YUVDateRenderToRGBBufferRenderer", "onSurfaceCreated, load program failed!", null);
        }
        this.f70451m = GLES20.glGetAttribLocation(this.f70449k, "a_position");
        this.f70450l = GLES20.glGetAttribLocation(this.f70449k, "a_texCoord");
        this.f70452n = GLES20.glGetUniformLocation(this.f70449k, "y_texture");
        this.f70453o = GLES20.glGetUniformLocation(this.f70449k, "uv_texture");
        this.f70454p = GLES20.glGetUniformLocation(this.f70449k, "uMatrix");
        this.f70447i = e.a();
        this.f70448j = e.a();
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f70455q = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f70437x);
        this.f70455q.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f70456r = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f70438y);
        this.f70456r.position(0);
        m2.j("MicroMsg.YUVDateRenderToRGBBufferRenderer", "onSurfaceCreated, yTextureId: %s, uvTextureId: %s this %s", Integer.valueOf(this.f70447i), Integer.valueOf(this.f70448j), this);
    }
}
