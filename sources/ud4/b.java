package ud4;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.o;
import um0.i;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f372489a;

    /* renamed from: b, reason: collision with root package name */
    public int f372490b;

    /* renamed from: c, reason: collision with root package name */
    public int f372491c;

    /* renamed from: d, reason: collision with root package name */
    public int f372492d;

    /* renamed from: e, reason: collision with root package name */
    public int f372493e;

    /* renamed from: f, reason: collision with root package name */
    public int f372494f;

    public b(boolean z16) {
        this.f372489a = z16;
        if (z16) {
            int iR = i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "#extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
            this.f372490b = iR;
            this.f372491c = GLES20.glGetAttribLocation(iR, "a_position");
            this.f372492d = GLES20.glGetAttribLocation(this.f372490b, "a_texCoord");
            this.f372493e = GLES20.glGetUniformLocation(this.f372490b, "texture");
            this.f372494f = GLES20.glGetUniformLocation(this.f372490b, "uMatrix");
            GLES20.glTexParameterf(36197, 10241, 9729.0f);
            GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(36197, 10242, 33071.0f);
            GLES20.glTexParameterf(36197, 10243, 33071.0f);
            return;
        }
        int iR2 = i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.f372490b = iR2;
        this.f372491c = GLES20.glGetAttribLocation(iR2, "a_position");
        this.f372492d = GLES20.glGetAttribLocation(this.f372490b, "a_texCoord");
        this.f372493e = GLES20.glGetUniformLocation(this.f372490b, "texture");
        this.f372494f = GLES20.glGetUniformLocation(this.f372490b, "uMatrix");
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 10497.0f);
        GLES20.glTexParameterf(3553, 10243, 10497.0f);
    }

    public final void a(FloatBuffer cubeBuffer, FloatBuffer textureCoordBuff, int i16, float[] transformMatrix) {
        o.g(cubeBuffer, "cubeBuffer");
        o.g(textureCoordBuff, "textureCoordBuff");
        o.g(transformMatrix, "transformMatrix");
        if (this.f372489a) {
            if (i16 != -1) {
                GLES20.glUseProgram(this.f372490b);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, i16);
                GLES20.glUniform1i(this.f372493e, 0);
                GLES20.glUniformMatrix4fv(this.f372494f, 1, false, transformMatrix, 0);
                cubeBuffer.position(0);
                GLES20.glVertexAttribPointer(this.f372491c, 2, 5126, false, 8, (Buffer) cubeBuffer);
                GLES20.glEnableVertexAttribArray(this.f372491c);
                textureCoordBuff.position(0);
                GLES20.glVertexAttribPointer(this.f372492d, 2, 5126, false, 8, (Buffer) textureCoordBuff);
                GLES20.glEnableVertexAttribArray(this.f372492d);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glDisableVertexAttribArray(this.f372491c);
                GLES20.glDisableVertexAttribArray(this.f372492d);
                return;
            }
            return;
        }
        if (i16 == -1 || !GLES20.glIsTexture(i16)) {
            return;
        }
        GLES20.glUseProgram(this.f372490b);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i16);
        GLES20.glUniform1i(this.f372493e, 0);
        GLES20.glUniformMatrix4fv(this.f372494f, 1, false, transformMatrix, 0);
        GLES20.glVertexAttribPointer(this.f372491c, 2, 5126, false, 0, (Buffer) cubeBuffer);
        GLES20.glEnableVertexAttribArray(this.f372491c);
        GLES20.glVertexAttribPointer(this.f372492d, 2, 5126, false, 0, (Buffer) textureCoordBuff);
        GLES20.glEnableVertexAttribArray(this.f372492d);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f372491c);
        GLES20.glDisableVertexAttribArray(this.f372492d);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindTexture(36197, 0);
    }
}
