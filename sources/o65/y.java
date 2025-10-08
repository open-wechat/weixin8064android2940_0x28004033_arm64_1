package o65;

import android.opengl.GLES20;
import com.tencent.tav.decoder.Program;
import com.tencent.tav.decoder.RenderContext;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final FloatBuffer f316986a;

    /* renamed from: b, reason: collision with root package name */
    public final FloatBuffer f316987b;

    /* renamed from: c, reason: collision with root package name */
    public int f316988c;

    /* renamed from: d, reason: collision with root package name */
    public int f316989d;

    /* renamed from: e, reason: collision with root package name */
    public int f316990e;

    /* renamed from: f, reason: collision with root package name */
    public int f316991f;

    public y() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.f316986a = floatBufferAsFloatBuffer;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer2.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.f316987b = floatBufferAsFloatBuffer2;
        int iCreateProgram = Program.createProgram("\n            attribute vec4 aPosition;\n            attribute vec2 aTextureCoord;\n            varying vec2 vTextureCoord;\n            void main() {\n              gl_Position = aPosition;\n              vTextureCoord = aTextureCoord;\n            }\n        ", "\n            precision mediump float;\n            varying vec2 vTextureCoord;\n            uniform sampler2D sTexture;\n            void main() {\n              gl_FragColor = texture2D(sTexture, vTextureCoord);\n            }\n        ");
        this.f316988c = iCreateProgram;
        if (iCreateProgram == 0) {
            new RuntimeException("failed creating program");
        } else {
            this.f316989d = GLES20.glGetAttribLocation(iCreateProgram, "aPosition");
            RenderContext.checkEglError("glGetAttribLocation aPosition");
            if (this.f316989d == -1) {
                new RuntimeException("Could not get attribute location for aPosition");
            } else {
                this.f316990e = GLES20.glGetAttribLocation(this.f316988c, "aTextureCoord");
                RenderContext.checkEglError("glGetAttribLocation aTextureCoord");
                if (this.f316990e == -1) {
                    new RuntimeException("Could not get attribute location for aTextureCoord");
                } else {
                    this.f316991f = GLES20.glGetUniformLocation(this.f316988c, "sTexture");
                    RenderContext.checkEglError("glGetUniformLocation sTexture");
                    if (this.f316991f == -1) {
                        new RuntimeException("Could not get uniform location for sTexture");
                    }
                }
            }
        }
        GLES20.glDisable(3042);
    }
}
