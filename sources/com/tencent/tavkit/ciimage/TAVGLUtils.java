package com.tencent.tavkit.ciimage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Environment;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.RenderContext;
import ie0.a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes13.dex */
public class TAVGLUtils {
    private static final String TAG = "TAVGLUtils";
    private static final String TAV_DEBUG_IMAGE_DIR = Environment.getExternalStorageDirectory().getPath() + "/DCIM/oes\u8c03\u8bd5\u56fe\u7247";
    private byte _hellAccFlag_;

    private static TextureInfo checkTextureInfo(TextureInfo textureInfo) {
        if (textureInfo.textureType == 3553) {
            return textureInfo;
        }
        TextureInfo textureInfo2 = new TextureInfo(RenderContext.createTexture(3553), 3553, textureInfo.width, textureInfo.height, null, 0);
        TextureFilter textureFilter = new TextureFilter();
        textureFilter.setOutputTextureInfo(textureInfo2);
        textureFilter.applyFilter(textureInfo, null, textureInfo.getTextureMatrix(), 1.0f, null);
        return textureInfo2;
    }

    public static File newDebugImageFile(int i16, int i17, int i18) {
        String str = Long.toHexString(System.currentTimeMillis()) + "_id=" + i16 + "_" + i17 + "_" + i18 + ".png";
        String str2 = TAV_DEBUG_IMAGE_DIR;
        File file = new File(str2);
        if (file.exists() || file.mkdir()) {
            return new File(str2, str);
        }
        throw new RuntimeException("mkdir return false, path = " + file.getAbsolutePath());
    }

    public static Bitmap saveBitmap(int i16, int i17, int i18) {
        return saveBitmap(i16, 3553, i17, i18);
    }

    public static void saveBitmapToFile(TextureInfo textureInfo) throws IOException {
        saveBitmapToFile(textureInfo, newDebugImageFile(textureInfo.textureID, textureInfo.width, textureInfo.height));
    }

    public static Bitmap saveBitmap(int i16, int i17, int i18, int i19) {
        return saveBitmap(new TextureInfo(i16, i17, i18, i19, 0));
    }

    public static Bitmap saveBitmap(CIImage cIImage) {
        TextureInfo textureInfoNewTextureInfo = CIContext.newTextureInfo(cIImage.getSize().width, cIImage.getSize().height);
        CIImageFilter cIImageFilter = new CIImageFilter();
        cIImageFilter.setOutputTextureInfo(textureInfoNewTextureInfo);
        cIImage.draw(cIImageFilter);
        return saveBitmap(textureInfoNewTextureInfo);
    }

    public static void saveBitmapToFile(TextureInfo textureInfo, File file) throws IOException {
        saveBitmapToFile(saveBitmap(textureInfo), file);
    }

    public static Bitmap saveBitmap(TextureInfo textureInfo) {
        TextureInfo textureInfoCheckTextureInfo = checkTextureInfo(textureInfo);
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureInfoCheckTextureInfo.textureID, 0);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(textureInfoCheckTextureInfo.width * textureInfoCheckTextureInfo.height * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.rewind();
        GLES20.glReadPixels(0, 0, textureInfoCheckTextureInfo.width, textureInfoCheckTextureInfo.height, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferAllocateDirect);
        int i16 = textureInfoCheckTextureInfo.width;
        int i17 = textureInfoCheckTextureInfo.height;
        Bitmap.Config config = Bitmap.Config.ARGB_4444;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tavkit/ciimage/TAVGLUtils", "saveBitmap", "(Lcom/tencent/tav/coremedia/TextureInfo;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/tavkit/ciimage/TAVGLUtils", "saveBitmap", "(Lcom/tencent/tav/coremedia/TextureInfo;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        byteBufferAllocateDirect.rewind();
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        return bitmapCreateBitmap;
    }

    public static void saveBitmapToFile(Bitmap bitmap) throws IOException {
        saveBitmapToFile(bitmap, newDebugImageFile(0, bitmap.getWidth(), bitmap.getHeight()));
    }

    public static void saveBitmapToFile(Bitmap bitmap, File file) throws IOException {
        if (file.createNewFile()) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArray);
            fileOutputStream.flush();
            fileOutputStream.close();
            return;
        }
        throw new RuntimeException("createNewFile return false, path = " + file.getAbsolutePath());
    }
}
