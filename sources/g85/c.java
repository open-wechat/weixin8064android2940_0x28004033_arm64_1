package g85;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import java.nio.Buffer;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public class c extends b {

    /* renamed from: m, reason: collision with root package name */
    public final int f236787m;

    /* renamed from: n, reason: collision with root package name */
    public final int f236788n;

    /* renamed from: o, reason: collision with root package name */
    public final int f236789o;

    /* renamed from: p, reason: collision with root package name */
    public final int f236790p;

    /* renamed from: q, reason: collision with root package name */
    public final int f236791q;

    /* renamed from: r, reason: collision with root package name */
    public int f236792r;

    /* renamed from: s, reason: collision with root package name */
    public final String f236793s;

    public c(int i16, int i17, int i18, int i19, int i26, int i27, i iVar) {
        super(i16, i17, (i27 & 4) != 0 ? i16 : i18, (i27 & 8) != 0 ? i17 : i19, (i27 & 16) != 0 ? 1 : i26);
        this.f236792r = -1;
        this.f236793s = "MicroMsg.GLTextureRenderProcExternalTexture";
        int iD = l85.c.f296746a.d("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "#extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.f236787m = iD;
        this.f236788n = GLES20.glGetAttribLocation(iD, "a_position");
        this.f236789o = GLES20.glGetAttribLocation(iD, "a_texCoord");
        this.f236790p = GLES20.glGetUniformLocation(iD, "texture");
        this.f236791q = GLES20.glGetUniformLocation(iD, "uMatrix");
    }

    @Override // g85.b
    public void c() {
        int i16 = this.f236792r;
        if (i16 == -1 || !GLES20.glIsTexture(i16)) {
            String tag = this.f236793s;
            o.g(tag, "tag");
            n85.c.f309425a.e(tag, "draw with invalid texture", new Object[0]);
            return;
        }
        GLES20.glUseProgram(this.f236787m);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f236792r);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        GLES20.glUniform1i(this.f236790p, 0);
        GLES20.glUniformMatrix4fv(this.f236791q, 1, false, this.f236782h, 0);
        this.f236781g.position(0);
        GLES20.glVertexAttribPointer(this.f236788n, 2, 5126, false, 0, (Buffer) this.f236781g);
        int i17 = this.f236788n;
        GLES20.glEnableVertexAttribArray(i17);
        this.f236780f.position(0);
        GLES20.glVertexAttribPointer(this.f236789o, 2, 5126, false, 0, (Buffer) this.f236780f);
        int i18 = this.f236789o;
        GLES20.glEnableVertexAttribArray(i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glBindTexture(36197, 0);
    }
}
