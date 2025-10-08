package com.tencent.tavkit.ciimage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.DecoderUtils;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tavkit.composition.model.TAVVideoConfiguration;
import com.tencent.tavkit.utils.MathUtils;
import com.tencent.tavkit.utils.TAVBitmapUtils;
import com.tencent.tavkit.utils.Utils;
import ie0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;

/* loaded from: classes13.dex */
public class CIImage implements Cloneable {
    private static Bitmap.Config[] SUPPORT_CONFIGS = {Bitmap.Config.ALPHA_8, Bitmap.Config.RGB_565, Bitmap.Config.ARGB_4444, Bitmap.Config.ARGB_8888};
    private final String TAG;
    private byte _hellAccFlag_;
    private float alpha;
    private Bitmap bitmap;
    private CGRect frame;
    private boolean isHardMode;
    private final List<CIImage> overlayImages;
    private int preferRotation;
    private int rotation;
    private final CGSize size;
    private String textureCacheKey;
    private TextureInfo textureInfo;
    private Matrix transform;

    /* renamed from: com.tencent.tavkit.ciimage.CIImage$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$tavkit$composition$model$TAVVideoConfiguration$TAVVideoConfigurationContentMode;

        static {
            int[] iArr = new int[TAVVideoConfiguration.TAVVideoConfigurationContentMode.values().length];
            $SwitchMap$com$tencent$tavkit$composition$model$TAVVideoConfiguration$TAVVideoConfigurationContentMode = iArr;
            try {
                iArr[TAVVideoConfiguration.TAVVideoConfigurationContentMode.aspectFit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$tavkit$composition$model$TAVVideoConfiguration$TAVVideoConfigurationContentMode[TAVVideoConfiguration.TAVVideoConfigurationContentMode.aspectFill.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$tavkit$composition$model$TAVVideoConfiguration$TAVVideoConfigurationContentMode[TAVVideoConfiguration.TAVVideoConfigurationContentMode.scaleToFit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public CIImage(CGSize cGSize) {
        String str = "CIImage@" + Integer.toHexString(hashCode());
        this.TAG = str;
        this.overlayImages = new ArrayList();
        this.isHardMode = false;
        this.alpha = 1.0f;
        Logger.v(str, "CIImage() called with: renderSize = [" + cGSize + "]");
        this.size = cGSize;
    }

    private void addOverlayImage(CIImage cIImage) {
        synchronized (this) {
            this.overlayImages.add(cIImage);
        }
    }

    private Bitmap checkBitmapConfig(Bitmap bitmap) {
        return Arrays.binarySearch(SUPPORT_CONFIGS, bitmap.getConfig()) < 0 ? transcodeBitmap(bitmap) : bitmap;
    }

    private Bitmap decodeBitmap(String str, CGSize cGSize) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tavkit/ciimage/CIImage", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/tavkit/ciimage/CIImage", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = cGSize != null ? (int) (options.outWidth / cGSize.width) : 1;
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(options2);
        arrayList2.add(str);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/tavkit/ciimage/CIImage", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList2.get(0), (BitmapFactory.Options) arrayList2.get(1));
        a.e(obj2, bitmapDecodeFile, "com/tencent/tavkit/ciimage/CIImage", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        return bitmapDecodeFile;
    }

    private Matrix getImageTextureMatrix() {
        Matrix matrix = new Matrix();
        matrix.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f});
        return matrix;
    }

    private Bitmap transcodeBitmap(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tavkit/ciimage/CIImage", "transcodeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/tavkit/ciimage/CIImage", "transcodeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public void applyFillInFrame(CGRect cGRect, TAVVideoConfiguration.TAVVideoConfigurationContentMode tAVVideoConfigurationContentMode) {
        Matrix matrix = new Matrix();
        int i16 = AnonymousClass1.$SwitchMap$com$tencent$tavkit$composition$model$TAVVideoConfiguration$TAVVideoConfigurationContentMode[tAVVideoConfigurationContentMode.ordinal()];
        if (i16 == 1) {
            matrix.postConcat(MathUtils.transformBySourceRectFit(getExtent(), cGRect));
            imageByApplyingTransform(matrix);
            return;
        }
        if (i16 == 2) {
            matrix.postConcat(MathUtils.transformBySourceRectFill(getExtent(), cGRect));
            imageByApplyingTransform(matrix);
        } else {
            if (i16 != 3) {
                return;
            }
            Matrix matrix2 = new Matrix();
            matrix2.postScale(cGRect.size.width / getExtent().size.width, cGRect.size.height / getExtent().size.height);
            matrix.postConcat(matrix2);
            Matrix matrix3 = new Matrix();
            PointF pointF = cGRect.origin;
            matrix3.postTranslate(pointF.x, pointF.y);
            matrix.postConcat(matrix3);
            imageByApplyingTransform(matrix);
        }
    }

    public void applyFixInSize(CGSize cGSize, TAVVideoConfiguration.TAVVideoConfigurationContentMode tAVVideoConfigurationContentMode) {
        if (Utils.isSizeValid(cGSize)) {
            int i16 = AnonymousClass1.$SwitchMap$com$tencent$tavkit$composition$model$TAVVideoConfiguration$TAVVideoConfigurationContentMode[tAVVideoConfigurationContentMode.ordinal()];
            CGSize cGSizeSizeFit = i16 != 1 ? i16 != 2 ? i16 != 3 ? MathUtils.sizeFit(this.size, cGSize) : MathUtils.sizeScale(this.size, cGSize) : MathUtils.sizeFill(this.size, cGSize) : MathUtils.sizeFit(this.size, cGSize);
            Matrix matrix = new Matrix();
            float f16 = cGSizeSizeFit.width;
            CGSize cGSize2 = this.size;
            matrix.postScale(f16 / cGSize2.width, cGSizeSizeFit.height / cGSize2.height);
            imageByApplyingTransform(matrix);
            CGSize cGSize3 = this.size;
            cGSize3.height = cGSizeSizeFit.height;
            cGSize3.width = cGSizeSizeFit.width;
        }
    }

    public void applyFlip(boolean z16, boolean z17) {
        if (z16 || z17) {
            float f16 = z16 ? -1.0f : 1.0f;
            float f17 = z16 ? this.size.width : 0.0f;
            float f18 = z17 ? -1.0f : 1.0f;
            float f19 = z17 ? this.size.height : 0.0f;
            Matrix matrix = new Matrix();
            matrix.postScale(f16, f18);
            matrix.postTranslate(f17, f19);
            imageByApplyingTransform(matrix);
        }
    }

    public void applyPreferRotation() {
        applyPreferRotation(0);
    }

    @Deprecated
    public Bitmap convertToBitmap() {
        return TAVGLUtils.saveBitmap(this);
    }

    public void draw(TextureFilter textureFilter) {
        TextureInfo drawTextureInfo = getDrawTextureInfo();
        if (drawTextureInfo != null) {
            Logger.v(this.TAG, "draw: with drawTexture = " + drawTextureInfo + ", filter = " + textureFilter);
            textureFilter.applyFilter(drawTextureInfo, this.transform, drawTextureInfo.getTextureMatrix(), this.alpha, this.frame);
        }
        if (this.overlayImages.isEmpty()) {
            return;
        }
        Logger.v(this.TAG, "draw: with: draw overlayImages = " + this.overlayImages + ", filter = " + textureFilter);
        Iterator<CIImage> it = this.overlayImages.iterator();
        while (it.hasNext()) {
            it.next().draw(textureFilter);
        }
    }

    public float getAlpha() {
        return this.alpha;
    }

    public TextureInfo getDrawTextureInfo() {
        TextureInfo textureInfo = this.textureInfo;
        if (textureInfo != null) {
            return textureInfo;
        }
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        if (this.textureCacheKey == null) {
            this.textureCacheKey = String.valueOf(hashCode());
        }
        TextureInfo textureInfo2 = ThreadLocalTextureCache.getInstance().getTextureInfo(this.textureCacheKey);
        if (eGLContextEglGetCurrentContext != null && textureInfo2 != null && !textureInfo2.isReleased()) {
            return textureInfo2;
        }
        if (this.bitmap == null) {
            return null;
        }
        TextureInfo textureInfo3 = new TextureInfo(RenderContext.createTexture(3553), 3553, this.bitmap.getWidth(), this.bitmap.getHeight(), getImageTextureMatrix(), this.preferRotation);
        GLES20.glBindTexture(3553, textureInfo3.textureID);
        GLUtils.texImage2D(3553, 0, this.bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        ThreadLocalTextureCache.getInstance().putTextureInfo(this.textureCacheKey, textureInfo3);
        Logger.v(this.TAG, "getDrawTextureInfo: bind bitmap texture, texture = " + textureInfo3 + ", eglContext = " + eGLContextEglGetCurrentContext);
        if (this.isHardMode) {
            this.bitmap.recycle();
            this.bitmap = null;
            Logger.v(this.TAG, "getDrawTextureInfo: isHardMode, bitmap.recycle()");
        }
        return textureInfo3;
    }

    public CGRect getExtent() {
        return new CGRect(new PointF(0.0f, 0.0f), this.size);
    }

    public CGSize getSize() {
        return this.size;
    }

    public Matrix getTransform() {
        return this.transform;
    }

    public CIImage imageApplyFillInFrame(CGRect cGRect, TAVVideoConfiguration.TAVVideoConfigurationContentMode tAVVideoConfigurationContentMode) {
        TAVVideoConfiguration.TAVVideoConfigurationContentMode tAVVideoConfigurationContentMode2 = TAVVideoConfiguration.TAVVideoConfigurationContentMode.aspectFit;
        applyFillInFrame(cGRect, tAVVideoConfigurationContentMode);
        return this;
    }

    public CIImage imageByApplyingTransform(Matrix matrix) {
        if (this.transform == null) {
            this.transform = new Matrix();
        }
        this.transform.postConcat(matrix);
        Logger.v(this.TAG, "imageByApplyingTransform() called with: in transform = [" + matrix + "], result transform = " + this.transform);
        return this;
    }

    public CIImage imageByCompositingOverImage(CIImage cIImage) {
        Logger.v(this.TAG, "imageByCompositingOverImage() called with: destImage = [" + cIImage + "]");
        cIImage.addOverlayImage(this);
        return cIImage;
    }

    public CIImage imageByCroppingToRect(CGRect cGRect) {
        if (!Utils.isRectValid(cGRect)) {
            return this;
        }
        Logger.v(this.TAG, "imageByCroppingToRect: frame = [" + cGRect + "]");
        CGSize cGSize = this.size;
        CGSize cGSize2 = cGRect.size;
        cGSize.width = cGSize2.width;
        cGSize.height = cGSize2.height;
        if (this.rotation % 2 != 0) {
            PointF pointF = cGRect.origin;
            this.frame = new CGRect(pointF.y, pointF.x, cGSize2.height, cGSize2.width);
        } else {
            this.frame = cGRect.m289clone();
        }
        PointF pointF2 = cGRect.origin;
        if (pointF2.x != 0.0f || pointF2.y != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.postTranslate(-pointF2.x, -pointF2.y);
            imageByApplyingTransform(matrix);
        }
        return this;
    }

    public boolean isCanvasImage() {
        return this.bitmap == null && this.textureInfo == null;
    }

    public synchronized void release() {
        Logger.d(this.TAG, "release() start");
        Bitmap bitmap = this.bitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.bitmap.recycle();
            this.bitmap = null;
        }
        TextureInfo textureInfo = ThreadLocalTextureCache.getInstance().getTextureInfo(this.textureCacheKey);
        if (textureInfo != null) {
            textureInfo.release();
            ThreadLocalTextureCache.getInstance().remove(this.textureCacheKey);
        }
        for (CIImage cIImage : this.overlayImages) {
            if (cIImage != null) {
                cIImage.release();
            }
        }
        this.overlayImages.clear();
        Logger.d(this.TAG, "release() end");
    }

    public void reset() {
        Logger.v(this.TAG, "reset() called, before transform = " + this.transform);
        if (this.transform != null) {
            this.transform = null;
        }
    }

    public CIImage safeApplyTransform(Matrix matrix) {
        if (matrix == null || matrix.isIdentity()) {
            return this;
        }
        Logger.v(this.TAG, "safeApplyTransform: transform = [" + matrix + "]");
        float f16 = getExtent().origin.x + (getExtent().size.width / 2.0f);
        float f17 = getExtent().origin.y + (getExtent().size.height / 2.0f);
        Matrix matrix2 = new Matrix();
        matrix2.postTranslate(-f16, -f17);
        matrix2.postConcat(matrix);
        Matrix matrix3 = new Matrix();
        matrix3.postTranslate(f16, f17);
        matrix2.postConcat(matrix3);
        return imageByApplyingTransform(matrix2);
    }

    public void setAlpha(float f16) {
        this.alpha = f16;
    }

    public void setHardMode(boolean z16) {
        this.isHardMode = z16;
    }

    public CIImage simpleClone() {
        CIImage cIImage = new CIImage(this.size.m290clone());
        cIImage.textureInfo = this.textureInfo;
        cIImage.preferRotation = this.preferRotation;
        cIImage.bitmap = this.bitmap;
        cIImage.alpha = this.alpha;
        return cIImage;
    }

    public String toString() {
        return "CIImage{hash=" + Integer.toHexString(hashCode()) + ", size=" + this.size + ", textureInfo=" + this.textureInfo + ", bitmap=" + this.bitmap + ", transform=" + this.transform + ", frame=" + this.frame + ", overlayImages=" + this.overlayImages + '}';
    }

    public void applyPreferRotation(int i16) {
        TextureInfo drawTextureInfo = getDrawTextureInfo();
        if (drawTextureInfo == null) {
            return;
        }
        this.rotation = i16 + drawTextureInfo.preferRotation;
        Logger.i("nero", "applyPreferRotation: textureInfo.preferRotation = " + this.rotation);
        if (this.rotation == 0) {
            return;
        }
        Logger.v(this.TAG, "applyPreferRotation: textureInfo.preferRotation = " + this.rotation);
        Matrix matrix = new Matrix();
        DecoderUtils.getRotationMatrix(matrix, this.rotation, (float) drawTextureInfo.width, (float) drawTextureInfo.height);
        imageByApplyingTransform(matrix);
        if (this.rotation % 2 == 1) {
            CGSize cGSize = this.size;
            cGSize.width = drawTextureInfo.height;
            cGSize.height = drawTextureInfo.width;
        }
    }

    /* renamed from: clone */
    public CIImage m297clone() {
        CIImage cIImage = new CIImage(this.size.m290clone());
        cIImage.textureInfo = this.textureInfo;
        cIImage.textureCacheKey = this.textureCacheKey;
        cIImage.bitmap = this.bitmap;
        cIImage.preferRotation = this.preferRotation;
        cIImage.transform = new Matrix(this.transform);
        CGRect cGRect = this.frame;
        cIImage.frame = cGRect != null ? new CGRect(cGRect.origin, cGRect.size) : null;
        cIImage.overlayImages.clear();
        cIImage.overlayImages.addAll(this.overlayImages);
        cIImage.alpha = this.alpha;
        return cIImage;
    }

