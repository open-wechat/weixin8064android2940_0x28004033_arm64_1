package com.tencent.tavkit.ciimage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.tav.Utils;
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
import java.util.Arrays;

/* loaded from: classes13.dex */
class TextureFilter {
    private static final int FLOAT_SIZE_BYTES = 4;
    private static final String FRAGMENT_SHADER = "#version 300 es\nuniform sampler2D sTexture;\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform float uAlpha;\nuniform int uIsCrop;\nuniform vec4 uCropRect;\nout vec4 outColor;\nvoid main() {\n  vec4 color;\n  if(uIsCrop == 1) {\n    ivec2 size = textureSize(sTexture, 0);\n    float cropWidth = uCropRect.z - uCropRect.x;\n    float cropHeight = uCropRect.w - uCropRect.y;\n    float sizeWidth = float(size.x);\n    float sizeHeight = float(size.y);\n    float pointX = vTextureCoord.x;\n    float pointY = vTextureCoord.y;\n    if(cropWidth <= sizeWidth) {\n        pointX = vTextureCoord.x * cropWidth / sizeWidth + (uCropRect.x / sizeWidth);\n    }\n    if(cropHeight <= sizeHeight) {\n        pointY = vTextureCoord.y * cropHeight / sizeHeight + (uCropRect.y / sizeHeight);\n    }\n    vec2 point = vec2(pointX, pointY);\n    color = texture(sTexture, point);\n  } else {\n    color = texture(sTexture, vTextureCoord);\n  }\n  outColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final String FRAGMENT_SHADER_2 = "uniform sampler2D sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  gl_FragColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final String FRAGMENT_SHADER_END = "precision mediump float;\nin vec2 vTextureCoord;\nuniform float uAlpha;\nuniform int uIsCrop;\nuniform vec4 uCropRect;\nout vec4 outColor;\nvoid main() {\n  vec4 color;\n  if(uIsCrop == 1) {\n    ivec2 size = textureSize(sTexture, 0);\n    float cropWidth = uCropRect.z - uCropRect.x;\n    float cropHeight = uCropRect.w - uCropRect.y;\n    float sizeWidth = float(size.x);\n    float sizeHeight = float(size.y);\n    float pointX = vTextureCoord.x;\n    float pointY = vTextureCoord.y;\n    if(cropWidth <= sizeWidth) {\n        pointX = vTextureCoord.x * cropWidth / sizeWidth + (uCropRect.x / sizeWidth);\n    }\n    if(cropHeight <= sizeHeight) {\n        pointY = vTextureCoord.y * cropHeight / sizeHeight + (uCropRect.y / sizeHeight);\n    }\n    vec2 point = vec2(pointX, pointY);\n    color = texture(sTexture, point);\n  } else {\n    color = texture(sTexture, vTextureCoord);\n  }\n  outColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final String FRAGMENT_SHADER_END_2 = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  gl_FragColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final String FRAGMENT_SHADER_OES = "#version 300 es\n#extension GL_OES_EGL_image_external : require\n#extension GL_OES_EGL_image_external_essl3 : enable\nuniform samplerExternalOES sTexture;\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform float uAlpha;\nuniform int uIsCrop;\nuniform vec4 uCropRect;\nout vec4 outColor;\nvoid main() {\n  vec4 color;\n  if(uIsCrop == 1) {\n    ivec2 size = textureSize(sTexture, 0);\n    float cropWidth = uCropRect.z - uCropRect.x;\n    float cropHeight = uCropRect.w - uCropRect.y;\n    float sizeWidth = float(size.x);\n    float sizeHeight = float(size.y);\n    float pointX = vTextureCoord.x;\n    float pointY = vTextureCoord.y;\n    if(cropWidth <= sizeWidth) {\n        pointX = vTextureCoord.x * cropWidth / sizeWidth + (uCropRect.x / sizeWidth);\n    }\n    if(cropHeight <= sizeHeight) {\n        pointY = vTextureCoord.y * cropHeight / sizeHeight + (uCropRect.y / sizeHeight);\n    }\n    vec2 point = vec2(pointX, pointY);\n    color = texture(sTexture, point);\n  } else {\n    color = texture(sTexture, vTextureCoord);\n  }\n  outColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final String FRAGMENT_SHADER_OES_2 = "#extension GL_OES_EGL_image_external : require\nuniform samplerExternalOES sTexture;\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  gl_FragColor = mix(vec4(0,0,0,1), color, uAlpha);\n}\n";
    private static final int TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
    private static final int TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 8;
    private static final String VERTEX_SHADER = "#version 300 es\nuniform vec2 uScreenSize;\nuniform vec2 uTextureSize;\nuniform mat3 uMatrix;\nuniform mat3 stMatrix;\nin vec2 aPosition;\nout vec2 vTextureCoord;\nvoid main() {\n  vec3 position = uMatrix * vec3(aPosition, 1);\n  vec2 clipSpace = (position.xy / uScreenSize) * 2.0 - 1.0;\n  gl_Position = vec4(clipSpace, 0, 1);\n  vec3 coord = vec3(aPosition / uTextureSize, 1);\n  vTextureCoord = (stMatrix * coord).xy;\n}\n";
    private static final String VERTEX_SHADER_2 = "uniform vec2 uScreenSize;\nuniform vec2 uTextureSize;\nuniform mat3 uMatrix;\nuniform mat3 stMatrix;\nattribute vec2 aPosition;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec3 position = uMatrix * vec3(aPosition, 1);\n  vec2 clipSpace = (position.xy / uScreenSize) * 2.0 - 1.0;\n  gl_Position = vec4(clipSpace, 0, 1);\n  vec3 coord = vec3(aPosition / uTextureSize, 1);\n  vTextureCoord = (stMatrix * coord).xy;\n}\n";
    private final String TAG;
    private int aPositionHandle;
    private GLBlendStateCache glBlendStateCache;
    private int outputFrameBufferId;
    private TextureInfo outputTextureInfo;
    protected int program;
    private int rendererHeight;
    private int rendererWidth;
    private final int[] shaderIndexes;
    private int stMatrixHandle;
    private FloatBuffer triangleVertices;
    private int uAlphaHandle;
    private int uCropHandle;
    private int uCropRectHandle;
    private int uMatrixHandle;
    private int uScreenSizeHandle;
    private int uTextureSizeHandle;

