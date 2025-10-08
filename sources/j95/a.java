package j95;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class a extends b {

    /* renamed from: m, reason: collision with root package name */
    public final int f278727m;

    /* renamed from: n, reason: collision with root package name */
    public final int f278728n;

    /* renamed from: o, reason: collision with root package name */
    public final int f278729o;

    /* renamed from: p, reason: collision with root package name */
    public final int f278730p;

    /* renamed from: q, reason: collision with root package name */
    public final int f278731q;

    /* renamed from: r, reason: collision with root package name */
    public final int f278732r;

    /* renamed from: s, reason: collision with root package name */
    public final int f278733s;

    /* renamed from: t, reason: collision with root package name */
    public l95.c f278734t;

    /* renamed from: u, reason: collision with root package name */
    public int f278735u;

    public a(int i16, int i17, int i18, int i19, int i26, int i27, i iVar) {
        super(i16, i17, (i27 & 4) != 0 ? i16 : i18, (i27 & 8) != 0 ? i17 : i19, (i27 & 16) != 0 ? 1 : i26);
        this.f278735u = -1;
        int iA = m95.c.f303663a.a("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D y_texture;\n        uniform sampler2D u_texture;\n        uniform sampler2D v_texture;\n\n        void main () {\n           float r, g, b, y, u, v;\n\n        //We had put the Y values of each pixel to the R,G,B components by GL_LUMINANCE,\n        //that's why we're pulling it from the R component, we could also use G or B\n           y = texture2D(y_texture, v_texCoord).r;\n\n        //We had put the U and V values of each pixel to the A and R,G,B components of the\n        //texture respectively using GL_LUMINANCE_ALPHA. Since U,V bytes are interspread\n        //in the texture, this is probably the fastest way to use them in the shader\n        //GL_LUMINANCE_ALPHA is a luminance/alpha pair, so r correspond to v, and\n        //a correspond to u\n        //NV21 is a VUVU pair\n           v = texture2D(v_texture, v_texCoord).r;\n           u = texture2D(u_texture, v_texCoord).r;\n           u = u - 0.5;\n           v = v - 0.5;\n\n        //The numbers are just YUV to RGB conversion constants\n        //https://en.wikipedia.org/wiki/YUV#Y.E2.80.B2UV420sp_.28NV21.29_to_RGB_conversion_.28Android.29\n           r = y + 1.370705 * v;\n           g = y - 0.337633 * u - 0.698001 * v;\n           b = y + 1.732446 * u;\n\n        //We finally set the RGB color of our pixel\n           gl_FragColor = vec4(r, g, b, 1.0);\n        }\n        ");
        this.f278727m = iA;
        if (iA == 0) {
            m2.e("MicroMsg.MTR.GLRenderProcI420ToRgb", "checkInit, load program failed!", null);
        }
        this.f278729o = GLES20.glGetAttribLocation(iA, "a_position");
        this.f278728n = GLES20.glGetAttribLocation(iA, "a_texCoord");
        this.f278730p = GLES20.glGetUniformLocation(iA, "y_texture");
        this.f278731q = GLES20.glGetUniformLocation(iA, "u_texture");
        this.f278732r = GLES20.glGetUniformLocation(iA, "v_texture");
        this.f278733s = GLES20.glGetUniformLocation(iA, "uMatrix");
    }

    @Override // j95.b
    public void a() {
        super.a();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // j95.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            r10 = this;
            r0 = 16640(0x4100, float:2.3318E-41)
            android.opengl.GLES20.glClear(r0)
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            android.opengl.GLES20.glClearColor(r0, r0, r0, r1)
            int r0 = r10.f278727m
            if (r0 == 0) goto Lcc
            int r1 = r10.f278738c
            if (r1 <= 0) goto Lcc
            int r1 = r10.f278739d
            if (r1 <= 0) goto Lcc
            android.opengl.GLES20.glUseProgram(r0)
            l95.c r0 = r10.f278734t
            r1 = 3553(0xde1, float:4.979E-42)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L90
            r4 = 33984(0x84c0, float:4.7622E-41)
            android.opengl.GLES20.glActiveTexture(r4)
            int r4 = r10.f278735u
            r5 = 0
            if (r4 < 0) goto L31
            android.opengl.GLES20.glBindTexture(r1, r4)
            goto L48
        L31:
            boolean r4 = r0.f296906d
            if (r4 == 0) goto L3e
            l95.d r4 = r0.f296903a
            boolean r6 = r4.f296909b
            if (r6 == 0) goto L3e
            m95.f r4 = r4.f296908a
            goto L3f
        L3e:
            r4 = r5
        L3f:
            if (r4 == 0) goto L48
            m95.a r4 = (m95.a) r4
            int r4 = r4.f303657d
            android.opengl.GLES20.glBindTexture(r1, r4)
        L48:
            int r4 = r10.f278730p
            android.opengl.GLES20.glUniform1i(r4, r3)
            r4 = 33985(0x84c1, float:4.7623E-41)
            android.opengl.GLES20.glActiveTexture(r4)
            boolean r4 = r0.f296906d
            if (r4 == 0) goto L60
            l95.d r4 = r0.f296904b
            boolean r6 = r4.f296909b
            if (r6 == 0) goto L60
            m95.f r4 = r4.f296908a
            goto L61
        L60:
            r4 = r5
        L61:
            if (r4 == 0) goto L6a
            m95.a r4 = (m95.a) r4
            int r4 = r4.f303657d
            android.opengl.GLES20.glBindTexture(r1, r4)
        L6a:
            int r4 = r10.f278731q
            android.opengl.GLES20.glUniform1i(r4, r2)
            r4 = 33986(0x84c2, float:4.7625E-41)
            android.opengl.GLES20.glActiveTexture(r4)
            boolean r4 = r0.f296906d
            if (r4 == 0) goto L81
            l95.d r0 = r0.f296905c
            boolean r4 = r0.f296909b
            if (r4 == 0) goto L81
            m95.f r5 = r0.f296908a
        L81:
            if (r5 == 0) goto L8a
            m95.a r5 = (m95.a) r5
            int r0 = r5.f303657d
            android.opengl.GLES20.glBindTexture(r1, r0)
        L8a:
            int r0 = r10.f278732r
            r4 = 2
            android.opengl.GLES20.glUniform1i(r0, r4)
        L90:
            int r0 = r10.f278733s
            float[] r4 = r10.f278743h
            android.opengl.GLES20.glUniformMatrix4fv(r0, r2, r3, r4, r3)
            java.nio.FloatBuffer r0 = r10.f278742g
            r0.position(r3)
            int r4 = r10.f278729o
            r5 = 2
            r6 = 5126(0x1406, float:7.183E-42)
            r7 = 0
            r8 = 0
            java.nio.FloatBuffer r9 = r10.f278742g
            android.opengl.GLES20.glVertexAttribPointer(r4, r5, r6, r7, r8, r9)
            int r0 = r10.f278729o
            android.opengl.GLES20.glEnableVertexAttribArray(r0)
            java.nio.FloatBuffer r2 = r10.f278741f
            r2.position(r3)
            int r4 = r10.f278728n
            java.nio.FloatBuffer r9 = r10.f278741f
            android.opengl.GLES20.glVertexAttribPointer(r4, r5, r6, r7, r8, r9)
            int r2 = r10.f278728n
            android.opengl.GLES20.glEnableVertexAttribArray(r2)
            r4 = 5
            r5 = 4
            android.opengl.GLES20.glDrawArrays(r4, r3, r5)
            android.opengl.GLES20.glDisableVertexAttribArray(r0)
            android.opengl.GLES20.glDisableVertexAttribArray(r2)
            android.opengl.GLES20.glBindTexture(r1, r3)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j95.a.c():void");
    }
}
