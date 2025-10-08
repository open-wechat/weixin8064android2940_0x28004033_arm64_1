package ud4;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import java.nio.ByteBuffer;
import um0.i;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f372497a;

    /* renamed from: b, reason: collision with root package name */
    public int f372498b;

    /* renamed from: c, reason: collision with root package name */
    public int f372499c;

    /* renamed from: d, reason: collision with root package name */
    public lm0.c f372500d;

    /* renamed from: e, reason: collision with root package name */
    public lm0.c f372501e;

    /* renamed from: f, reason: collision with root package name */
    public lm0.c f372502f;

    /* renamed from: g, reason: collision with root package name */
    public int f372503g;

    /* renamed from: h, reason: collision with root package name */
    public int f372504h;

    /* renamed from: i, reason: collision with root package name */
    public int f372505i;

    /* renamed from: j, reason: collision with root package name */
    public int f372506j;

    /* renamed from: k, reason: collision with root package name */
    public ByteBuffer f372507k;

    /* renamed from: l, reason: collision with root package name */
    public ByteBuffer f372508l;

    /* renamed from: m, reason: collision with root package name */
    public ByteBuffer f372509m;

    /* renamed from: n, reason: collision with root package name */
    public int f372510n;

    public d() {
        int iR = i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n                precision highp float;\n                uniform sampler2D samplerY;\n                uniform sampler2D samplerU;\n                uniform sampler2D samplerV;\n                varying vec2 v_texCoord;\n                void main() {\n                  vec4 c = vec4((texture2D(samplerY, v_texCoord).r - 16./255.) * 1.164);\n                  vec4 U; vec4 V;\n                  U = vec4(texture2D(samplerU, v_texCoord).r - 128./255.);\n                  V = vec4(texture2D(samplerV, v_texCoord).r - 128./255.);\n                  c += V * vec4(1.596, -0.813, 0, 0);\n                  c += U * vec4(0, -0.392, 2.017, 0);\n                  c.a = 1.0;\n                  gl_FragColor = c;\n                }\n            ");
        this.f372497a = iR;
        this.f372498b = GLES20.glGetAttribLocation(iR, "a_position");
        this.f372499c = GLES20.glGetAttribLocation(this.f372497a, "a_texCoord");
        this.f372503g = GLES20.glGetUniformLocation(this.f372497a, "samplerY");
        this.f372504h = GLES20.glGetUniformLocation(this.f372497a, "samplerU");
        this.f372505i = GLES20.glGetUniformLocation(this.f372497a, "samplerV");
        this.f372506j = GLES20.glGetUniformLocation(this.f372497a, "uMatrix");
        this.f372500d = lm0.b.b(true, 14L);
        this.f372501e = lm0.b.b(true, 14L);
        this.f372502f = lm0.b.b(true, 14L);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
    }
}
