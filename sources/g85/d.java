package g85;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import java.nio.Buffer;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public class d extends b {

    /* renamed from: m, reason: collision with root package name */
    public final int f236794m;

    /* renamed from: n, reason: collision with root package name */
    public final int f236795n;

    /* renamed from: o, reason: collision with root package name */
    public final int f236796o;

    /* renamed from: p, reason: collision with root package name */
    public final int f236797p;

    /* renamed from: q, reason: collision with root package name */
    public final int f236798q;

    /* renamed from: r, reason: collision with root package name */
    public int f236799r;

    public d(int i16, int i17, int i18, int i19, int i26, int i27, i iVar) {
        super(i16, i17, (i27 & 4) != 0 ? i16 : i18, (i27 & 8) != 0 ? i17 : i19, (i27 & 16) != 0 ? 1 : i26);
        this.f236799r = -1;
        int iD = l85.c.f296746a.d("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.f236794m = iD;
        this.f236795n = GLES20.glGetAttribLocation(iD, "a_position");
        this.f236796o = GLES20.glGetAttribLocation(iD, "a_texCoord");
        this.f236797p = GLES20.glGetUniformLocation(iD, "texture");
        this.f236798q = GLES20.glGetUniformLocation(iD, "uMatrix");
    }

    @Override // g85.b
    public void c() {
        int i16 = this.f236799r;
        if (i16 == -1 || !GLES20.glIsTexture(i16)) {
            return;
        }
        GLES20.glUseProgram(this.f236794m);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.f236799r);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 10497.0f);
        GLES20.glTexParameterf(3553, 10243, 10497.0f);
        GLES20.glUniform1i(this.f236797p, 0);
        GLES20.glUniformMatrix4fv(this.f236798q, 1, false, this.f236782h, 0);
        this.f236781g.position(0);
        GLES20.glVertexAttribPointer(this.f236795n, 2, 5126, false, 0, (Buffer) this.f236781g);
        int i17 = this.f236795n;
        GLES20.glEnableVertexAttribArray(i17);
        this.f236780f.position(0);
        GLES20.glVertexAttribPointer(this.f236796o, 2, 5126, false, 0, (Buffer) this.f236780f);
        int i18 = this.f236796o;
        GLES20.glEnableVertexAttribArray(i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindTexture(36197, 0);
    }
}
