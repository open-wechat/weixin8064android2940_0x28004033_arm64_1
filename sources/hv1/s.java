package hv1;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class s extends rm0.a {
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f265314J;
    public int K;
    public boolean L;
    public float M;
    public final FloatBuffer N;
    public final Rect O;

    public s(int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        super(i16, i17, (i28 & 4) != 0 ? i16 : i18, (i28 & 8) != 0 ? i16 : i19, i26, (i28 & 32) != 0 ? 1 : i27);
        this.K = -1;
        this.O = new Rect();
        int iR = um0.i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D texture;\n        uniform vec4 rect;\n        uniform float radius;\n        uniform int calcRoundCorner;\n\n        void main () {\n            if (calcRoundCorner == 1) {\n                // round corner\n                vec2 bottomLeftCenter = vec2(rect.x + radius, rect.y + radius);\n                vec2 bottomRightCenter = vec2(rect.z - radius, rect.y + radius);\n                vec2 topLeftCenter = vec2(rect.x + radius, rect.w - radius);\n                vec2 topRightCenter = vec2(rect.z - radius, rect.w - radius);\n                if ((gl_FragCoord.x < bottomLeftCenter.x && gl_FragCoord.y < bottomLeftCenter.y && distance(gl_FragCoord.xy, bottomLeftCenter) > radius) ||\n                    (gl_FragCoord.x > bottomRightCenter.x && gl_FragCoord.y < bottomRightCenter.y && distance(gl_FragCoord.xy, bottomRightCenter) > radius) ||\n                    (gl_FragCoord.x < topLeftCenter.x && gl_FragCoord.y > topLeftCenter.y && distance(gl_FragCoord.xy, topLeftCenter) > radius) ||\n                    (gl_FragCoord.x > topRightCenter.x && gl_FragCoord.y > topRightCenter.y && distance(gl_FragCoord.xy, topRightCenter) > radius))  {\n//                   gl_FragColor = vec4(0.95, 0.95, 0.95, 1.0);\n                    discard;\n                } else {\n                   gl_FragColor = vec4(texture2D(texture, v_texCoord).rgb, 1.0);\n                }\n            } else {\n                gl_FragColor = texture2D(texture, v_texCoord);\n            }\n        }\n        ");
        this.C = iR;
        this.D = GLES20.glGetAttribLocation(iR, "a_position");
        this.E = GLES20.glGetAttribLocation(iR, "a_texCoord");
        this.F = GLES20.glGetUniformLocation(iR, "uMatrix");
        this.G = GLES20.glGetUniformLocation(iR, "texture");
        this.H = GLES20.glGetUniformLocation(iR, "rect");
        this.I = GLES20.glGetUniformLocation(iR, "radius");
        this.f265314J = GLES20.glGetUniformLocation(iR, "calcRoundCorner");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder()).asFloatBuffer();
        kotlin.jvm.internal.o.f(floatBufferAsFloatBuffer, "asFloatBuffer(...)");
        this.N = floatBufferAsFloatBuffer;
    }

    @Override // rm0.a
    public void g() {
        super.g();
        FloatBuffer floatBuffer = this.N;
        floatBuffer.position(0);
        Rect rect = this.O;
        floatBuffer.put(rect.left);
        floatBuffer.put(this.f346934d - rect.bottom);
        floatBuffer.put(rect.right);
        floatBuffer.put(this.f346934d - rect.top);
    }

    @Override // rm0.a
    public void p() {
        if (this.K == -1) {
            return;
        }
        Rect rect = this.O;
        GLES20.glViewport(rect.left, this.f346934d - rect.bottom, rect.width(), rect.height());
        GLES20.glUseProgram(this.C);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.K);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glUniform1i(this.G, 0);
        GLES20.glUniformMatrix4fv(this.F, 1, false, this.f346942l, 0);
        this.f346938h.position(0);
        GLES20.glVertexAttribPointer(this.D, 2, 5126, false, 0, (Buffer) this.f346938h);
        int i16 = this.D;
        GLES20.glEnableVertexAttribArray(i16);
        this.f346937g.position(0);
        GLES20.glVertexAttribPointer(this.E, 2, 5126, false, 0, (Buffer) this.f346937g);
        int i17 = this.E;
        GLES20.glEnableVertexAttribArray(i17);
        FloatBuffer floatBuffer = this.N;
        floatBuffer.position(0);
        GLES20.glUniform4fv(this.H, 1, floatBuffer);
        GLES20.glUniform1f(this.I, this.M);
        GLES20.glUniform1i(this.f265314J, this.L ? 1 : 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i16);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glBindTexture(3553, 0);
        GLES20.glFinish();
    }

    @Override // rm0.a
    public void r(int i16) {
        this.K = i16;
    }
}
