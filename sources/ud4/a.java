package ud4;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.FloatBuffer;
import um0.i;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final xm4.c f372476a;

    /* renamed from: b, reason: collision with root package name */
    public int f372477b;

    /* renamed from: c, reason: collision with root package name */
    public int f372478c;

    /* renamed from: d, reason: collision with root package name */
    public int f372479d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f372480e;

    /* renamed from: f, reason: collision with root package name */
    public final int f372481f;

    /* renamed from: g, reason: collision with root package name */
    public final int f372482g;

    /* renamed from: h, reason: collision with root package name */
    public final int f372483h;

    /* renamed from: i, reason: collision with root package name */
    public final int f372484i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f372485j;

    /* renamed from: k, reason: collision with root package name */
    public final float[] f372486k;

    /* renamed from: l, reason: collision with root package name */
    public FloatBuffer f372487l;

    /* renamed from: m, reason: collision with root package name */
    public FloatBuffer f372488m;

    public a() {
        int iR = i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        void main() {\n            gl_Position = a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.f372481f = iR;
        this.f372482g = GLES20.glGetAttribLocation(iR, "a_position");
        this.f372483h = GLES20.glGetAttribLocation(iR, "a_texCoord");
        this.f372484i = GLES20.glGetUniformLocation(iR, "texture");
        GLES20.glGetUniformLocation(iR, "uMatrix");
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 10497.0f);
        GLES20.glTexParameterf(3553, 10243, 10497.0f);
        try {
            this.f372476a = new xm4.c(4);
            m2.j("MicroMsg.VoipSharperRendererProgram", "sifeng sharpen shader create success", null);
        } catch (Exception unused) {
            this.f372476a = null;
            m2.j("MicroMsg.VoipSharperRendererProgram", "sifeng sharpen shader create failed", null);
        }
        this.f372485j = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        this.f372486k = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }
}
