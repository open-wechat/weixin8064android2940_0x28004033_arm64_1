package g85;

import android.opengl.GLES20;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class a extends b {

    /* renamed from: m, reason: collision with root package name */
    public final int f236766m;

    /* renamed from: n, reason: collision with root package name */
    public final int f236767n;

    /* renamed from: o, reason: collision with root package name */
    public final int f236768o;

    /* renamed from: p, reason: collision with root package name */
    public final int f236769p;

    /* renamed from: q, reason: collision with root package name */
    public final int f236770q;

    /* renamed from: r, reason: collision with root package name */
    public final int f236771r;

    /* renamed from: s, reason: collision with root package name */
    public final int f236772s;

    /* renamed from: t, reason: collision with root package name */
    public i85.c f236773t;

    /* renamed from: u, reason: collision with root package name */
    public int f236774u;

    public a(int i16, int i17, int i18, int i19, int i26, int i27, i iVar) {
        super(i16, i17, (i27 & 4) != 0 ? i16 : i18, (i27 & 8) != 0 ? i17 : i19, (i27 & 16) != 0 ? 1 : i26);
        this.f236774u = -1;
        int iD = l85.c.f296746a.d("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D y_texture;\n        uniform sampler2D u_texture;\n        uniform sampler2D v_texture;\n\n        void main () {\n           float r, g, b, y, u, v;\n\n        //We had put the Y values of each pixel to the R,G,B components by GL_LUMINANCE,\n        //that's why we're pulling it from the R component, we could also use G or B\n           y = texture2D(y_texture, v_texCoord).r;\n\n        //We had put the U and V values of each pixel to the A and R,G,B components of the\n        //texture respectively using GL_LUMINANCE_ALPHA. Since U,V bytes are interspread\n        //in the texture, this is probably the fastest way to use them in the shader\n        //GL_LUMINANCE_ALPHA is a luminance/alpha pair, so r correspond to v, and\n        //a correspond to u\n        //NV21 is a VUVU pair\n           v = texture2D(v_texture, v_texCoord).r;\n           u = texture2D(u_texture, v_texCoord).r;\n           u = u - 0.5;\n           v = v - 0.5;\n\n        //The numbers are just YUV to RGB conversion constants\n        //https://en.wikipedia.org/wiki/YUV#Y.E2.80.B2UV420sp_.28NV21.29_to_RGB_conversion_.28Android.29\n           r = y + 1.370705 * v;\n           g = y - 0.337633 * u - 0.698001 * v;\n           b = y + 1.732446 * u;\n\n        //We finally set the RGB color of our pixel\n           gl_FragColor = vec4(r, g, b, 1.0);\n        }\n        ");
        this.f236766m = iD;
        if (iD == 0) {
            n85.c.f309425a.e("MicroMsg.MTR.GLRenderProcI420ToRgb", "checkInit, load program failed!", new Object[0]);
        }
        this.f236768o = GLES20.glGetAttribLocation(iD, "a_position");
        this.f236767n = GLES20.glGetAttribLocation(iD, "a_texCoord");
        this.f236769p = GLES20.glGetUniformLocation(iD, "y_texture");
        this.f236770q = GLES20.glGetUniformLocation(iD, "u_texture");
        this.f236771r = GLES20.glGetUniformLocation(iD, "v_texture");
        this.f236772s = GLES20.glGetUniformLocation(iD, "uMatrix");
    }

    @Override // g85.b
    public void a() {
        super.a();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // g85.b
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
            int r0 = r10.f236766m
            if (r0 == 0) goto Lcc
            int r1 = r10.f236777c
            if (r1 <= 0) goto Lcc
            int r1 = r10.f236778d
            if (r1 <= 0) goto Lcc
            android.opengl.GLES20.glUseProgram(r0)
            i85.c r0 = r10.f236773t
            r1 = 3553(0xde1, float:4.979E-42)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L90
            r4 = 33984(0x84c0, float:4.7622E-41)
            android.opengl.GLES20.glActiveTexture(r4)
            int r4 = r10.f236774u
            r5 = 0
            if (r4 < 0) goto L31
            android.opengl.GLES20.glBindTexture(r1, r4)
            goto L48
        L31:
            boolean r4 = r0.f268375d
            if (r4 == 0) goto L3e
            i85.d r4 = r0.f268372a
            boolean r6 = r4.f268378b
            if (r6 == 0) goto L3e
            l85.f r4 = r4.f268377a
            goto L3f
        L3e:
            r4 = r5
        L3f:
            if (r4 == 0) goto L48
            int r4 = r4.L()
            android.opengl.GLES20.glBindTexture(r1, r4)
        L48:
            int r4 = r10.f236769p
            android.opengl.GLES20.glUniform1i(r4, r3)
            r4 = 33985(0x84c1, float:4.7623E-41)
            android.opengl.GLES20.glActiveTexture(r4)
            boolean r4 = r0.f268375d
            if (r4 == 0) goto L60
            i85.d r4 = r0.f268373b
            boolean r6 = r4.f268378b
            if (r6 == 0) goto L60
            l85.f r4 = r4.f268377a
            goto L61
        L60:
            r4 = r5
        L61:
            if (r4 == 0) goto L6a
            int r4 = r4.L()
            android.opengl.GLES20.glBindTexture(r1, r4)
        L6a:
            int r4 = r10.f236770q
            android.opengl.GLES20.glUniform1i(r4, r2)
            r4 = 33986(0x84c2, float:4.7625E-41)
            android.opengl.GLES20.glActiveTexture(r4)
            boolean r4 = r0.f268375d
            if (r4 == 0) goto L81
            i85.d r0 = r0.f268374c
            boolean r4 = r0.f268378b
            if (r4 == 0) goto L81
            l85.f r5 = r0.f268377a
        L81:
            if (r5 == 0) goto L8a
            int r0 = r5.L()
            android.opengl.GLES20.glBindTexture(r1, r0)
        L8a:
            int r0 = r10.f236771r
            r4 = 2
            android.opengl.GLES20.glUniform1i(r0, r4)
        L90:
            int r0 = r10.f236772s
            float[] r4 = r10.f236782h
            android.opengl.GLES20.glUniformMatrix4fv(r0, r2, r3, r4, r3)
            java.nio.FloatBuffer r0 = r10.f236781g
            r0.position(r3)
            int r4 = r10.f236768o
            r5 = 2
            r6 = 5126(0x1406, float:7.183E-42)
            r7 = 0
            r8 = 0
            java.nio.FloatBuffer r9 = r10.f236781g
            android.opengl.GLES20.glVertexAttribPointer(r4, r5, r6, r7, r8, r9)
            int r0 = r10.f236768o
            android.opengl.GLES20.glEnableVertexAttribArray(r0)
            java.nio.FloatBuffer r2 = r10.f236780f
            r2.position(r3)
            int r4 = r10.f236767n
            java.nio.FloatBuffer r9 = r10.f236780f
            android.opengl.GLES20.glVertexAttribPointer(r4, r5, r6, r7, r8, r9)
            int r2 = r10.f236767n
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
        throw new UnsupportedOperationException("Method not decompiled: g85.a.c():void");
    }
}
