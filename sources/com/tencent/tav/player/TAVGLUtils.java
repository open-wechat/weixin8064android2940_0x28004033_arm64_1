package com.tencent.tav.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tav.decoder.logger.Logger;
import ie0.a;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import je0.c;

/* loaded from: classes11.dex */
public class TAVGLUtils {
    private static final String TAG = "TAVGLUtils";
    private byte _hellAccFlag_;

    public static String convertStreamToString(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream, rv.f32703b).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    public static boolean isSupportGLOES3() {
        String strGlGetString = GLES20.glGetString(7939);
        return strGlGetString != null && strGlGetString.contains("GL_OES_EGL_image_external_essl3");
    }

    public static boolean isSupportGLSL3() {
        String strGlGetString = GLES20.glGetString(35724);
        return strGlGetString != null && strGlGetString.contains("OpenGL ES GLSL ES 3");
    }

    public static float lerp(float f16, float f17, float f18) {
        return (f16 * (1.0f - f18)) + (f17 * f18);
    }

    public static String loadShaderCode(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(str);
                String strConvertStreamToString = convertStreamToString(inputStreamOpen);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                return strConvertStreamToString;
            } catch (Exception e16) {
                Logger.e(TAG, "loadShaderCode", e16);
                if (inputStreamOpen == null) {
                    return "";
                }
                try {
                    inputStreamOpen.close();
                    return "";
                } catch (IOException unused2) {
                    return "";
                }
            }
        } catch (Throwable th6) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused3) {
                }
            }
            throw th6;
        }
    }

    public static Bitmap saveBitmap(int i16, int i17, int i18) {
        int[] iArr = new int[1];
        GLES20.glBindTexture(3553, i16);
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i16, 0);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i17 * i18 * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.rewind();
        GLES20.glReadPixels(0, 0, i17, i18, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferAllocateDirect);
        Bitmap.Config config = Bitmap.Config.ARGB_4444;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tav/player/TAVGLUtils", "saveBitmap", "(III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/tav/player/TAVGLUtils", "saveBitmap", "(III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        byteBufferAllocateDirect.rewind();
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        GLES20.glBindTexture(3553, 0);
        return bitmapCreateBitmap;
    }
}
