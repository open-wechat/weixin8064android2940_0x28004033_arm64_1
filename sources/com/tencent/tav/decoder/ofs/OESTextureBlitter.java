package com.tencent.tav.decoder.ofs;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import com.google.android.gms.gcm.Task;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.Program;
import com.tencent.tav.decoder.RenderContext;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class OESTextureBlitter {
    private static final int FLOAT_SIZE_BYTES = 4;
    private static final String FRAGMENT_SHADER_OES = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTextureOES;\nvoid main() {\n  gl_FragColor = texture2D(sTextureOES, vTextureCoord);\n}\n";
    private static final String FRAGMENT_SHADER_OES_LUT = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTextureOES;\nuniform sampler2D lookupTexture;\nvoid main() {\n  vec4 textureColor = texture2D(sTextureOES, vTextureCoord);\n     textureColor.b = clamp(textureColor.b, 0.0, 1.0);\n     textureColor.r = clamp(textureColor.r, 0.0, 1.0);\n     textureColor.g = clamp(textureColor.g, 0.0, 1.0);\n     highp float blueColor = textureColor.b * 63.0;\n\n     highp vec2 pointQuad1;\n     pointQuad1.y = floor(floor(blueColor) / 8.0);\n     pointQuad1.x = floor(blueColor) - (pointQuad1.y * 8.0);\n\n     highp vec2 pointQuad2;\n     pointQuad2.y = floor(ceil(blueColor) / 8.0);\n     pointQuad2.x = ceil(blueColor) - (pointQuad2.y * 8.0);\n\n     highp vec2 texPoint1;\n     texPoint1.x = (pointQuad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint1.y = (pointQuad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n     highp vec2 texPoint2;\n     texPoint2.x = (pointQuad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint2.y = (pointQuad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n     lowp vec4 newColor1 = texture2D(lookupTexture, texPoint1);\n     lowp vec4 newColor2 = texture2D(lookupTexture, texPoint2);\n\n     lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n     textureColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), 1.0);\n  gl_FragColor = textureColor;\n}\n";
    private static final int TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
    private static final int TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 20;
    private static final int TRIANGLE_VERTICES_DATA_UV_OFFSET = 3;
    private static final String VERTEX_SHADER = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nuniform mat4 uSTMatrix;\nuniform mat4 uMVPMatrix;\nvarying vec2 vTextureCoord;\nvoid main() {\n   gl_Position = uMVPMatrix * aPosition;\n   vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    private static final float[] sVerticesData = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    private int aPositionHandle;
    private int aTextureCoordHandle;
    private Bitmap lutBitmap;
    private int mvpMatrixHandle;
    protected int program;
    private int stMatrixHandle;
    private final FloatBuffer triangleVertices;
    private int lookupTextureHandle = -1;
    private int lookupTextureId = -1;
    private float[] mvpMatrix = new float[16];
    private final int[] shaderIndexes = new int[2];
    private int frameBuffer = -1;
    private final int[] defaultViewport = new int[4];

    public OESTextureBlitter() {
        float[] fArr = sVerticesData;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.triangleVertices = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        Matrix.setIdentityM(this.mvpMatrix, 0);
    }

    private void initFrameBuffer() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        this.frameBuffer = iArr[0];
    }

    private boolean isUseLut() {
        return this.lookupTextureId > -1;
    }

    public void applyScale(float f16) {
        Matrix.scaleM(this.mvpMatrix, 0, f16, f16, f16);
    }

    public void blitTo(TextureInfo textureInfo, float[] fArr, int i16) {
        blitTo(textureInfo, fArr, i16, textureInfo.width, textureInfo.height);
    }

    public void finishDraw(TextureInfo textureInfo) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(textureInfo.textureType, 0);
    }

    public void initShaders(String str, String str2) {
        int iCreateProgram = Program.createProgram(str, str2, this.shaderIndexes);
        this.program = iCreateProgram;
        if (iCreateProgram == 0) {
            new RuntimeException("failed creating program");
            return;
        }
        this.aPositionHandle = GLES20.glGetAttribLocation(iCreateProgram, "aPosition");
        RenderContext.checkEglError("glGetAttribLocation aPosition");
        if (this.aPositionHandle == -1) {
            new RuntimeException("Could not get attribute location for aPosition");
            return;
        }
        this.aTextureCoordHandle = GLES20.glGetAttribLocation(this.program, "aTextureCoord");
        RenderContext.checkEglError("glGetAttribLocation aTextureCoord");
        if (this.aTextureCoordHandle == -1) {
            new RuntimeException("Could not get attribute location for aTextureCoord");
            return;
        }
        this.mvpMatrixHandle = GLES20.glGetUniformLocation(this.program, "uMVPMatrix");
        RenderContext.checkEglError("glGetUniformLocation uMVPMatrix");
        if (this.mvpMatrixHandle == -1) {
            new RuntimeException("Could not get uniform location for uMVPMatrix");
            return;
        }
        this.stMatrixHandle = GLES20.glGetUniformLocation(this.program, "uSTMatrix");
        RenderContext.checkEglError("glGetUniformLocation uSTMatrix");
        if (this.stMatrixHandle == -1) {
            new RuntimeException("Could not get uniform location for uSTMatrix");
        } else {
            this.lookupTextureHandle = GLES20.glGetUniformLocation(this.program, "lookupTexture");
        }
    }

    public void release() {
        int i16 = this.frameBuffer;
        if (i16 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i16}, 0);
            this.frameBuffer = -1;
        }
        int i17 = this.program;
        if (i17 > 0) {
            GLES20.glDeleteProgram(i17);
            this.program = 0;
        }
        int i18 = this.lookupTextureId;
        if (i18 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i18}, 0);
            this.lookupTextureId = -1;
        }
        int i19 = 0;
        while (true) {
            int[] iArr = this.shaderIndexes;
            if (i19 >= iArr.length) {
                return;
            }
            int i26 = iArr[i19];
            if (i26 > 0) {
                GLES20.glDeleteShader(i26);
                this.shaderIndexes[i19] = 0;
            }
            i19++;
        }
    }

    public void setLut(Bitmap bitmap) {
        this.lutBitmap = bitmap;
        if (bitmap != null && bitmap.isRecycled()) {
            this.lutBitmap = null;
        }
        int i16 = this.program;
        if (i16 > 0) {
            GLES20.glDeleteProgram(i16);
            this.program = 0;
        }
        if (this.lutBitmap == null) {
            int i17 = this.lookupTextureId;
            if (i17 != -1) {
                GLES20.glDeleteTextures(1, new int[]{i17}, 0);
                this.lookupTextureId = -1;
                return;
            }
            return;
        }
        if (this.lookupTextureId == -1) {
            int[] iArr = {-1};
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            this.lookupTextureId = iArr[0];
        }
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, this.lutBitmap, 0);
    }

    public void setMVPMatrix(float[] fArr) {
        this.mvpMatrix = fArr;
    }

    public void setRotationDegrees(int i16) {
        Matrix.setRotateM(this.mvpMatrix, 0, i16, 0.0f, 0.0f, 1.0f);
    }

    public void blitTo(TextureInfo textureInfo, float[] fArr, int i16, int i17, int i18) {
        if (this.frameBuffer == -1 && i16 >= 0) {
            initFrameBuffer();
        }
        boolean zIsUseLut = isUseLut();
        if (this.program == 0) {
            initShaders(VERTEX_SHADER, zIsUseLut ? FRAGMENT_SHADER_OES_LUT : FRAGMENT_SHADER_OES);
        }
        RenderContext.checkEglError("onDrawFrame start");
        GLES20.glGetIntegerv(2978, this.defaultViewport, 0);
        int i19 = this.frameBuffer;
        if (i19 != -1) {
            GLES20.glBindFramebuffer(36160, i19);
            RenderContext.checkEglError("glBindFramebuffer frameBuffer");
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i16, 0);
            RenderContext.checkEglError("glCheckFramebufferStatus frameBuffer");
            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                new RuntimeException("EGL error encountered: FramebufferStatus is not complete.");
                return;
            } else {
                GLES20.glGetIntegerv(2978, this.defaultViewport, 0);
                GLES20.glViewport(0, 0, i17, i18);
            }
        }
        GLES20.glUseProgram(this.program);
        RenderContext.checkEglError("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(textureInfo.textureType, textureInfo.textureID);
        if (this.lookupTextureId != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.lookupTextureId);
            GLES20.glUniform1i(this.lookupTextureHandle, 3);
        }
        this.triangleVertices.position(0);
        GLES20.glVertexAttribPointer(this.aPositionHandle, 3, 5126, false, 20, (Buffer) this.triangleVertices);
        RenderContext.checkEglError("glVertexAttribPointer aPositionHandle");
        GLES20.glEnableVertexAttribArray(this.aPositionHandle);
        RenderContext.checkEglError("glEnableVertexAttribArray aPositionHandle");
        this.triangleVertices.position(3);
        GLES20.glVertexAttribPointer(this.aTextureCoordHandle, 2, 5126, false, 20, (Buffer) this.triangleVertices);
        RenderContext.checkEglError("glVertexAttribPointer aTextureCoordHandle");
        GLES20.glEnableVertexAttribArray(this.aTextureCoordHandle);
        RenderContext.checkEglError("glEnableVertexAttribArray aTextureCoordHandle");
        GLES20.glUniformMatrix4fv(this.stMatrixHandle, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(this.mvpMatrixHandle, 1, false, this.mvpMatrix, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        GLES20.glDrawArrays(5, 0, 4);
        RenderContext.checkEglError("glDrawArrays");
        finishDraw(textureInfo);
        GLES20.glFinish();
        if (this.frameBuffer != -1) {
            GLES20.glBindFramebuffer(36160, 0);
            int[] iArr = this.defaultViewport;
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
    }
}
