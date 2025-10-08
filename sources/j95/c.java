package j95;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public class c extends b {

    /* renamed from: m, reason: collision with root package name */
    public final int f278748m;

    /* renamed from: n, reason: collision with root package name */
    public final int f278749n;

    /* renamed from: o, reason: collision with root package name */
    public final int f278750o;

    /* renamed from: p, reason: collision with root package name */
    public final int f278751p;

    /* renamed from: q, reason: collision with root package name */
    public final int f278752q;

    /* renamed from: r, reason: collision with root package name */
    public int f278753r;

    /* renamed from: s, reason: collision with root package name */
    public final String f278754s;

    public c(int i16, int i17, int i18, int i19, int i26, int i27, i iVar) {
        super(i16, i17, (i27 & 4) != 0 ? i16 : i18, (i27 & 8) != 0 ? i17 : i19, (i27 & 16) != 0 ? 1 : i26);
        this.f278753r = -1;
        this.f278754s = "MicroMsg.GLTextureRenderProcExternalTexture";
        int iA = m95.c.f303663a.a("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "#extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.f278748m = iA;
        this.f278749n = GLES20.glGetAttribLocation(iA, "a_position");
        this.f278750o = GLES20.glGetAttribLocation(iA, "a_texCoord");
        this.f278751p = GLES20.glGetUniformLocation(iA, "texture");
        this.f278752q = GLES20.glGetUniformLocation(iA, "uMatrix");
    }

    @Override // j95.b
    public void c() {
        int i16 = this.f278753r;
        if (i16 == -1 || !GLES20.glIsTexture(i16)) {
            m2.e(this.f278754s, "draw with invalid texture", null);
            return;
        }
        GLES20.glUseProgram(this.f278748m);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f278753r);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        GLES20.glUniform1i(this.f278751p, 0);
        GLES20.glUniformMatrix4fv(this.f278752q, 1, false, this.f278743h, 0);
        this.f278742g.position(0);
        GLES20.glVertexAttribPointer(this.f278749n, 2, 5126, false, 0, (Buffer) this.f278742g);
        int i17 = this.f278749n;
        GLES20.glEnableVertexAttribArray(i17);
        this.f278741f.position(0);
        GLES20.glVertexAttribPointer(this.f278750o, 2, 5126, false, 0, (Buffer) this.f278741f);
        int i18 = this.f278750o;
        GLES20.glEnableVertexAttribArray(i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glBindTexture(36197, 0);
    }
}
