package com.tencent.tav.core;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.DecoderUtils;
import com.tencent.tav.decoder.Program;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.logger.Logger;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class MultiTextureFilter {
    private static final int FLOAT_SIZE_BYTES = 4;
    private static final String FRAGMENT_SHADER = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uAlpha;\nvoid main() {\n   vec4 color = texture2D(sTexture, vTextureCoord);\n  gl_FragColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final String FRAGMENT_SHADER_OES = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTextureOES;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTextureOES, vTextureCoord);\n  gl_FragColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final String TAG = "MultiTextureFilter";
    private static final int TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
    private static final int TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 8;
    private static final String VERTEX_SHADER = "uniform vec2 uScreenSize;\nuniform vec2 uTextureSize;\nuniform mat3 uMatrix;\nuniform mat3 stMatrix;\nattribute vec2 aPosition;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec3 position = uMatrix * vec3(aPosition, 1);\n  vec2 clipSpace = (position.xy / uScreenSize) * 2.0 - 1.0;\n  gl_Position = vec4(clipSpace, 0, 1);\n  vec3 coord = vec3(aPosition / uTextureSize, 1);\n  vTextureCoord = (stMatrix * coord).xy;\n}\n";
    private int aPositionHandle;
    protected int program;
    private int rendererHeight;
    private int rendererWidth;
    private int stMatrixHandle;
    public MultiTextureFilter subFilter;
    private FloatBuffer triangleVertices;
    private int uAlphaHandle;
    private int uMatrixHandle;
    private int uScreenSizeHandle;
    private int uTextureSizeHandle;
    private boolean renderForScreen = false;
    private final int[] shaderIndexes = new int[2];
    private TextureInfo _textureInfo = null;
    private int frameBuffer = -1;
    private int[] defaultViewport = new int[4];

    private void initFrameBuffer(TextureInfo textureInfo) {
        if (textureInfo.textureType != 3553) {
            throw new RuntimeException("\u7eb9\u7406\u7c7b\u578b\u4e0d\u53ef\u4e3aOES");
        }
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGB, this.rendererWidth, this.rendererHeight, 0, NativeBitmapStruct.GLFormat.GL_RGB, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        this._textureInfo = textureInfo;
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i16 = iArr[0];
        GLES20.glBindFramebuffer(36160, i16);
        RenderContext.checkEglError("glBindFramebuffer frameBuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureInfo.textureID, 0);
        RenderContext.checkEglError("glCheckFramebufferStatus frameBuffer");
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            new RuntimeException("EGL error encountered: FramebufferStatus is not complete.");
        } else {
            GLES20.glBindFramebuffer(36160, 0);
            this.frameBuffer = i16;
        }
    }

    public TextureInfo applyFilter(TextureInfo textureInfo, Matrix matrix, Matrix matrix2, float f16, CGRect cGRect) {
        CGRect cGRect2 = cGRect;
        if (textureInfo == null) {
            return null;
        }
        if (!this.renderForScreen && this.frameBuffer == -1) {
            initFrameBuffer(this._textureInfo);
        }
        if (this.program == 0) {
            initShaderForTextureInfo(textureInfo);
        }
        RenderContext.checkEglError("onDrawFrame start");
        if (cGRect2 == null) {
            cGRect2 = new CGRect(0.0f, 0.0f, textureInfo.width, textureInfo.height);
        } else {
            CGSize cGSize = cGRect2.size;
            cGSize.width = Math.min(textureInfo.width, cGSize.width);
            CGSize cGSize2 = cGRect2.size;
            cGSize2.height = Math.min(textureInfo.height, cGSize2.height);
        }
        CGRect cGRect3 = cGRect2;
        float f17 = cGRect3.origin.x + cGRect3.size.width;
        int i16 = textureInfo.width;
        if (f17 > i16) {
            f17 = i16;
            Logger.e(TAG, "applyFilter: crop right pixel exceed texture width");
        }
        float f18 = cGRect3.origin.y + cGRect3.size.height;
        int i17 = textureInfo.height;
        if (f18 > i17) {
            f18 = i17;
            Logger.e(TAG, "applyFilter: crop bottom pixel exceed texture height");
        }
        PointF pointF = cGRect3.origin;
        float f19 = pointF.x;
        float f26 = pointF.y;
        this.triangleVertices.rewind();
        this.triangleVertices.put(new float[]{f19, f18, f19, f26, f17, f18, f17, f26});
        GLES20.glGetIntegerv(2978, this.defaultViewport, 0);
        int i18 = this.frameBuffer;
        if (i18 != -1) {
            GLES20.glBindFramebuffer(36160, i18);
            GLES20.glGetIntegerv(2978, this.defaultViewport, 0);
            GLES20.glViewport(0, 0, this.rendererWidth, this.rendererHeight);
        }
        GLES20.glUseProgram(this.program);
        RenderContext.checkEglError("glUseProgram");
        GLES20.glUniformMatrix3fv(this.stMatrixHandle, 1, false, DecoderUtils.toOpenGL2DMatrix(matrix2), 0);
        GLES20.glUniform1f(this.uAlphaHandle, f16);
        prepareDraw(textureInfo, DecoderUtils.toOpenGL2DMatrix(matrix));
        GLES20.glDrawArrays(5, 0, 4);
        RenderContext.checkEglError("glDrawArrays");
        finishDraw(textureInfo);
        if (this.frameBuffer != -1) {
            GLES20.glBindFramebuffer(36160, 0);
            int[] iArr = this.defaultViewport;
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        if (!this.renderForScreen) {
            return null;
        }
        MultiTextureFilter multiTextureFilter = this.subFilter;
        if (multiTextureFilter != null) {
            multiTextureFilter.applyFilter(this._textureInfo, matrix, matrix2, f16, cGRect3);
        }
        return this._textureInfo;
    }

    public void clearBufferBuffer(int i16) {
        int i17 = this.frameBuffer;
        if (i17 != -1) {
            GLES20.glBindFramebuffer(36160, i17);
            GLES20.glClearColor(((16711680 & i16) >> 16) / 255.0f, ((65280 & i16) >> 8) / 255.0f, (i16 & 255) / 255.0f, 1.0f);
            GLES20.glClear(16384);
        }
    }

    public void finishDraw(TextureInfo textureInfo) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(textureInfo.textureType, 0);
    }

    public int getRendererHeight() {
        return this.rendererHeight;
    }

    public int getRendererWidth() {
        return this.rendererWidth;
    }

    public void initShaderForTextureInfo(TextureInfo textureInfo) {
        if (textureInfo.textureType == 36197) {
            initShaders(VERTEX_SHADER, FRAGMENT_SHADER_OES);
        } else {
            initShaders(VERTEX_SHADER, FRAGMENT_SHADER);
        }
    }

    public void initShaders(String str, String str2) {
        this.triangleVertices = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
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
        this.uMatrixHandle = GLES20.glGetUniformLocation(this.program, "uMatrix");
        RenderContext.checkEglError("glGetUniformLocation uMatrix");
        if (this.uMatrixHandle == -1) {
            new RuntimeException("Could not get uniform location for uMatrix");
            return;
        }
        this.uAlphaHandle = GLES20.glGetUniformLocation(this.program, "uAlpha");
        RenderContext.checkEglError("glGetUniformLocation uAlpha");
        if (this.uAlphaHandle == -1) {
            new RuntimeException("Could not get uniform location for uAlpha");
            return;
        }
        this.stMatrixHandle = GLES20.glGetUniformLocation(this.program, "stMatrix");
        RenderContext.checkEglError("glGetUniformLocation stMatrix");
        if (this.stMatrixHandle == -1) {
            new RuntimeException("Could not get uniform location for stMatrix");
            return;
        }
        this.uScreenSizeHandle = GLES20.glGetUniformLocation(this.program, "uScreenSize");
        RenderContext.checkEglError("glGetUniformLocation uScreenSize");
        if (this.uScreenSizeHandle == -1) {
            new RuntimeException("Could not get uniform location for uScreenSize");
            return;
        }
        this.uTextureSizeHandle = GLES20.glGetUniformLocation(this.program, "uTextureSize");
        RenderContext.checkEglError("glGetUniformLocation uTextureSize");
        if (this.uTextureSizeHandle == -1) {
            new RuntimeException("Could not get uniform location for uTextureSize");
        }
    }

    public void prepareDraw(TextureInfo textureInfo, float[] fArr) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(textureInfo.textureType, textureInfo.textureID);
        this.triangleVertices.position(0);
        GLES20.glVertexAttribPointer(this.aPositionHandle, 2, 5126, false, 8, (Buffer) this.triangleVertices);
        RenderContext.checkEglError("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.aPositionHandle);
        RenderContext.checkEglError("glEnableVertexAttribArray aPositionHandle");
        GLES20.glUniformMatrix3fv(this.uMatrixHandle, 1, false, fArr, 0);
        GLES20.glUniform2f(this.uTextureSizeHandle, textureInfo.width, textureInfo.height);
        GLES20.glUniform2f(this.uScreenSizeHandle, this.rendererWidth, this.rendererHeight);
    }

    public void release() {
        int i16 = this.frameBuffer;
        if (i16 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i16}, 0);
            this.frameBuffer = -1;
        }
        TextureInfo textureInfo = this._textureInfo;
        if (textureInfo != null) {
            GLES20.glDeleteTextures(1, new int[]{textureInfo.textureID}, 0);
            this._textureInfo = null;
        }
        int i17 = this.program;
        if (i17 > 0) {
            GLES20.glDeleteProgram(i17);
            this.program = 0;
        }
        int i18 = 0;
        while (true) {
            int[] iArr = this.shaderIndexes;
            if (i18 >= iArr.length) {
                return;
            }
            int i19 = iArr[i18];
            if (i19 > 0) {
                GLES20.glDeleteShader(i19);
                this.shaderIndexes[i18] = 0;
            }
            i18++;
        }
    }

    public void setDesTextureInfo(TextureInfo textureInfo) {
        TextureInfo textureInfo2 = this._textureInfo;
        if (textureInfo2 == null || !textureInfo2.equals(textureInfo)) {
            initFrameBuffer(textureInfo);
        }
        this._textureInfo = textureInfo;
    }

    public void setRenderForScreen(boolean z16) {
        this.renderForScreen = z16;
    }

    public void setRendererHeight(int i16) {
        this.rendererHeight = i16;
    }

    public void setRendererWidth(int i16) {
        this.rendererWidth = i16;
    }

    public void setSubFilter(MultiTextureFilter multiTextureFilter) {
        this.subFilter = multiTextureFilter;
    }

    public TextureInfo textureInfo() {
        return this._textureInfo;
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MultiTextureFilter mo288clone() {
        MultiTextureFilter multiTextureFilter = new MultiTextureFilter();
        MultiTextureFilter multiTextureFilter2 = this.subFilter;
        if (multiTextureFilter2 != null) {
            multiTextureFilter.setSubFilter(multiTextureFilter2.mo288clone());
        }
        return multiTextureFilter;
    }
}
