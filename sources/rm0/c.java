package rm0;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public class c extends a {
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public int H;
    public final String I;

    public /* synthetic */ c(int i16, int i17, int i18, int i19, int i26, int i27, int i28, i iVar) {
        this(i16, i17, (i28 & 4) != 0 ? i16 : i18, (i28 & 8) != 0 ? i17 : i19, (i28 & 16) != 0 ? 1 : i26, (i28 & 32) != 0 ? 1 : i27);
    }

    @Override // rm0.a
    public void n() {
        super.n();
        GLES20.glDeleteProgram(this.C);
    }

    @Override // rm0.a
    public void p() {
        int i16 = this.H;
        if (i16 == -1 || !GLES20.glIsTexture(i16)) {
            m2.e(this.I, "draw with invalid texture", null);
            return;
        }
        GLES20.glUseProgram(this.C);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.H);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        GLES20.glUniform1i(this.F, 0);
        GLES20.glUniformMatrix4fv(this.G, 1, false, this.f346942l, 0);
        this.f346938h.position(0);
        GLES20.glVertexAttribPointer(this.D, 2, 5126, false, 0, (Buffer) this.f346938h);
        int i17 = this.D;
        GLES20.glEnableVertexAttribArray(i17);
        this.f346937g.position(0);
        GLES20.glVertexAttribPointer(this.E, 2, 5126, false, 0, (Buffer) this.f346937g);
        int i18 = this.E;
        GLES20.glEnableVertexAttribArray(i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glBindTexture(36197, 0);
    }

    @Override // rm0.a
    public void r(int i16) {
        this.H = i16;
    }

    public c(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i16, i17, i18, i19, i26, i27);
        this.H = -1;
        this.I = "MicroMsg.GLTextureRenderProcExternalTexture";
        int iR = um0.i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "#extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.C = iR;
        this.D = GLES20.glGetAttribLocation(iR, "a_position");
        this.E = GLES20.glGetAttribLocation(iR, "a_texCoord");
        this.F = GLES20.glGetUniformLocation(iR, "texture");
        this.G = GLES20.glGetUniformLocation(iR, "uMatrix");
    }
}
