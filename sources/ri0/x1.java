package ri0;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.xeffect.IWeJsonMessageCallback;

/* loaded from: classes13.dex */
public final class x1 {

    /* renamed from: a */
    public final boolean f346269a;

    /* renamed from: b */
    public lm0.c f346270b;

    /* renamed from: c */
    public volatile c f346271c;

    /* renamed from: d */
    public final rm0.e f346272d;

    /* renamed from: e */
    public final int f346273e;

    /* renamed from: f */
    public int f346274f;

    /* renamed from: g */
    public int f346275g;

    /* renamed from: h */
    public boolean f346276h;

    /* renamed from: i */
    public IWeJsonMessageCallback f346277i;

    /* renamed from: j */
    public wm4.v0 f346278j;

    /* renamed from: k */
    public wm4.t0 f346279k;

    /* renamed from: l */
    public wm4.u0 f346280l;

    /* renamed from: m */
    public wm4.p0 f346281m;

    /* renamed from: n */
    public wm4.q0 f346282n;

    public x1(boolean z16) {
        this.f346269a = z16;
        int iR = um0.i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        void main() {\n            gl_Position = a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "#extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.f346273e = iR;
        GLES20.glGetAttribLocation(iR, "a_position");
        GLES20.glGetAttribLocation(iR, "a_texCoord");
        GLES20.glGetUniformLocation(iR, "texture");
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        if (this.f346272d == null) {
            this.f346272d = new rm0.e(0, 0, 0, 0, 2, 0, 32, null);
        }
    }
}
