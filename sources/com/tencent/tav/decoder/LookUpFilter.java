package com.tencent.tav.decoder;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.tav.Utils;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.player.TAVGLUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class LookUpFilter extends Filter {
    private static final int FLOAT_SIZE_BYTES = 4;
    private static final String FRAGMENT_SHADER = "#version 300 es\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform sampler2D lookupTexture;\nuniform float uAlpha;\nuniform int uIsEnableLut;\nout vec4 outColor;\nvoid main() {\n   vec4 textureColor = texture(sTexture, vTextureCoord);\n  textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n  if(uIsEnableLut == 1) {\n     textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n     textureColor.b = clamp(textureColor.b, 0.0, 1.0);\n     textureColor.r = clamp(textureColor.r, 0.0, 1.0);\n     textureColor.g = clamp(textureColor.g, 0.0, 1.0);\n     highp float blueColor = textureColor.b * 63.0;\n\n     highp vec2 pointQuad1;\n     pointQuad1.y = floor(floor(blueColor) / 8.0);\n     pointQuad1.x = floor(blueColor) - (pointQuad1.y * 8.0);\n\n     highp vec2 pointQuad2;\n     pointQuad2.y = floor(ceil(blueColor) / 8.0);\n     pointQuad2.x = ceil(blueColor) - (pointQuad2.y * 8.0);\n\n     highp vec2 texPoint1;\n     texPoint1.x = (pointQuad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint1.y = (pointQuad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n    highp vec2 texPoint2;\n     texPoint2.x = (pointQuad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint2.y = (pointQuad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n     lowp vec4 newColor1 = texture(lookupTexture, texPoint1);\n     lowp vec4 newColor2 = texture(lookupTexture, texPoint2);\n\n     lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n     textureColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), 1.0);\n  }\n  outColor = textureColor;\n}\n";
    private static final String FRAGMENT_SHADER_2 = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform sampler2D lookupTexture;\nuniform int uIsEnableLut;\nuniform float uAlpha;\nvoid main() {\n   vec4 textureColor = texture2D(sTexture, vTextureCoord);\n  textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n  if(uIsEnableLut == 1) {\n     textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n     textureColor.b = clamp(textureColor.b, 0.0, 1.0);\n     textureColor.r = clamp(textureColor.r, 0.0, 1.0);\n     textureColor.g = clamp(textureColor.g, 0.0, 1.0);\n     highp float blueColor = textureColor.b * 63.0;\n\n     highp vec2 pointQuad1;\n     pointQuad1.y = floor(floor(blueColor) / 8.0);\n     pointQuad1.x = floor(blueColor) - (pointQuad1.y * 8.0);\n\n     highp vec2 pointQuad2;\n     pointQuad2.y = floor(ceil(blueColor) / 8.0);\n     pointQuad2.x = ceil(blueColor) - (pointQuad2.y * 8.0);\n\n     highp vec2 texPoint1;\n     texPoint1.x = (pointQuad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint1.y = (pointQuad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n    highp vec2 texPoint2;\n     texPoint2.x = (pointQuad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint2.y = (pointQuad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n     lowp vec4 newColor1 = texture2D(lookupTexture, texPoint1);\n     lowp vec4 newColor2 = texture2D(lookupTexture, texPoint2);\n\n     lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n     textureColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), 1.0);\n  }\n  gl_FragColor = textureColor;\n}\n";
    private static final String FRAGMENT_SHADER_OES = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nuniform samplerExternalOES sTexture;\nin highp vec2 vTextureCoord;\nprecision mediump float;\n\nuniform float uAlpha;\nuniform sampler2D lookupTexture;\nuniform int uIsCrop;\nuniform int uIsEnableLut;\nuniform vec4 uCropRect;\nout vec4 outColor;\n\nvoid main()\n{\n  vec4 textureColor;\n  if(uIsCrop == 1) {\n    ivec2 size = textureSize(sTexture, 0);\n    float cropWidth = uCropRect.z - uCropRect.x;\n    float cropHeight = uCropRect.w - uCropRect.y;\n    float sizeWidth = float(size.x);\n    float sizeHeight = float(size.y);\n    float pointX = vTextureCoord.x;\n    float pointY = vTextureCoord.y;\n    if(cropWidth <= sizeWidth) {\n        pointX = vTextureCoord.x * cropWidth / sizeWidth + (uCropRect.x / sizeWidth);\n    }\n    if(cropHeight <= sizeHeight) {\n        pointY = vTextureCoord.y * cropHeight / sizeHeight + (uCropRect.y / sizeHeight);\n    }\n    vec2 point = vec2(pointX, pointY);\n    textureColor = texture(sTexture, point);\n  } else {\n    textureColor = texture(sTexture, vTextureCoord);\n  }\n  textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n\n  if(uIsEnableLut == 1) {\n     textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n     textureColor.b = clamp(textureColor.b, 0.0, 1.0);\n     textureColor.r = clamp(textureColor.r, 0.0, 1.0);\n     textureColor.g = clamp(textureColor.g, 0.0, 1.0);\n     highp float blueColor = textureColor.b * 63.0;\n\n     highp vec2 pointQuad1;\n     pointQuad1.y = floor(floor(blueColor) / 8.0);\n     pointQuad1.x = floor(blueColor) - (pointQuad1.y * 8.0);\n\n     highp vec2 pointQuad2;\n     pointQuad2.y = floor(ceil(blueColor) / 8.0);\n     pointQuad2.x = ceil(blueColor) - (pointQuad2.y * 8.0);\n\n     highp vec2 texPoint1;\n     texPoint1.x = (pointQuad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint1.y = (pointQuad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n    highp vec2 texPoint2;\n     texPoint2.x = (pointQuad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint2.y = (pointQuad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n     lowp vec4 newColor1 = texture(lookupTexture, texPoint1);\n     lowp vec4 newColor2 = texture(lookupTexture, texPoint2);\n\n     lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n     textureColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), 1.0);\n  }\n  outColor = textureColor;\n}";
    private static final String FRAGMENT_SHADER_OES_2 = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTextureOES;\nuniform sampler2D lookupTexture;\nuniform int uIsEnableLut;\nuniform float uAlpha;\nvoid main() {\n  vec4 textureColor = texture2D(sTextureOES, vTextureCoord);\n  textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n  if(uIsEnableLut == 1) {\n     textureColor = mix(vec4(0,0,0,1), textureColor, uAlpha);\n     textureColor.b = clamp(textureColor.b, 0.0, 1.0);\n     textureColor.r = clamp(textureColor.r, 0.0, 1.0);\n     textureColor.g = clamp(textureColor.g, 0.0, 1.0);\n     highp float blueColor = textureColor.b * 63.0;\n\n     highp vec2 pointQuad1;\n     pointQuad1.y = floor(floor(blueColor) / 8.0);\n     pointQuad1.x = floor(blueColor) - (pointQuad1.y * 8.0);\n\n     highp vec2 pointQuad2;\n     pointQuad2.y = floor(ceil(blueColor) / 8.0);\n     pointQuad2.x = ceil(blueColor) - (pointQuad2.y * 8.0);\n\n     highp vec2 texPoint1;\n     texPoint1.x = (pointQuad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint1.y = (pointQuad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n    highp vec2 texPoint2;\n     texPoint2.x = (pointQuad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPoint2.y = (pointQuad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n\n     lowp vec4 newColor1 = texture2D(lookupTexture, texPoint1);\n     lowp vec4 newColor2 = texture2D(lookupTexture, texPoint2);\n\n     lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n     textureColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), 1.0);\n  }\n  gl_FragColor = textureColor;\n}\n";
    private static final String TAG = "LookUpFilter";
    private static final int TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
    private static final int TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 8;
    private static final String VERTEX_SHADER = "#version 300 es\nuniform vec2 uScreenSize;\nuniform vec2 uTextureSize;\nuniform mat3 uMatrix;\nuniform mat3 stMatrix;\nin vec2 aPosition;\nout vec2 vTextureCoord;\nvoid main() {\n  vec3 position = uMatrix * vec3(aPosition, 1);\n  vec2 clipSpace = (position.xy / uScreenSize) * 2.0 - 1.0;\n  gl_Position = vec4(clipSpace, 0, 1);\n  vec3 coord = vec3(aPosition / uTextureSize, 1);\n  vTextureCoord = (stMatrix * coord).xy;\n}\n";
    private static final String VERTEX_SHADER_2 = "uniform vec2 uScreenSize;\nuniform vec2 uTextureSize;\nuniform mat3 uMatrix;\nuniform mat3 stMatrix;\nattribute vec2 aPosition;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec3 position = uMatrix * vec3(aPosition, 1);\n  vec2 clipSpace = (position.xy / uScreenSize) * 2.0 - 1.0;\n  gl_Position = vec4(clipSpace, 0, 1);\n  vec3 coord = vec3(aPosition / uTextureSize, 1);\n  vTextureCoord = (stMatrix * coord).xy;\n}\n";
    private int aPositionHandle;
    private Bitmap lutBitmap;
    protected int program;
    private int rendererHeight;
    private int rendererWidth;
    private int stMatrixHandle;
    private FloatBuffer triangleVertices;
    private int uAlphaHandle;
    private int uMatrixHandle;
    private int uScreenSizeHandle;
    private int uTextureSizeHandle;
    private boolean useLut;
    private boolean renderForScreen = true;
    private int uCropHandle = -1;
    private int uCropRectHandle = -1;
    private int uLookupTextureHandle = -1;
    private int uLookupEnableHandle = -1;
    private int lookupTextureId = -1;
    private int bgColor = -16777216;
    private final int[] shaderIndexes = new int[2];
    private TextureInfo _textureInfo = null;
    private int frameBuffer = -1;
    private int[] defaultViewport = new int[4];

    public LookUpFilter(Bitmap bitmap) {
        this.useLut = false;
        this.lutBitmap = bitmap;
        this.useLut = (bitmap == null || bitmap.isRecycled()) ? false : true;
    }

    private void initFrameBuffer() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i16 = iArr[0];
        GLES20.glBindTexture(3553, i16);
        RenderContext.checkEglError("glBindTexture mTextureID");
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        RenderContext.checkEglError("glTexParameter");
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGB, this.rendererWidth, this.rendererHeight, 0, NativeBitmapStruct.GLFormat.GL_RGB, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        this._textureInfo = new TextureInfo(i16, 3553, this.rendererWidth, this.rendererHeight, null, 0);
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        int i17 = iArr2[0];
        GLES20.glBindFramebuffer(36160, i17);
        RenderContext.checkEglError("glBindFramebuffer frameBuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i16, 0);
        RenderContext.checkEglError("glCheckFramebufferStatus frameBuffer");
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            new RuntimeException("EGL error encountered: FramebufferStatus is not complete.");
        } else {
            GLES20.glBindFramebuffer(36160, 0);
            this.frameBuffer = i17;
        }
    }

    private void initLutInfo() {
        if (this.useLut) {
            this.uLookupTextureHandle = GLES20.glGetUniformLocation(this.program, "lookupTexture");
            RenderContext.checkEglError("glGetUniformLocation uLookupTextureHandle");
            if (this.uLookupTextureHandle == -1) {
                new RuntimeException("Could not get uniform location for uLookupTextureHandle");
                return;
            }
            this.uLookupEnableHandle = GLES20.glGetUniformLocation(this.program, "uIsEnableLut");
            RenderContext.checkEglError("glGetUniformLocation uLookupTextureHandle");
            if (this.uLookupEnableHandle == -1) {
                new RuntimeException("Could not get uniform location for uLookupTextureHandle");
                return;
            }
            if (this.lookupTextureId == -1) {
                int[] iArr = {-1};
                GLES20.glGenTextures(1, iArr, 0);
                GLES20.glBindTexture(3553, iArr[0]);
                GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
                GLUtils.texImage2D(3553, 0, this.lutBitmap, 0);
                this.lookupTextureId = iArr[0];
            }
        }
    }

    private void initOESShaderExtraInfo() {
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
        }
    }

    @Override // com.tencent.tav.decoder.Filter
    public TextureInfo applyFilter(TextureInfo textureInfo) {
        return applyFilter(textureInfo, null, null, 1.0f);
    }

    @Override // com.tencent.tav.decoder.Filter
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        LookUpFilter lookUpFilter = (LookUpFilter) obj;
        return this.rendererHeight == lookUpFilter.rendererHeight && this.rendererWidth == lookUpFilter.rendererWidth && this.renderForScreen == lookUpFilter.renderForScreen;
    }

    @Override // com.tencent.tav.decoder.Filter
    public void finishDraw(TextureInfo textureInfo) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(textureInfo.textureType, 0);
    }

    @Override // com.tencent.tav.decoder.Filter
    public int getFrameBuffer() {
        return this.frameBuffer;
    }

    @Override // com.tencent.tav.decoder.Filter
    public int getRendererHeight() {
        return this.rendererHeight;
    }

    @Override // com.tencent.tav.decoder.Filter
    public int getRendererWidth() {
        return this.rendererWidth;
    }

    @Override // com.tencent.tav.decoder.Filter
    public int hashCode() {
        return ((((((((((((((((((((((0 + this.program) * 31) + this.uScreenSizeHandle) * 31) + this.uTextureSizeHandle) * 31) + this.uMatrixHandle) * 31) + this.uAlphaHandle) * 31) + this.stMatrixHandle) * 31) + this.aPositionHandle) * 31) + this.rendererWidth) * 31) + this.rendererHeight) * 31) + (this.renderForScreen ? 1 : 0)) * 31) + this.frameBuffer) * 31) + Arrays.hashCode(this.defaultViewport);
    }

    @Override // com.tencent.tav.decoder.Filter
    public void initShaderForTextureInfo(TextureInfo textureInfo) {
        boolean zIsSupportGLSL3 = TAVGLUtils.isSupportGLSL3();
        boolean zIsSupportGLOES3 = TAVGLUtils.isSupportGLOES3();
        Logger.i(TAG, "check support, isSupportGLSL3 = " + zIsSupportGLSL3 + " isSupportGLOES3 = " + zIsSupportGLOES3);
        boolean z16 = !zIsSupportGLSL3 || !zIsSupportGLOES3 || textureInfo.getTextureRect() == null || Utils.isOnlySupportLowVersionGl();
        if (textureInfo.textureType == 36197) {
            if (z16) {
                initShaders(VERTEX_SHADER_2, FRAGMENT_SHADER_OES_2);
            } else {
                initShaders(VERTEX_SHADER, FRAGMENT_SHADER_OES);
                initOESShaderExtraInfo();
            }
        } else if (z16) {
            initShaders(VERTEX_SHADER_2, FRAGMENT_SHADER_2);
        } else {
            initShaders(VERTEX_SHADER, FRAGMENT_SHADER);
        }
        initLutInfo();
    }

    @Override // com.tencent.tav.decoder.Filter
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

    @Override // com.tencent.tav.decoder.Filter
    public void prepareDraw(TextureInfo textureInfo, float[] fArr) {
        Rect textureRect;
        int i16;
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
        if (this.useLut && (i16 = this.uLookupEnableHandle) != -1 && this.uLookupTextureHandle != -1) {
            if (this.lookupTextureId == -1) {
                GLES20.glUniform1i(i16, 0);
            } else {
                GLES20.glUniform1i(i16, 1);
                GLES20.glActiveTexture(33987);
                GLES20.glBindTexture(3553, this.lookupTextureId);
                GLES20.glUniform1i(this.uLookupTextureHandle, 3);
            }
        }
        if (textureInfo.textureType != 36197 || this.uCropHandle == -1 || this.uCropRectHandle == -1 || (textureRect = textureInfo.getTextureRect()) == null || textureRect.right <= textureRect.left || textureRect.bottom <= textureRect.top) {
            return;
        }
        GLES20.glUniform1i(this.uCropHandle, 1);
        GLES20.glUniform4f(this.uCropRectHandle, textureRect.left, textureRect.top, textureRect.right, textureRect.bottom);
    }

    @Override // com.tencent.tav.decoder.Filter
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
        int i17 = this.lookupTextureId;
        if (i17 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i17}, 0);
        }
        int i18 = this.program;
        if (i18 > 0) {
            GLES20.glDeleteProgram(i18);
            this.program = 0;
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

    @Override // com.tencent.tav.decoder.Filter
    public void setBgColor(int i16) {
        this.bgColor = i16;
    }

    @Override // com.tencent.tav.decoder.Filter
    public void setRenderForScreen(boolean z16) {
        this.renderForScreen = z16;
    }

    @Override // com.tencent.tav.decoder.Filter
    public void setRendererHeight(int i16) {
        this.rendererHeight = i16;
    }

    @Override // com.tencent.tav.decoder.Filter
    public void setRendererWidth(int i16) {
        this.rendererWidth = i16;
    }

    public void setUseLut(boolean z16, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.useLut = z16;
        this.lutBitmap = bitmap;
    }

    @Override // com.tencent.tav.decoder.Filter
    public TextureInfo textureInfo() {
        return this._textureInfo;
    }

    @Override // com.tencent.tav.decoder.Filter
    public TextureInfo applyFilter(TextureInfo textureInfo, Matrix matrix, Matrix matrix2) {
        return applyFilter(textureInfo, matrix, matrix2, 1.0f);
    }

    @Override // com.tencent.tav.decoder.Filter
    public TextureInfo applyFilter(TextureInfo textureInfo, Matrix matrix, Matrix matrix2, float f16) {
        if (!this.renderForScreen && this.frameBuffer == -1) {
            initFrameBuffer();
        }
        if (this.program == 0) {
            initShaderForTextureInfo(textureInfo);
        }
        RenderContext.checkEglError("onDrawFrame start");
        Rectangle rectangle = new Rectangle(0.0f, 0.0f, textureInfo.width, textureInfo.height);
        float f17 = rectangle.f201946x;
        float f18 = rectangle.f201947y;
        float f19 = rectangle.height;
        float f26 = rectangle.width;
        this.triangleVertices.rewind();
        this.triangleVertices.put(new float[]{f17, f18 + f19, f17, f18, f17 + f26, f19 + f18, f17 + f26, f18});
        GLES20.glGetIntegerv(2978, this.defaultViewport, 0);
        int i16 = this.frameBuffer;
        if (i16 != -1) {
            GLES20.glBindFramebuffer(36160, i16);
            GLES20.glGetIntegerv(2978, this.defaultViewport, 0);
            GLES20.glViewport(0, 0, this.rendererWidth, this.rendererHeight);
        }
        GLES20.glUseProgram(this.program);
        RenderContext.checkEglError("glUseProgram");
        GLES20.glUniformMatrix3fv(this.stMatrixHandle, 1, false, DecoderUtils.toOpenGL2DMatrix(matrix2), 0);
        GLES20.glUniform1f(this.uAlphaHandle, f16);
        prepareDraw(textureInfo, DecoderUtils.toOpenGL2DMatrix(matrix));
        int i17 = this.bgColor;
        GLES20.glClearColor(((16711680 & i17) >> 16) / 255.0f, ((65280 & i17) >> 8) / 255.0f, (i17 & 255) / 255.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDrawArrays(5, 0, 4);
        RenderContext.checkEglError("glDrawArrays");
        finishDraw(textureInfo);
        if (this.frameBuffer != -1) {
            GLES20.glBindFramebuffer(36160, 0);
            int[] iArr = this.defaultViewport;
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        if (this.renderForScreen) {
            return null;
        }
        return this._textureInfo;
    }

    @Override // com.tencent.tav.decoder.Filter
    /* renamed from: clone */
    public LookUpFilter mo295clone() {
        return new LookUpFilter(this.lutBitmap);
    }
}
