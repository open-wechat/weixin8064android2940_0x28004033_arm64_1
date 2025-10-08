package com.tencent.tav.decoder;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.Surface;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.report.AverageTimeReporter;
import ie0.a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class ImageDecoder implements IVideoDecoder {
    public static final CGSize IMAGE_DECODE_SIZE = new CGSize(720.0f, 1280.0f);
    private static final String TAG = "ImageDecoder";
    private byte _hellAccFlag_;
    private Bitmap bitmap;
    private CGSize displaySize;
    private String sourceImagePath;
    private TextureInfo textureInfo;
    private CMTimeRange timeRange;
    private int preferRotation = 0;
    private CMTime currentDecoderTime = CMTime.CMTimeInvalid;
    private CMTime frameDuration = new CMTime(1, 30);
    private long threadId = -1;

    private void checkThread() {
        long j16 = this.threadId;
        if (j16 == -1 || j16 == Thread.currentThread().getId()) {
            return;
        }
        Logger.e(TAG, "\u7ebf\u7a0b\u4e0d\u5bf9\uff0c\u6ce8\u610fEGL\u76f8\u5173\u7684\u6cc4\u9732\u95ee\u9898\uff01threadId = " + this.threadId + ", Thread.currentThread() name = " + Thread.currentThread().getName(), new RuntimeException());
    }

    private synchronized TextureInfo createTexture() {
        TextureInfo textureInfo = this.textureInfo;
        if (textureInfo != null && !textureInfo.isReleased()) {
            return this.textureInfo;
        }
        if (this.bitmap == null) {
            this.bitmap = decodeBitmap(this.sourceImagePath, this.displaySize);
            this.preferRotation = readImagePreferRotation(this.sourceImagePath);
        }
        if (this.bitmap == null) {
            return null;
        }
        this.threadId = Thread.currentThread().getId();
        TextureInfo textureInfo2 = new TextureInfo(RenderContext.createTexture(3553), 3553, this.bitmap.getWidth(), this.bitmap.getHeight(), getImageTextureMatrix(), this.preferRotation);
        this.textureInfo = textureInfo2;
        GLES20.glBindTexture(3553, textureInfo2.textureID);
        GLUtils.texImage2D(3553, 0, this.bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        return this.textureInfo;
    }

    private Bitmap decodeBitmap(String str, CGSize cGSize) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tav/decoder/ImageDecoder", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/tav/decoder/ImageDecoder", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = cGSize != null ? (int) (options.outWidth / cGSize.width) : 1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(options2);
        arrayList2.add(str);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/tav/decoder/ImageDecoder", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList2.get(0), (BitmapFactory.Options) arrayList2.get(1));
        a.e(obj2, bitmapDecodeFile, "com/tencent/tav/decoder/ImageDecoder", "decodeBitmap", "(Ljava/lang/String;Lcom/tencent/tav/coremedia/CGSize;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        return bitmapDecodeFile;
    }

    public static CGSize getDefaultOutputImageSize(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/tav/decoder/ImageDecoder", "getDefaultOutputImageSize", "(Ljava/lang/String;)Lcom/tencent/tav/coremedia/CGSize;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/tav/decoder/ImageDecoder", "getDefaultOutputImageSize", "(Ljava/lang/String;)Lcom/tencent/tav/coremedia/CGSize;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = (int) (options.outWidth / IMAGE_DECODE_SIZE.width);
        options2.inJustDecodeBounds = true;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(options2);
        arrayList2.add(str);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/tav/decoder/ImageDecoder", "getDefaultOutputImageSize", "(Ljava/lang/String;)Lcom/tencent/tav/coremedia/CGSize;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        a.e(obj2, BitmapFactory.decodeFile((String) arrayList2.get(0), (BitmapFactory.Options) arrayList2.get(1)), "com/tencent/tav/decoder/ImageDecoder", "getDefaultOutputImageSize", "(Ljava/lang/String;)Lcom/tencent/tav/coremedia/CGSize;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        int i16 = options2.outWidth;
        int i17 = options2.outHeight;
        return readImagePreferRotation(str) % 2 == 1 ? new CGSize(i17, i16) : new CGSize(i16, i17);
    }

    private Matrix getImageTextureMatrix() {
        Matrix matrix = new Matrix();
        matrix.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f});
        return matrix;
    }

    private static int readImagePreferRotation(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 2;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 1;
            }
            return 3;
        } catch (IOException e16) {
            Logger.e(TAG, "readImagePreferRotation", e16);
            return 0;
        }
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public AverageTimeReporter getDecodePerformance() {
        return null;
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public long getPreReadCost() {
        return 0L;
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public String getSourcePath() {
        return this.sourceImagePath;
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public TextureInfo getTextureInfo() {
        return this.textureInfo;
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public boolean hasTrack() {
        return this.sourceImagePath != null;
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public void init(String str, CGSize cGSize, IDecoderTrack.SurfaceCreator surfaceCreator) {
        this.sourceImagePath = str;
        this.displaySize = cGSize;
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public boolean isLastFrameValid() {
        return true;
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public CMTime nextFrameTime(CMTime cMTime) {
        return cMTime.add(this.frameDuration);
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public ByteBuffer outputBuffer() {
        return null;
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public Surface outputSurface() {
        return null;
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public CMSampleState readSample() {
        return readSample(this.currentDecoderTime.add(this.frameDuration));
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public CMSampleBuffer readVideoSampleBuffer(CMTime cMTime) {
        CMSampleState sample = readSample(cMTime);
        return (sample.getStateCode() <= -1 || !isLastFrameValid() || sample.getExportCode() < 0) ? new CMSampleBuffer(sample) : new CMSampleBuffer(sample, getTextureInfo());
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public void release() {
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public void seekTo(CMTime cMTime) {
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public void start(CMTimeRange cMTimeRange) {
        start(cMTimeRange, CMTime.CMTimeZero);
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public void switchFrame() {
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public synchronized CMSampleState readSample(CMTime cMTime) {
        if (cMTime.bigThan(this.timeRange.getDuration())) {
            return CMSampleState.fromError(-1L);
        }
        createTexture();
        return new CMSampleState(cMTime);
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public synchronized void release(boolean z16) {
        checkThread();
        TextureInfo textureInfo = this.textureInfo;
        if (textureInfo != null) {
            textureInfo.release();
            this.textureInfo = null;
        }
        Bitmap bitmap = this.bitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.bitmap.recycle();
            this.bitmap = null;
        }
    }

    @Override // com.tencent.tav.decoder.IVideoDecoder
    public void seekTo(CMTime cMTime, boolean z16) {
    }

    @Override // com.tencent.tav.decoder.IDecoder
    public void start(CMTimeRange cMTimeRange, CMTime cMTime) {
        if (cMTimeRange == null) {
            this.timeRange = new CMTimeRange(CMTime.CMTimeZero, this.frameDuration);
        } else {
            this.timeRange = new CMTimeRange(cMTimeRange.getStart(), cMTimeRange.getDuration());
        }
    }
}
