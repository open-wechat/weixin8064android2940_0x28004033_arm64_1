package com.tencent.liteav.videobase.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.k;
import com.tencent.liteav.videobase.base.GLConstants;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class OpenGlUtils {
    private static final String TAG = "OpenGlUtils";

    /* renamed from: com.tencent.liteav.videobase.utils.OpenGlUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28321a;

        static {
            int[] iArr = new int[k.values().length];
            f28321a = iArr;
            try {
                iArr[k.ROTATION_90.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28321a[k.ROTATION_180.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28321a[k.ROTATION_270.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28321a[k.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void attachTextureToFrameBuffer(int i16, int i17) {
        GLES20.glBindFramebuffer(36160, i17);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i16, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public static void bindFramebuffer(int i16, int i17) {
        GLES20.glBindFramebuffer(i16, i17);
    }

    public static void bindTexture(int i16, int i17) {
        GLES20.glBindTexture(i16, i17);
    }

    public static void checkGlError(String str) {
    }

    public static void convertYuvFormat(GLConstants.PixelFormatType pixelFormatType, Object obj, GLConstants.PixelFormatType pixelFormatType2, Object obj2, int i16, int i17) {
        int value = pixelFormatType.getValue();
        int value2 = pixelFormatType2.getValue();
        boolean z16 = obj instanceof ByteBuffer;
        if ((z16 && (obj2 instanceof ByteBuffer)) ? nativeConvertYuvFormatBufferToBuffer(value, (ByteBuffer) obj, value2, (ByteBuffer) obj2, i16, i17) : (z16 && (obj2 instanceof byte[])) ? nativeConvertYuvFormatBufferToArray(value, (ByteBuffer) obj, value2, (byte[]) obj2, i16, i17) : ((obj instanceof byte[]) && (obj2 instanceof ByteBuffer)) ? nativeConvertYuvFormatArrayToBuffer(value, (byte[]) obj, value2, (ByteBuffer) obj2, i16, i17) : nativeConvertYuvFormatArrayToArray(value, (byte[]) obj, value2, (byte[]) obj2, i16, i17)) {
            return;
        }
        throw new IllegalArgumentException("Do not support " + pixelFormatType + " to " + pixelFormatType2);
    }

    public static FloatBuffer createNormalCubeVerticesBuffer() {
        float[] fArr = GLConstants.f28174d;
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).position(0);
    }

    public static int createTexture(int i16, int i17, int i18, int i19) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        LiteavLog.d(TAG, "glGenTextures textureId: " + iArr[0]);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, i18, i16, i17, 0, i19, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        return iArr[0];
    }

    public static FloatBuffer createTextureCoordsBuffer(k kVar, boolean z16, boolean z17) {
        float[] fArr = GLConstants.f28175e;
        float[] fArr2 = new float[fArr.length];
        initTextureCoordsBuffer(fArr2, kVar, z16, z17);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr2).position(0);
        return floatBufferAsFloatBuffer;
    }

    public static void deleteFrameBuffer(int i16) {
        if (i16 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i16}, 0);
        }
    }

    public static void deleteShaderId(int i16) {
        if (i16 != -1) {
            GLES20.glDeleteShader(i16);
        }
    }

    public static void deleteTexture(int i16) {
        if (i16 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i16}, 0);
        }
    }

    public static void detachTextureFromFrameBuffer(int i16) {
        GLES20.glBindFramebuffer(36160, i16);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    private static float flip(float f16) {
        return f16 == 0.0f ? 1.0f : 0.0f;
    }

    public static int generateFrameBufferId() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        return iArr[0];
    }

    public static int generateTextureOES() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iArr[0];
    }

    public static Object getCurrentContext() {
        return LiteavSystemInfo.getSystemOSVersionInt() >= 17 ? EGL14.eglGetCurrentContext() : ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
    }

    public static long getGLContextNativeHandle(Object obj) {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 17 || !(obj instanceof android.opengl.EGLContext)) {
            return 0L;
        }
        return LiteavSystemInfo.getSystemOSVersionInt() >= 21 ? ((android.opengl.EGLContext) obj).getNativeHandle() : ((android.opengl.EGLContext) obj).getHandle();
    }

    public static int getGLErrorCount() {
        int i16 = 0;
        while (GLES20.glGetError() != 0) {
            i16++;
        }
        return i16;
    }

    public static void glViewport(int i16, int i17, int i18, int i19) {
        GLES20.glViewport(i16, i17, i18, i19);
    }

    public static void initTextureCoordsBuffer(float[] fArr, k kVar, boolean z16, boolean z17) {
        float[] fArr2 = GLConstants.f28175e;
        if (kVar != null) {
            int i16 = AnonymousClass1.f28321a[kVar.ordinal()];
            if (i16 == 1) {
                fArr2 = GLConstants.f28177g;
            } else if (i16 == 2) {
                fArr2 = GLConstants.f28178h;
            } else if (i16 == 3) {
                fArr2 = GLConstants.f28176f;
            }
        }
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        if (z16) {
            fArr[0] = flip(fArr[0]);
            fArr[2] = flip(fArr[2]);
            fArr[4] = flip(fArr[4]);
            fArr[6] = flip(fArr[6]);
        }
        if (z17) {
            fArr[1] = flip(fArr[1]);
            fArr[3] = flip(fArr[3]);
            fArr[5] = flip(fArr[5]);
            fArr[7] = flip(fArr[7]);
        }
    }

    public static boolean isNoGLContext(Object obj) {
        return obj instanceof EGLContext ? obj.equals(EGL10.EGL_NO_CONTEXT) : (obj instanceof android.opengl.EGLContext) && getGLContextNativeHandle(obj) == 0;
    }

    public static int loadTexture(Bitmap bitmap, int i16, boolean z16) {
        int[] iArr = new int[1];
        if (i16 == -1) {
            GLES20.glGenTextures(1, iArr, 0);
            LiteavLog.d(TAG, "glGenTextures textureId: " + iArr[0]);
            bindTexture(3553, iArr[0]);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            bindTexture(3553, i16);
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
            iArr[0] = i16;
        }
        if (z16) {
            bitmap.recycle();
        }
        return iArr[0];
    }

    public static void loadYuv420DataToTextures(ByteBuffer byteBuffer, int i16, int i17, int i18, int[] iArr) {
        if (byteBuffer.isDirect()) {
            nativeLoadYuv420ByteBufferToTextures(byteBuffer, i16, i17, i18, iArr);
        } else {
            nativeLoadYuv420ByteArrayToTextures(byteBuffer.array(), i16, i17, i18, iArr);
        }
    }

    private static native boolean nativeConvertYuvFormatArrayToArray(int i16, byte[] bArr, int i17, byte[] bArr2, int i18, int i19);

    private static native boolean nativeConvertYuvFormatArrayToBuffer(int i16, byte[] bArr, int i17, ByteBuffer byteBuffer, int i18, int i19);

    private static native boolean nativeConvertYuvFormatBufferToArray(int i16, ByteBuffer byteBuffer, int i17, byte[] bArr, int i18, int i19);

    private static native boolean nativeConvertYuvFormatBufferToBuffer(int i16, ByteBuffer byteBuffer, int i17, ByteBuffer byteBuffer2, int i18, int i19);

    public static native void nativeCopyDataFromByteArrayToByteBuffer(byte[] bArr, ByteBuffer byteBuffer, int i16);

    public static native void nativeCopyDataFromByteBufferToByteArray(ByteBuffer byteBuffer, byte[] bArr, int i16);

    public static native void nativeCopyDataFromByteBufferToByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i16);

    public static native void nativeCopyYuvFromByteBufferToByteBuffer(ByteBuffer byteBuffer, int i16, ByteBuffer byteBuffer2, int i17, int i18, int i19, int i26);

    private static native void nativeLoadYuv420ByteArrayToTextures(byte[] bArr, int i16, int i17, int i18, int[] iArr);

    private static native void nativeLoadYuv420ByteBufferToTextures(ByteBuffer byteBuffer, int i16, int i17, int i18, int[] iArr);

    public static void readPixels(int i16, int i17, int i18, int i19, Object obj) {
        if (obj instanceof Buffer) {
            Buffer buffer = (Buffer) obj;
            buffer.position(0);
            GLES20.glReadPixels(i16, i17, i18, i19, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, buffer);
        } else if (obj instanceof byte[]) {
            GLES20.glReadPixels(i16, i17, i18, i19, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, ByteBuffer.wrap((byte[]) obj));
        } else {
            LiteavLog.e(TAG, "read pixels failed due to unsupport object. ".concat(String.valueOf(obj)));
        }
    }

    public static Point reverseMappingPoint(GLConstants.GLScaleType gLScaleType, k kVar, Point point, Size size, Size size2) {
        float f16 = (size2.width * 1.0f) / size.width;
        float f17 = (size2.height * 1.0f) / size.height;
        Matrix matrix = new Matrix();
        matrix.setTranslate((-size.width) / 2.0f, (-size.height) / 2.0f);
        if (gLScaleType == GLConstants.GLScaleType.CENTER_CROP) {
            float fMin = Math.min(f16, f17);
            matrix.postScale(fMin, fMin);
        } else if (gLScaleType == GLConstants.GLScaleType.FILL) {
            matrix.postScale(f16, f17);
        } else if (gLScaleType == GLConstants.GLScaleType.FIT_CENTER) {
            float fMax = Math.max(f16, f17);
            matrix.postScale(fMax, fMax);
        }
        matrix.postRotate(360 - kVar.mValue);
        if (kVar == k.ROTATION_90 || kVar == k.ROTATION_270) {
            matrix.postTranslate(size2.height / 2.0f, size2.width / 2.0f);
        } else {
            matrix.postTranslate(size2.width / 2.0f, size2.height / 2.0f);
        }
        float[] fArr = new float[2];
        matrix.mapPoints(fArr, new float[]{point.x, point.y});
        return new Point((int) fArr[0], (int) fArr[1]);
    }

    public static int loadTexture(int i16, Buffer buffer, int i17, int i18, int i19) {
        int[] iArr = new int[1];
        if (i19 == -1) {
            GLES20.glGenTextures(1, iArr, 0);
            LiteavLog.d(TAG, "glGenTextures textureId: " + iArr[0]);
            bindTexture(3553, iArr[0]);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glTexImage2D(3553, 0, i16, i17, i18, 0, i16, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, buffer);
        } else {
            bindTexture(3553, i19);
            GLES20.glTexSubImage2D(3553, 0, 0, 0, i17, i18, i16, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, buffer);
            iArr[0] = i19;
        }
        return iArr[0];
    }
}
