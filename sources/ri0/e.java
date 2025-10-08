package ri0;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public final class e extends rm0.a {
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public int H;
    public sm0.a I;

    /* renamed from: J, reason: collision with root package name */
    public rm0.e f346145J;

    public e(int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        super(i16, i17, (i28 & 4) != 0 ? i16 : i18, (i28 & 8) != 0 ? i17 : i19, (i28 & 16) != 0 ? 1 : i26, (i28 & 32) != 0 ? 1 : i27);
        this.H = -1;
        int iR = um0.i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.C = iR;
        this.D = GLES20.glGetAttribLocation(iR, "a_position");
        this.E = GLES20.glGetAttribLocation(iR, "a_texCoord");
        this.F = GLES20.glGetUniformLocation(iR, "texture");
        this.G = GLES20.glGetUniformLocation(iR, "uMatrix");
    }

    @Override // rm0.a
    public void f() {
        super.f();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // rm0.a
    public void n() {
        super.n();
        rm0.e eVar = this.f346145J;
        if (eVar != null) {
            eVar.n();
        }
        sm0.a aVar = this.I;
        if (aVar != null) {
            ((a2) aVar).b();
        }
        this.I = null;
        this.f346145J = null;
        GLES20.glDeleteProgram(this.C);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    @Override // rm0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ri0.e.p():void");
    }

    @Override // rm0.a
    public void r(int i16) {
        this.H = i16;
    }
}
