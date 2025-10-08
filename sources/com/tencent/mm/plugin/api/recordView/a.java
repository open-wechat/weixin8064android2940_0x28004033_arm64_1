package com.tencent.mm.plugin.api.recordView;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public class a implements GLSurfaceView.Renderer {

    /* renamed from: h */
    public static final float[] f70385h = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: i */
    public static final float[] f70386i = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: a */
    public int f70387a = 0;

    /* renamed from: b */
    public int f70388b = 0;

    /* renamed from: c */
    public int f70389c;

    /* renamed from: d */
    public int f70390d;

    /* renamed from: e */
    public int f70391e;

    /* renamed from: f */
    public FloatBuffer f70392f;

    /* renamed from: g */
    public FloatBuffer f70393g;

    public a() {
        Arrays.copyOf(f70386i, 8);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceChanged, surfaceWidth: %s, height: %s this %s", Integer.valueOf(i16), Integer.valueOf(i17), this);
        if (i16 == this.f70387a && i17 == this.f70388b) {
            return;
        }
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceChanged change viewpoint", null);
        GLES20.glViewport(0, 0, i16, i17);
        this.f70387a = i16;
        this.f70388b = i17;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceCreated this %s", this);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glDisable(2929);
        int iC = e.c("attribute vec4 a_position;                         \nattribute vec2 a_texCoord;                         \nvarying vec2 v_texCoord;                           \nuniform mat4 uMatrix;                              \nvoid main() {                                      \n   gl_Position = uMatrix * a_position;             \n   v_texCoord = a_texCoord;                        \n}                                                  \n", "#ifdef GL_ES                                       \nprecision highp float;                             \n#endif                                             \nvarying vec2 v_texCoord;                           \nuniform sampler2D y_texture;                       \nuniform sampler2D uv_texture;                      \nvoid main (void) {                                 \n   float r, g, b, y, u, v;                         \n   y = texture2D(y_texture, v_texCoord).r;         \n   u = texture2D(uv_texture, v_texCoord).a;        \n   v = texture2D(uv_texture, v_texCoord).r;        \n   u = u - 0.5;                                    \n   v = v - 0.5;                                    \n   r = y + 1.370705 * v;                           \n   g = y - 0.337633 * u - 0.698001 * v;            \n   b = y + 1.732446 * u;                           \n   gl_FragColor = vec4(r, g, b, 1.0);              \n}                                                  \n");
        this.f70391e = iC;
        if (iC == 0) {
            m2.e("MicroMsg.MMSightCameraGLRenderer", "onSurfaceCreated, load program failed!", null);
        }
        GLES20.glGetAttribLocation(this.f70391e, "a_position");
        GLES20.glGetAttribLocation(this.f70391e, "a_texCoord");
        GLES20.glGetUniformLocation(this.f70391e, "y_texture");
        GLES20.glGetUniformLocation(this.f70391e, "uv_texture");
        GLES20.glGetUniformLocation(this.f70391e, "uMatrix");
        this.f70389c = e.a();
        this.f70390d = e.a();
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f70392f = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f70385h);
        this.f70392f.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f70393g = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f70386i);
        this.f70393g.position(0);
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceCreated, yTextureId: %s, uvTextureId: %s this %s", Integer.valueOf(this.f70389c), Integer.valueOf(this.f70390d), this);
    }
}
