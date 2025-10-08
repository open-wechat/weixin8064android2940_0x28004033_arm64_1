package cb4;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.tav.decoder.RenderContext;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a */
    public int f21811a;

    /* renamed from: b */
    public int f21812b;

    /* renamed from: c */
    public final int f21813c;

    /* renamed from: d */
    public final int f21814d;

    /* renamed from: e */
    public final int f21815e;

    /* renamed from: f */
    public final int f21816f;

    /* renamed from: g */
    public final int f21817g;

    /* renamed from: h */
    public final int f21818h;

    /* renamed from: i */
    public final int f21819i;

    /* renamed from: j */
    public final int f21820j;

    /* renamed from: k */
    public final int f21821k;

    /* renamed from: l */
    public final int f21822l;

    /* renamed from: m */
    public final float[] f21823m;

    /* renamed from: n */
    public final FloatBuffer f21824n;

    /* renamed from: o */
    public final FloatBuffer f21825o;

    public d() {
        float[] fArr = new float[16];
        this.f21823m = fArr;
        float[] fArr2 = um0.i.f374263d;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        o.f(floatBufferAsFloatBuffer, "asFloatBuffer(...)");
        this.f21824n = floatBufferAsFloatBuffer;
        float[] fArr3 = um0.i.f374262c;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        o.f(floatBufferAsFloatBuffer2, "asFloatBuffer(...)");
        this.f21825o = floatBufferAsFloatBuffer2;
        Matrix.setIdentityM(fArr, 0);
        floatBufferAsFloatBuffer.position(0);
        floatBufferAsFloatBuffer.put(fArr2);
        floatBufferAsFloatBuffer2.position(0);
        floatBufferAsFloatBuffer2.put(fArr3);
        int iR = um0.i.f374260a.r("#version 300 es\n            precision highp float;\n            layout(location = 0) in vec4 a_position;\n            layout(location = 1) in vec2 a_texCoord;\n            uniform mat4 uMatrix;\n            out vec2 v_texCoord;\n            void main() {\n                v_texCoord = a_texCoord;\n                gl_Position = uMatrix * a_position;\n            }\n            ", "#version 300 es\n            precision highp float;\n            layout(location = 0) out vec4 outColor;\n            uniform sampler2D y_texture;\n            uniform sampler2D u_texture;\n            uniform sampler2D v_texture;\n            in vec2 v_texCoord;\n\n            void main() {\n                float r, g, b, y, u, v;\n                ivec2 ySize = textureSize(y_texture, 0);\n                ivec2 uvSize = textureSize(u_texture, 0);\n\n                y = texelFetch(y_texture, ivec2(int(gl_FragCoord.x), int(float(ySize.y) - gl_FragCoord.y)), 0).r;\n                u = texelFetch(u_texture, ivec2(int(gl_FragCoord.x / 2.0), int(float(uvSize.y) - gl_FragCoord.y / 2.0)), 0).r - 0.5;\n                v = texelFetch(v_texture, ivec2(int(gl_FragCoord.x / 2.0), int(float(uvSize.y) - gl_FragCoord.y / 2.0)), 0).r - 0.5;\n\n                r = y + 1.370705 * v;\n                g = y - 0.337633 * u - 0.698001 * v;\n                b = y + 1.732446 * u;\n\n                outColor = vec4(r, g, b, 1.0);\n\n            }\n        ");
        this.f21813c = iR;
        if (iR == 0) {
            r65.b.b("GLRenderProc", "checkInit, load program failed!", new Object[0]);
        }
        this.f21815e = GLES20.glGetAttribLocation(iR, "a_position");
        this.f21814d = 1;
        this.f21816f = GLES20.glGetUniformLocation(iR, "y_texture");
        this.f21817g = GLES20.glGetUniformLocation(iR, "u_texture");
        this.f21818h = GLES20.glGetUniformLocation(iR, "v_texture");
        this.f21819i = GLES20.glGetUniformLocation(iR, "uMatrix");
        this.f21820j = RenderContext.createTexture(3553);
        this.f21821k = RenderContext.createTexture(3553);
        this.f21822l = RenderContext.createTexture(3553);
    }

    public static void a(d dVar, int i16, int i17, int i18, Buffer buffer, int i19, int i26, int i27, Object obj) {
        int i28 = (i27 & 4) != 0 ? 6408 : i18;
        Buffer buffer2 = (i27 & 8) != 0 ? null : buffer;
        int i29 = (i27 & 16) != 0 ? 9729 : i19;
        int i36 = (i27 & 32) != 0 ? 10497 : i26;
        dVar.getClass();
        GLES20.glTexImage2D(3553, 0, i28, i16, i17, 0, i28, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, buffer2);
        float f16 = i29;
        GLES20.glTexParameterf(3553, 10241, f16);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, f16);
        float f17 = i36;
        GLES20.glTexParameterf(3553, 10242, f17);
        GLES20.glTexParameterf(3553, 10243, f17);
    }

    public final void b(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        r65.b.b("GLRenderProc", "gl error " + iGlGetError + ", " + str, new Object[0]);
        throw new RuntimeException("gl error");
    }

    public final void c(ByteBuffer buffer) {
        o.g(buffer, "buffer");
        r65.b.c("GLRenderProc", "render start", new Object[0]);
        GLES20.glViewport(0, 0, this.f21811a, this.f21812b);
        GLES20.glUseProgram(this.f21813c);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.f21820j);
        buffer.position(0);
        a(this, this.f21811a, this.f21812b, 6409, buffer, 0, 0, 48, null);
        GLES20.glUniform1i(this.f21816f, 0);
        b("bind y tex");
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.f21821k);
        buffer.position(this.f21811a * this.f21812b);
        a(this, this.f21811a / 2, this.f21812b / 2, 6409, buffer, 0, 0, 48, null);
        GLES20.glUniform1i(this.f21817g, 1);
        b("bind uv tex");
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.f21822l);
        int i16 = this.f21811a;
        int i17 = this.f21812b;
        buffer.position((i16 * i17) + ((i16 * i17) / 4));
        a(this, this.f21811a / 2, this.f21812b / 2, 6409, buffer, 0, 0, 48, null);
        GLES20.glUniform1i(this.f21818h, 2);
        buffer.position(0);
        GLES20.glUniformMatrix4fv(this.f21819i, 1, false, this.f21823m, 0);
        this.f21825o.position(0);
        GLES20.glVertexAttribPointer(this.f21815e, 2, 5126, false, 0, (Buffer) this.f21825o);
        int i18 = this.f21815e;
        GLES20.glEnableVertexAttribArray(i18);
        this.f21824n.position(0);
        GLES20.glVertexAttribPointer(this.f21814d, 2, 5126, false, 0, (Buffer) this.f21824n);
        int i19 = this.f21814d;
        GLES20.glEnableVertexAttribArray(i19);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glDisableVertexAttribArray(i19);
        GLES20.glBindTexture(3553, 0);
        b("gl draw");
        r65.b.c("GLRenderProc", "render end", new Object[0]);
    }
}