    public TextureFilter() {
        String str = "TextureFilter@" + Integer.toHexString(hashCode());
        this.TAG = str;
        this.uCropHandle = -1;
        this.uCropRectHandle = -1;
        this.shaderIndexes = new int[2];
        this.outputTextureInfo = null;
        this.outputFrameBufferId = -1;
        Logger.d(str, "TextureFilter() called");
    }

    private void checkAndInitFrameBuffer(TextureInfo textureInfo) {
        int frameBuffer = textureInfo.getFrameBuffer();
        if (frameBuffer == -1) {
            GLES20.glBindTexture(3553, textureInfo.textureID);
            GLES20.glTexImage2D(3553, 0, textureInfo.getFormat(), textureInfo.width, textureInfo.height, 0, textureInfo.getFormat(), NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            frameBuffer = iArr[0];
            GLES20.glBindFramebuffer(36160, frameBuffer);
            RenderContext.checkEglError("glBindFramebuffer outputFrameBufferId");
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureInfo.textureID, 0);
            RenderContext.checkEglError("glCheckFramebufferStatus outputFrameBufferId");
            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                new RuntimeException("EGL error encountered: FramebufferStatus is not complete.");
                return;
            }
            GLES20.glBindFramebuffer(36160, 0);
        }
        this.outputFrameBufferId = frameBuffer;
        textureInfo.setFrameBuffer(frameBuffer);
        this.outputTextureInfo = textureInfo;
    }

    private void finishDraw(TextureInfo textureInfo) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(textureInfo.textureType, 0);
    }

    private void initShaderForTextureInfo(TextureInfo textureInfo) {
        boolean z16 = textureInfo.getTextureRect() == null || Utils.isOnlySupportLowVersionGl();
        if (textureInfo.textureType == 36197) {
            if (z16) {
                initShaders(VERTEX_SHADER_2, FRAGMENT_SHADER_OES_2, true);
                return;
            } else {
                initShaders(VERTEX_SHADER, FRAGMENT_SHADER_OES, false);
                return;
            }
        }
        if (z16) {
            initShaders(VERTEX_SHADER_2, FRAGMENT_SHADER_2, true);
        } else {
            initShaders(VERTEX_SHADER, FRAGMENT_SHADER, false);
        }
    }

    private void initShaders(String str, String str2, boolean z16) {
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
        if (!z16) {
            this.uCropHandle = GLES20.glGetUniformLocation(this.program, "uIsCrop");
            RenderContext.checkEglError("glGetUniformLocation uCropHandle");
            if (this.uCropHandle == -1) {
                new RuntimeException("Could not get uniform location for uCropHandle");
                return;
            }
            this.uCropRectHandle = GLES20.glGetUniformLocation(this.program, "uCropRect");
            RenderContext.checkEglError("glGetUniformLocation uCropRectHandle");
            if (this.uCropRectHandle == -1) {
                new RuntimeException("Could not get uniform location for uCropRectHandle");
                return;
            }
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

    private boolean isEqualsCurrentOutputTexture(TextureInfo textureInfo) {
        TextureInfo textureInfo2 = this.outputTextureInfo;
        if (textureInfo2 == null) {
            return false;
        }
        if (textureInfo2.equals(textureInfo)) {
            return true;
        }
        TextureInfo textureInfo3 = this.outputTextureInfo;
        return textureInfo3.textureID == textureInfo.textureID && textureInfo3.width == textureInfo.width && textureInfo3.height == textureInfo.height;
    }

    private void prepareDraw(TextureInfo textureInfo, float[] fArr) {
        Arrays.toString(fArr);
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

    public TextureInfo applyFilter(TextureInfo textureInfo, Matrix matrix, Matrix matrix2, float f16, CGRect cGRect) {
        CGRect cGRect2 = cGRect;
        if (textureInfo == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("texture filter apply filter matrix = ");
        sb6.append(matrix);
        sb6.append(" \n stMatrix = ");
        sb6.append(matrix2);
        sb6.append(" \n is oes = ");
        sb6.append(textureInfo.textureType == 36197);
        sb6.append(" with = ");
        sb6.append(textureInfo.width);
        sb6.append(" height = ");
        sb6.append(textureInfo.height);
        Logger.e("nero", sb6.toString());
        if (textureInfo.textureType == 36197 && matrix2 == null) {
            Logger.e("nero", "texture filter, it should be abnormal");
        }
        if (this.glBlendStateCache == null) {
            this.glBlendStateCache = new GLBlendStateCache();
        }
        this.glBlendStateCache.cache();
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
        float f17 = cGRect2.origin.x + cGRect2.size.width;
        int i16 = textureInfo.width;
        if (f17 > i16) {
            f17 = i16;
            Logger.e(this.TAG, "applyFilter: crop right pixel exceed texture width");
        }
        float f18 = cGRect2.origin.y + cGRect2.size.height;
        int i17 = textureInfo.height;
        if (f18 > i17) {
            f18 = i17;
            Logger.e(this.TAG, "applyFilter: crop bottom pixel exceed texture height");
        }
        PointF pointF = cGRect2.origin;
        float f19 = pointF.x;
        float f26 = pointF.y;
        this.triangleVertices.rewind();
        this.triangleVertices.put(new float[]{f19, f18, f19, f26, f17, f18, f17, f26});
        int[] iArr = new int[4];
        GLES20.glGetIntegerv(2978, iArr, 0);
        int i18 = this.outputFrameBufferId;
        if (i18 != -1) {
            GLES20.glBindFramebuffer(36160, i18);
            GLES20.glGetIntegerv(2978, iArr, 0);
            GLES20.glViewport(0, 0, this.rendererWidth, this.rendererHeight);
        }
        GLES20.glUseProgram(this.program);
        RenderContext.checkEglError("glUseProgram");
        GLES20.glUniformMatrix3fv(this.stMatrixHandle, 1, false, DecoderUtils.toOpenGL2DMatrix(matrix2), 0);
        GLES20.glUniform1f(this.uAlphaHandle, f16);
        Rect textureRect = textureInfo.getTextureRect();
        if (textureRect != null && textureRect.right > textureRect.left && textureRect.bottom > textureRect.top) {
            GLES20.glUniform1i(this.uCropHandle, 1);
            GLES20.glUniform4f(this.uCropRectHandle, textureRect.left, textureRect.top, textureRect.right, textureRect.bottom);
        }
        GLES20.glEnable(3042);
        if (textureInfo.isMixAlpha()) {
            GLES20.glBlendEquationSeparate(32774, 32774);
            GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        } else {
            GLES20.glBlendEquationSeparate(32774, 32774);
            GLES20.glBlendFuncSeparate(1, 771, 1, 771);
        }
        prepareDraw(textureInfo, DecoderUtils.toOpenGL2DMatrix(matrix));
        GLES20.glDrawArrays(5, 0, 4);
        RenderContext.checkEglError("glDrawArrays");
        finishDraw(textureInfo);
        if (this.outputFrameBufferId != -1) {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        this.glBlendStateCache.restore();
        return this.outputTextureInfo;
    }

    public void clearBufferBuffer(int i16) {
        clearBufferBuffer(i16, 0.0f);
    }

    public void release() {
        Logger.d(this.TAG, "release: start, thread = " + Thread.currentThread().getName() + ", egl = " + EGL14.eglGetCurrentContext());
        TextureInfo textureInfo = this.outputTextureInfo;
        if (textureInfo != null) {
            GLES20.glDeleteTextures(1, new int[]{textureInfo.textureID}, 0);
            this.outputTextureInfo = null;
        }
        int i16 = this.outputFrameBufferId;
        if (i16 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i16}, 0);
            this.outputFrameBufferId = -1;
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
                Logger.d(this.TAG, "release: end");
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

    public void setOutputTextureInfo(TextureInfo textureInfo) {
        if (textureInfo == null) {
            throw new RuntimeException("outputTextureInfo \u4e3a\u7a7a");
        }
        if (textureInfo.isReleased()) {
            throw new RuntimeException("outputTextureInfo \u5df2\u7ecf\u88ab\u91ca\u653e\u4e86");
        }
        if (textureInfo.textureType != 3553) {
            throw new RuntimeException("\u76ee\u6807\u7eb9\u7406\u7c7b\u578b\u9700\u8981GLES20.GL_TEXTURE_2D");
        }
        this.rendererWidth = textureInfo.width;
        this.rendererHeight = textureInfo.height;
        if (isEqualsCurrentOutputTexture(textureInfo)) {
            return;
        }
        checkAndInitFrameBuffer(textureInfo);
    }

    public String toString() {
        return "TextureFilter{program=" + this.program + ", rendererWidth=" + this.rendererWidth + ", rendererHeight=" + this.rendererHeight + ", outputTextureInfo=" + this.outputTextureInfo + ", outputFrameBufferId=" + this.outputFrameBufferId + '}';
    }

    public void clearBufferBuffer(int i16, float f16) {
        int i17 = this.outputFrameBufferId;
        if (i17 != -1) {
            GLES20.glBindFramebuffer(36160, i17);
            GLES20.glClearColor(((16711680 & i16) >> 16) / 255.0f, ((65280 & i16) >> 8) / 255.0f, (i16 & 255) / 255.0f, f16);
            GLES20.glClear(16384);
        }
    }
}
