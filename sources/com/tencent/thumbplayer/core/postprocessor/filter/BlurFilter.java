package com.tencent.thumbplayer.core.postprocessor.filter;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class BlurFilter {
    private static final int FLOAT_SIZE_BYTES = 4;
    private static final String TAG = "sifeng: BlurFilter";
    private static final float[] positoins = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};
    private static final float[] texcoords = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    private String FRAGMENT_SHADER;
    private String VERTEX_SHADER;
    private FloatBuffer mPositoins;
    private FloatBuffer mTexcoords;
    private int muMVPMatrixHandle;
    private int muSTMatrixHandle;
    private float[] mMVPMatrix = new float[16];
    private float[] mSTMatrix = new float[16];
    private int mProgramHandle = 0;
    private int mWidth = 0;
    private int mHeight = 0;
    private int mpositionid = 0;
    private int mtexcoordid = 0;
    private int mtexSizeid = 0;
    private int mOffsetid = 0;
    private int minputImageTextureid = 0;
    private int[] mFrameBuffer = new int[3];
    private int[] mTextureid = new int[3];

    public BlurFilter(String str) throws IOException {
        for (int i16 = 0; i16 < 3; i16++) {
            this.mFrameBuffer[i16] = 0;
            this.mTextureid[i16] = 0;
        }
        float[] fArr = positoins;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mPositoins = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        float[] fArr2 = texcoords;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTexcoords = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(fArr2).position(0);
        Matrix.setIdentityM(this.mSTMatrix, 0);
        InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream(str + "/vertex_blur.glsl");
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (resourceAsStream != null) {
            while (true) {
                int i17 = resourceAsStream.read(bArr);
                if (i17 == -1) {
                    break;
                } else {
                    byteArrayOutputStream.write(bArr, 0, i17);
                }
            }
        }
        resourceAsStream.close();
        byteArrayOutputStream.close();
        this.VERTEX_SHADER = new String(byteArrayOutputStream.toByteArray());
        InputStream resourceAsStream2 = getClass().getClassLoader().getResourceAsStream(str + "/fragment_blur.glsl");
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        if (resourceAsStream2 != null) {
            while (true) {
                int i18 = resourceAsStream2.read(bArr);
                if (i18 == -1) {
                    break;
                } else {
                    byteArrayOutputStream2.write(bArr, 0, i18);
                }
            }
        }
        resourceAsStream2.close();
        byteArrayOutputStream2.close();
        this.FRAGMENT_SHADER = new String(byteArrayOutputStream2.toByteArray());
        if (!compileShaders() || checkGlError("BlurFilter") != 0) {
            throw new RuntimeException("sifeng: BlurFilter create failed");
        }
    }

    private int checkGlError(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return 0;
        }
        Integer.toHexString(iGlGetError);
        return iGlGetError;
    }

    public int compileShader(String str, int i16) {
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public boolean compileShaders() {
        int iCompileShader;
        int iCompileShader2 = compileShader(this.VERTEX_SHADER, 35633);
        if (iCompileShader2 == 0 || (iCompileShader = compileShader(this.FRAGMENT_SHADER, 35632)) == 0) {
            return false;
        }
        this.mProgramHandle = GLES20.glCreateProgram();
        if (checkGlError("glCreateProgram") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.mProgramHandle, iCompileShader2);
        if (checkGlError("glAttachShader") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.mProgramHandle, iCompileShader);
        if (checkGlError("glAttachShader") != 0) {
            return false;
        }
        GLES20.glLinkProgram(this.mProgramHandle);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.mProgramHandle, 35714, iArr, 0);
        if (iArr[0] != 1) {
            GLES20.glGetProgramInfoLog(this.mProgramHandle);
            GLES20.glDeleteProgram(this.mProgramHandle);
            this.mProgramHandle = 0;
            return false;
        }
        GLES20.glUseProgram(this.mProgramHandle);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.mProgramHandle, "position");
        this.mpositionid = iGlGetAttribLocation;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgramHandle, "texCoord");
        this.mtexcoordid = iGlGetAttribLocation2;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        this.mtexSizeid = GLES20.glGetUniformLocation(this.mProgramHandle, "texSize");
        this.mOffsetid = GLES20.glGetUniformLocation(this.mProgramHandle, "Offset");
        this.minputImageTextureid = GLES20.glGetUniformLocation(this.mProgramHandle, "inputImageTexture");
        this.muMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgramHandle, "uMVPMatrix");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgramHandle, "uSTMatrix");
        this.muSTMatrixHandle = iGlGetUniformLocation;
        return (this.mpositionid == -1 || this.mtexcoordid == -1 || this.minputImageTextureid == -1 || this.muMVPMatrixHandle == -1 || iGlGetUniformLocation == -1 || this.mtexSizeid == -1 || this.mOffsetid == -1) ? false : true;
    }

    public void destroyBuffers() {
        for (int i16 = 0; i16 < 3; i16++) {
            int[] iArr = this.mFrameBuffer;
            if (iArr[i16] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, i16);
                this.mFrameBuffer[i16] = 0;
            }
            int[] iArr2 = this.mTextureid;
            if (iArr2[i16] != 0) {
                GLES20.glDeleteTextures(1, iArr2, i16);
                this.mTextureid[i16] = 0;
            }
        }
        int i17 = this.mProgramHandle;
        if (i17 != 0) {
            GLES20.glDeleteProgram(i17);
            this.mProgramHandle = 0;
        }
    }

    public int getTexid(int i16) {
        return this.mTextureid[i16];
    }

    public void process(int i16, int i17, int i18) {
        if (this.mWidth != i17 || this.mHeight != i18) {
            updatebuffer(i17, i18);
        }
        int i19 = i16;
        int i26 = 1;
        int i27 = 0;
        while (i27 < 3) {
            i26 = (i27 != 0 || i17 * i18 >= 921600) ? i26 * 2 : i26 * 1;
            GLES20.glBindFramebuffer(36160, this.mFrameBuffer[i27]);
            GLES20.glUseProgram(this.mProgramHandle);
            GLES20.glViewport(0, 0, i17 / i26, i18 / i26);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i19);
            GLES20.glUniform1i(this.minputImageTextureid, 0);
            GLES20.glUniform2f(this.mtexSizeid, r8 * 2, r10 * 2);
            GLES20.glUniform1f(this.mOffsetid, 1.0f);
            Matrix.setIdentityM(this.mMVPMatrix, 0);
            GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle, 1, false, this.mMVPMatrix, 0);
            GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
            GLES20.glEnableVertexAttribArray(this.mpositionid);
            GLES20.glEnableVertexAttribArray(this.mtexcoordid);
            this.mPositoins.position(0);
            this.mTexcoords.position(0);
            GLES20.glVertexAttribPointer(this.mpositionid, 3, 5126, false, 0, (Buffer) this.mPositoins);
            GLES20.glVertexAttribPointer(this.mtexcoordid, 2, 5126, false, 0, (Buffer) this.mTexcoords);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.mpositionid);
            GLES20.glDisableVertexAttribArray(this.mtexcoordid);
            i19 = this.mTextureid[i27];
            if (checkGlError("BlurFilter") != 0) {
                throw new RuntimeException("sifeng: BlurFilter process failed");
            }
            GLES20.glBindFramebuffer(36160, 0);
            i27++;
        }
    }

    public void updatebuffer(int i16, int i17) {
        int i18 = 1;
        int i19 = 0;
        while (i19 < 3) {
            int[] iArr = this.mFrameBuffer;
            if (iArr[i19] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, i19);
                this.mFrameBuffer[i19] = 0;
            }
            int[] iArr2 = this.mTextureid;
            if (iArr2[i19] != 0) {
                GLES20.glDeleteTextures(1, iArr2, i19);
                this.mTextureid[i19] = 0;
            }
            i18 = (i19 != 0 || i16 * i17 >= 921600) ? i18 * 2 : i18 * 1;
            GLES20.glGenFramebuffers(1, this.mFrameBuffer, i19);
            GLES20.glBindFramebuffer(36160, this.mFrameBuffer[i19]);
            GLES20.glGenTextures(1, this.mTextureid, i19);
            GLES20.glBindTexture(3553, this.mTextureid[i19]);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i16 / i18, i17 / i18, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mTextureid[i19], 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            i19++;
        }
        this.mWidth = i16;
        this.mHeight = i17;
    }
}
