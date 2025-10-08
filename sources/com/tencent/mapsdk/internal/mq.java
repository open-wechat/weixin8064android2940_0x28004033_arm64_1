package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.opengl.GLUtils;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class mq {

    /* renamed from: a, reason: collision with root package name */
    public static final int f31883a = 1;

    /* renamed from: b, reason: collision with root package name */
    public static final int f31884b = 2;

    private static float a(float f16, float f17) {
        return (int) ((f16 * f17) + 0.5f);
    }

    private static Bitmap b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = 2;
        int i17 = 2;
        while (i17 < width) {
            i17 <<= 1;
        }
        while (i16 < height) {
            i16 <<= 1;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i17, i16, false);
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    private static Bitmap c(TencentMapContext tencentMapContext, Bitmap bitmap, String str, int i16, int i17) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        na naVar = new na(tencentMapContext);
        naVar.setColor(i16);
        naVar.setTextSize(a(i17, 2.0f));
        naVar.setTypeface(Typeface.DEFAULT_BOLD);
        float f16 = naVar.getFontMetrics().bottom - naVar.getFontMetrics().top;
        float fMax = Math.max(width, naVar.measureText(str)) + 0.0f;
        float fMax2 = Math.max(height, f16) + 0.0f;
        int iCeil = (int) Math.ceil(fMax);
        int iCeil2 = (int) Math.ceil(fMax2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, iCeil2, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setDensity(0);
        canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, new Paint());
        float f17 = iCeil / 2;
        float f18 = iCeil2;
        float f19 = (f18 - ((f18 - f16) / 2.0f)) - naVar.getFontMetrics().bottom;
        naVar.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, f17, f19, naVar);
        return bitmapCreateBitmap;
    }

    private static Bitmap a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = 2;
        int i17 = 2;
        while (i17 < width) {
            i17 <<= 1;
        }
        while (i16 < height) {
            i16 <<= 1;
        }
        Paint paint = new Paint();
        paint.setAntiAlias(false);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i17, i16, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setDensity(0);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.setDensity(0);
            bitmapCreateBitmap.eraseColor(0);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    private static int b(GL10 gl10) {
        int iA = a(gl10);
        gl10.glBindTexture(3553, iA);
        gl10.glTexParameterf(3553, 10241, 9729.0f);
        gl10.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        gl10.glTexParameterf(3553, 10242, 33071.0f);
        gl10.glTexParameterf(3553, 10243, 33071.0f);
        return iA;
    }

    private static Bitmap b(byte[] bArr) {
        return b(BitmapFactory.decodeByteArray(bArr, 0, bArr.length, a()));
    }

    private static Bitmap a(InputStream inputStream) {
        return BitmapFactory.decodeStream(inputStream, null, a());
    }

    private static Bitmap a(byte[] bArr) {
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, a());
    }

    private static Bitmap b(InputStream inputStream) {
        return b(BitmapFactory.decodeStream(inputStream, null, a()));
    }

    private static BitmapFactory.Options a() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return options;
    }

    private static Bitmap b(TencentMapContext tencentMapContext, Bitmap bitmap, String str, int i16, int i17) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        na naVar = new na(tencentMapContext);
        naVar.setColor(i16);
        naVar.setTextSize(a(i17, 2.0f));
        naVar.setTypeface(Typeface.DEFAULT_BOLD);
        float f16 = naVar.getFontMetrics().bottom - naVar.getFontMetrics().top;
        float fMax = Math.max(width, naVar.measureText(str)) + 0.0f;
        float fMax2 = Math.max(height, f16) + 0.0f;
        int iCeil = (int) Math.ceil(fMax);
        int iCeil2 = (int) Math.ceil(fMax2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, iCeil2, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setDensity(0);
        canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, new Paint());
        float f17 = iCeil / 2;
        float f18 = iCeil2;
        float f19 = (f18 - ((f18 - f16) / 2.0f)) - naVar.getFontMetrics().bottom;
        naVar.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, f17, f19, naVar);
        return bitmapCreateBitmap;
    }

    private static int a(GL10 gl10, Bitmap bitmap) {
        int iB = b(gl10);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        return iB;
    }

    private static void a(GL10 gl10, int i16) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
        intBufferAsIntBuffer.put(i16);
        intBufferAsIntBuffer.position(0);
        gl10.glDeleteTextures(1, intBufferAsIntBuffer);
    }

    private static int a(GL10 gl10, int i16, int i17, int i18, int i19, IntBuffer intBuffer) {
        int iB = b(gl10);
        gl10.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i16, i17, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        gl10.glTexSubImage2D(3553, 0, 0, 0, i18, i19, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, intBuffer);
        return iB;
    }

    private static float a(TencentMapContext tencentMapContext, String str, int i16, float f16) {
        na naVar = new na(tencentMapContext);
        naVar.setTextSize(a(i16, f16));
        naVar.setTypeface(Typeface.DEFAULT_BOLD);
        return naVar.measureText(str);
    }

    private static Bitmap a(String str, float f16, int i16, int i17, int i18, Typeface typeface) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i16);
        paint.setTextSize(f16);
        if (typeface != null) {
            paint.setTypeface(typeface);
        }
        Paint paint2 = new Paint(paint);
        paint2.setColor(i17);
        paint2.setStrokeWidth(paint.getStrokeWidth() + 2.0f);
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        float f17 = fontMetrics.bottom - fontMetrics.top;
        if (i18 != 1) {
            if (i18 != 2) {
                return null;
            }
            int iCeil = (int) Math.ceil(paint2.measureText(str) + 4.0f);
            int iCeil2 = (int) Math.ceil(f17);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float f18 = iCeil / 2;
            float f19 = (iCeil2 / 2) + 1;
            paint2.setTextAlign(Paint.Align.CENTER);
            paint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(str, f18, f19, paint2);
            canvas.drawText(str, f18, f19, paint);
            return bitmapCreateBitmap;
        }
        int iCeil3 = (int) Math.ceil(((f17 + 2.0f) * str.length()) + 4.0f);
        int iCeil4 = (int) Math.ceil(paint2.measureText(str.substring(0, 1)) + 4.0f);
        float f26 = 0.0f - fontMetrics.top;
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iCeil4, iCeil3, Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        for (int i19 = 0; i19 < str.length(); i19++) {
            char cCharAt = str.charAt(i19);
            canvas2.drawText(String.valueOf(cCharAt), 2.0f, f26, paint2);
            canvas2.drawText(String.valueOf(cCharAt), 2.0f, f26, paint);
            f26 += f17;
        }
        return bitmapCreateBitmap2;
    }

    private static int a(GL10 gl10) {
        int[] iArr = new int[1];
        gl10.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    private static Bitmap a(TencentMapContext tencentMapContext, Bitmap bitmap, String str, int i16, int i17) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        na naVar = new na(tencentMapContext);
        naVar.setColor(i16);
        naVar.setTextSize(a(i17, 2.0f));
        naVar.setTypeface(Typeface.DEFAULT_BOLD);
        float f16 = naVar.getFontMetrics().bottom - naVar.getFontMetrics().top;
        float fMax = Math.max(width, naVar.measureText(str)) + 0.0f;
        float fMax2 = Math.max(height, f16) + 0.0f;
        int iCeil = (int) Math.ceil(fMax);
        int iCeil2 = (int) Math.ceil(fMax2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, iCeil2, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setDensity(0);
        canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, new Paint());
        float f17 = iCeil / 2;
        float f18 = iCeil2;
        float f19 = (f18 - ((f18 - f16) / 2.0f)) - naVar.getFontMetrics().bottom;
        naVar.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, f17, f19, naVar);
        return bitmapCreateBitmap;
    }
}