    public CIImage(TextureInfo textureInfo) {
        String str = "CIImage@" + Integer.toHexString(hashCode());
        this.TAG = str;
        this.overlayImages = new ArrayList();
        this.isHardMode = false;
        this.alpha = 1.0f;
        Logger.v(str, "CIImage() called with: textureInfo = [" + textureInfo + "]");
        this.textureInfo = textureInfo;
        this.size = new CGSize((float) textureInfo.width, (float) textureInfo.height);
    }

    public CIImage(Bitmap bitmap) {
        String str = "CIImage@" + Integer.toHexString(hashCode());
        this.TAG = str;
        this.overlayImages = new ArrayList();
        this.isHardMode = false;
        this.alpha = 1.0f;
        Logger.v(str, "CIImage() called with: bitmap = [" + bitmap + "]");
        this.bitmap = checkBitmapConfig(bitmap);
        this.size = new CGSize((float) bitmap.getWidth(), (float) bitmap.getHeight());
    }

    public CIImage(String str) {
        this(str, null);
    }

    public CIImage(String str, CGSize cGSize) {
        String str2 = "CIImage@" + Integer.toHexString(hashCode());
        this.TAG = str2;
        this.overlayImages = new ArrayList();
        this.isHardMode = false;
        this.alpha = 1.0f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.preferRotation = TAVBitmapUtils.readImagePreferRotation(str);
        Bitmap bitmapDecodeBitmap = decodeBitmap(str, cGSize);
        this.bitmap = bitmapDecodeBitmap;
        Bitmap bitmapCheckBitmapConfig = checkBitmapConfig(bitmapDecodeBitmap);
        this.bitmap = bitmapCheckBitmapConfig;
        if (bitmapCheckBitmapConfig != null) {
            CGSize cGSize2 = new CGSize(this.bitmap.getWidth(), this.bitmap.getHeight());
            this.size = cGSize2;
            Logger.v(str2, "CIImage() called with: imagePath = [" + str + "], sampleSize = " + cGSize + ", BitmapFactory.decodeFile cons ms = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", outBitmapSize = " + cGSize2);
            return;
        }
        Logger.e(str2, "CIImage: \u56fe\u7247\u89e3\u7801\u5931\u8d25\uff01imagePath = " + str);
        this.size = new CGSize();
    }
}
