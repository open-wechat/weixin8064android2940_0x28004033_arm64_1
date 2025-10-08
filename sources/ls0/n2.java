package ls0;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class n2 {

    /* renamed from: a, reason: collision with root package name */
    public int f299851a;

    /* renamed from: b, reason: collision with root package name */
    public int f299852b;

    /* renamed from: c, reason: collision with root package name */
    public int f299853c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f299854d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f299855e;

    public n2() {
        this.f299855e = -1;
        this.f299855e = um0.i.f374260a.r("uniform mat4 uMVPMatrix;\n            uniform float flipY;\n            uniform mat4 uSTMatrix;\n            attribute vec4 aPosition;\n            attribute vec4 aTextureCoord;\n            varying vec2 vTextureCoord;\n            void main() {\n                gl_Position = uMVPMatrix * aPosition * vec4(1.0, flipY, 1.0, 1.0);\n                vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n            }\n            ", "#extension GL_OES_EGL_image_external : require\n            precision highp float;\n            varying vec2 vTextureCoord;\n            uniform samplerExternalOES sTexture;\n            void main() {\n                gl_FragColor = texture2D(sTexture, vTextureCoord);\n            }\n            ");
    }

    public final void a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasMJCaptureSessionPreload", str + ": glError 0x" + Integer.toHexString(iGlGetError), null);
        }
    }

    public final void b(int i16, float[] fArr, int i17, int i18, int i19, int i26, boolean z16) {
        if (this.f299855e == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasMJCaptureSessionPreload", "program is not ready", null);
            return;
        }
        a("draw start");
        int i27 = this.f299855e;
        GLES20.glUseProgram(i27);
        a("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i16);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
        floatBufferAsFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}).position(0);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i27, "aPosition");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) floatBufferAsFloatBuffer);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(i27, "aTextureCoord");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) floatBufferAsFloatBuffer2);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(i27, "uSTMatrix"), 1, false, fArr, 0);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i27, "flipY"), z16 ? -1 : 1);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(i27, "sTexture"), 0);
        a("glViewport");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i27, "uMVPMatrix");
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        if (i17 == i19 && i18 == i26) {
            GLES20.glUniformMatrix4fv(iGlGetUniformLocation, 1, false, fArr2, 0);
        } else {
            float f16 = i19 / i26;
            float f17 = i18;
            float f18 = i17;
            if (f16 > f17 / f18) {
                Matrix.scaleM(fArr2, 0, (f17 / f16) / f18, 1.0f, 1.0f);
            } else {
                Matrix.scaleM(fArr2, 0, 1.0f, (f18 * f16) / f17, 1.0f);
            }
            GLES20.glUniformMatrix4fv(iGlGetUniformLocation, 1, false, fArr2, 0);
        }
        GLES20.glViewport(0, 0, i19, i26);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        a("before glDrawArrays");
        GLES20.glDrawArrays(5, 0, 4);
        a("glDrawArrays");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glBindTexture(36197, 0);
        GLES20.glUseProgram(0);
    }
}
