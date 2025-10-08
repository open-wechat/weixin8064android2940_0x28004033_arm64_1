package ri0;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class f1 extends rm0.a {
    public final String C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f346154J;
    public final int K;
    public final int L;
    public final int M;
    public final oh5.g N;
    public final oh5.g O;
    public int P;
    public int Q;
    public int R;
    public final oh5.g S;
    public final oh5.g T;

    /* JADX WARN: Illegal instructions before constructor call */
    public f1(int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        i18 = (i28 & 4) != 0 ? i16 : i18;
        i19 = (i28 & 8) != 0 ? i17 : i19;
        super(i16, i17, i18, i19, (i28 & 16) != 0 ? 2 : i26, (i28 & 32) != 0 ? 6 : i27);
        this.C = "LiveScreenShareRenderProc";
        this.N = oh5.h.a(e1.f346149d);
        this.O = oh5.h.a(c1.f346136d);
        um0.g gVar = um0.i.f374260a;
        int iR = gVar.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "#extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.D = iR;
        this.E = GLES20.glGetAttribLocation(iR, "a_position");
        this.F = GLES20.glGetAttribLocation(iR, "a_texCoord");
        this.G = GLES20.glGetUniformLocation(iR, "texture");
        this.H = GLES20.glGetUniformLocation(iR, "uMatrix");
        int iR2 = gVar.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.I = iR2;
        this.f346154J = GLES20.glGetAttribLocation(iR2, "a_position");
        this.K = GLES20.glGetAttribLocation(iR2, "a_texCoord");
        this.L = GLES20.glGetUniformLocation(iR2, "texture");
        this.M = GLES20.glGetUniformLocation(iR2, "uMatrix");
        this.Q = -1;
        this.R = -1;
        this.S = oh5.h.a(new b1(i18, i19, i16, i17));
        this.T = oh5.h.a(new d1(i18, i19, i16, i17));
    }

    public final FloatBuffer A() {
        return (FloatBuffer) ((oh5.n) this.O).getValue();
    }

    public final a1 B() {
        return (a1) ((oh5.n) this.T).getValue();
    }

    public final String C() {
        return "drawSize:(" + k() + "),textureSize:(" + l() + "),inputTextureBg:" + this.Q + ",bgViewPortMeta:" + z() + ",inputTextureFg:" + this.R + ",fgViewPortMeta:" + B();
    }

    public final FloatBuffer D() {
        return (FloatBuffer) ((oh5.n) this.N).getValue();
    }

    @Override // rm0.a
    public void g() {
        super.g();
        int i16 = this.P;
        if (i16 > 0) {
            this.P = i16 - 1;
            StringBuilder sb6 = new StringBuilder("cubeBufferOes:[");
            FloatBuffer floatBuffer = this.f346938h;
            sb6.append(floatBuffer.get(0));
            sb6.append(", ");
            sb6.append(floatBuffer.get(1));
            sb6.append(" \n ");
            sb6.append(floatBuffer.get(2));
            sb6.append(", ");
            sb6.append(floatBuffer.get(3));
            sb6.append(" \n ");
            sb6.append(floatBuffer.get(4));
            sb6.append(", ");
            sb6.append(floatBuffer.get(5));
            sb6.append(" \n ");
            sb6.append(floatBuffer.get(6));
            sb6.append(", ");
            sb6.append(floatBuffer.get(7));
            sb6.append("]\ntextureCoordBuffOes:[");
            FloatBuffer floatBuffer2 = this.f346937g;
            sb6.append(floatBuffer2.get(0));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(1));
            sb6.append(" \n ");
            sb6.append(floatBuffer2.get(2));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(3));
            sb6.append(" \n ");
            sb6.append(floatBuffer2.get(4));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(5));
            sb6.append(" \n ");
            sb6.append(floatBuffer2.get(6));
            sb6.append(", ");
            sb6.append(floatBuffer2.get(7));
            sb6.append("]\ncubeBuffer2D:[");
            sb6.append(A().get(0));
            sb6.append(", ");
            sb6.append(A().get(1));
            sb6.append(" \n ");
            sb6.append(A().get(2));
            sb6.append(", ");
            sb6.append(A().get(3));
            sb6.append(" \n ");
            sb6.append(A().get(4));
            sb6.append(", ");
            sb6.append(A().get(5));
            sb6.append(" \n ");
            sb6.append(A().get(6));
            sb6.append(", ");
            sb6.append(A().get(7));
            sb6.append("]\ntextureCoordBuff2D:[");
            sb6.append(D().get(0));
            sb6.append(", ");
            sb6.append(D().get(1));
            sb6.append(" \n ");
            sb6.append(D().get(2));
            sb6.append(", ");
            sb6.append(D().get(3));
            sb6.append(" \n ");
            sb6.append(D().get(4));
            sb6.append(", ");
            sb6.append(D().get(5));
            sb6.append(" \n ");
            sb6.append(D().get(6));
            sb6.append(", ");
            sb6.append(D().get(7));
            sb6.append("]\nmirror:");
            sb6.append(this.f346946p);
            sb6.append(",transformMatrix:");
            sb6.append(this.f346942l);
            sb6.append(" \n");
            m2.j(this.C, sb6.toString(), null);
        }
    }

    @Override // rm0.a
    public void m() {
        boolean z16 = this.f346945o;
        FloatBuffer floatBuffer = this.f346937g;
        if (z16) {
            floatBuffer.position(0);
            floatBuffer.put(um0.i.f374264e);
            floatBuffer.position(0);
        } else {
            floatBuffer.position(0);
            floatBuffer.put(um0.i.f374263d);
            floatBuffer.position(0);
        }
        FloatBuffer floatBuffer2 = this.f346938h;
        floatBuffer2.position(0);
        float[] fArr = um0.i.f374262c;
        floatBuffer2.put(fArr);
        floatBuffer2.position(0);
        D().position(0);
        D().put(tm0.b.f365755a.a(2, B().f346109e, B().f346110f, this.A, this.B, this.f346944n, B().f346107c, B().f346108d, null));
        D().position(0);
        A().position(0);
        A().put(fArr);
        A().position(0);
    }

    @Override // rm0.a
    public void p() {
        int i16 = this.Q;
        if (i16 == -1 || this.R == -1) {
            if (i16 != -1) {
                y(i16);
                return;
            }
            int i17 = this.R;
            if (i17 != -1) {
                x(i17);
                return;
            }
            return;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        y(this.Q);
        x(this.R);
        GLES20.glDisable(3042);
    }

    @Override // rm0.a
    public void s(int i16) {
        this.f346944n = i16;
    }

    public final void x(int i16) {
        GLES20.glViewport(B().f346105a, B().f346106b, B().f346107c, B().f346108d);
        GLES20.glUseProgram(this.I);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i16);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glUniform1i(this.L, 0);
        GLES20.glUniformMatrix4fv(this.M, 1, false, this.f346942l, 0);
        A().position(0);
        GLES20.glVertexAttribPointer(this.f346154J, 2, 5126, false, 0, (Buffer) A());
        int i17 = this.f346154J;
        GLES20.glEnableVertexAttribArray(i17);
        D().position(0);
        GLES20.glVertexAttribPointer(this.K, 2, 5126, false, 0, (Buffer) D());
        int i18 = this.K;
        GLES20.glEnableVertexAttribArray(i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glBindTexture(3553, 0);
    }

    public final void y(int i16) {
        GLES20.glViewport(z().f346105a, z().f346106b, z().f346107c, z().f346108d);
        GLES20.glUseProgram(this.D);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i16);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        GLES20.glUniform1i(this.G, 0);
        GLES20.glUniformMatrix4fv(this.H, 1, false, this.f346942l, 0);
        this.f346938h.position(0);
        GLES20.glVertexAttribPointer(this.E, 2, 5126, false, 0, (Buffer) this.f346938h);
        int i17 = this.E;
        GLES20.glEnableVertexAttribArray(i17);
        this.f346937g.position(0);
        GLES20.glVertexAttribPointer(this.F, 2, 5126, false, 0, (Buffer) this.f346937g);
        int i18 = this.F;
        GLES20.glEnableVertexAttribArray(i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glBindTexture(36197, 0);
    }

    public final a1 z() {
        return (a1) ((oh5.n) this.S).getValue();
    }
}
