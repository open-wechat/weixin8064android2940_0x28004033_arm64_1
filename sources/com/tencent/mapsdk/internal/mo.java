package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLUtils;
import com.google.android.gms.gcm.Task;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class mo {

    /* renamed from: a, reason: collision with root package name */
    public static final long f31869a = 20;

    /* renamed from: b, reason: collision with root package name */
    public static int f31870b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static final int f31871c = 0;

    /* renamed from: d, reason: collision with root package name */
    private static final int f31872d = 1;

    /* renamed from: e, reason: collision with root package name */
    private static final int f31873e = 2;

    static {
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        if (jMaxMemory <= 16777216) {
            f31870b = 1;
        } else if (jMaxMemory >= 67108864) {
            f31870b = 2;
        } else {
            f31870b = 0;
        }
    }

    public static double a(double d16, double d17, long j16, long j17) {
        return ((d17 - d16) * (j17 / j16)) + d16;
    }

    public static double b(double d16, double d17, long j16, long j17) {
        double d18 = j17 / j16;
        return ((d17 - d16) * d18 * d18) + d16;
    }

    public static double c(double d16, double d17, long j16, long j17) {
        double d18 = (j17 / j16) - 1.0d;
        return ((d17 - d16) * (1.0d - (d18 * d18))) + d16;
    }

    public static double d(double d16, double d17, long j16, long j17) {
        double d18 = j17 / j16;
        double d19 = d18 * d18;
        double d26 = d19 * d19;
        return ((d17 - d16) * d26 * d26) + d16;
    }

    public static double e(double d16, double d17, long j16, long j17) {
        double d18 = (j17 / j16) - 1.0d;
        double d19 = d18 * d18;
        double d26 = d19 * d19;
        return ((d17 - d16) * (1.0d - (d26 * d26))) + d16;
    }

    private static double f(double d16, double d17, long j16, long j17) {
        double d18 = j17 / j16;
        return ((d17 - d16) * d18 * d18 * d18 * d18) + d16;
    }

    private static double g(double d16, double d17, long j16, long j17) {
        double d18 = (j17 / j16) - 1.0d;
        return ((d17 - d16) * (1.0d - (((d18 * d18) * d18) * d18))) + d16;
    }

    private static double h(double d16, double d17, long j16, long j17) {
        double d18 = j17 / (j16 - 1);
        double d19 = d18 * d18;
        return ((d16 - d17) * (1.0d - (d19 * d19))) + d17;
    }

    private static boolean a() {
        return f31870b == 1;
    }

    private static ShortBuffer b(int i16) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16 * 2);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect.asShortBuffer();
        shortBufferAsShortBuffer.rewind();
        return shortBufferAsShortBuffer;
    }

    private static float[] c(int i16) {
        return new float[]{((i16 >> 16) & 255) / 255.0f, ((i16 >> 8) & 255) / 255.0f, (i16 & 255) / 255.0f, ((i16 >> 24) & 255) / 255.0f};
    }

    private static FloatBuffer a(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.rewind();
        return floatBufferAsFloatBuffer;
    }

    private static FloatBuffer a(int i16) {
        ByteBuffer byteBufferAllocateDirect;
        ByteBuffer.allocate(0);
        int i17 = i16 * 4;
        try {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(i17);
        } catch (OutOfMemoryError unused) {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(i17);
        }
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.rewind();
        return floatBufferAsFloatBuffer;
    }

    private static FloatBuffer a(float[] fArr, FloatBuffer floatBuffer) {
        int length = fArr.length;
        if (floatBuffer == null || floatBuffer.capacity() != length) {
            floatBuffer = a(length);
        }
        floatBuffer.put(fArr);
        floatBuffer.rewind();
        return floatBuffer;
    }

    private static ShortBuffer a(short[] sArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sArr.length * 2);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect.asShortBuffer();
        shortBufferAsShortBuffer.put(sArr);
        shortBufferAsShortBuffer.rewind();
        return shortBufferAsShortBuffer;
    }

    private static ShortBuffer a(short[] sArr, ShortBuffer shortBuffer) {
        int length = sArr.length;
        if (shortBuffer == null || shortBuffer.capacity() != length) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length * 2);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            shortBuffer = byteBufferAllocateDirect.asShortBuffer();
            shortBuffer.rewind();
        }
        shortBuffer.put(sArr);
        shortBuffer.rewind();
        return shortBuffer;
    }

    private static int a(GL10 gl10, Bitmap bitmap) {
        int[] iArr = new int[1];
        gl10.glGenTextures(1, iArr, 0);
        int i16 = iArr[0];
        gl10.glBindTexture(3553, i16);
        gl10.glTexParameterf(3553, 10241, 9729.0f);
        gl10.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        return i16;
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
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i17, i16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        bitmapCreateBitmap.eraseColor(0);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    private static int a(float f16) {
        int i16 = 1;
        while (true) {
            int i17 = i16 + 1;
            int i18 = 2 << i16;
            if (i18 >= ((int) Math.ceil(f16))) {
                return i18;
            }
            i16 = i17;
        }
    }
}
