package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.tencent.map.tools.Util;
import com.tencent.mapsdk.core.utils.cache.MemoryCache;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.jy;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class hl {

    /* renamed from: a */
    protected static Paint f31208a = null;

    /* renamed from: b */
    public static a f31209b = null;

    /* renamed from: c */
    private static final int f31210c = 2048;

    /* renamed from: d */
    private static final String f31211d = "BitmapUtil";

    /* renamed from: e */
    private static byte[] f31212e;

    public static class a {

        /* renamed from: b */
        private static final AtomicInteger f31213b = new AtomicInteger();

        /* renamed from: a */
        private final MemoryCache<kh> f31214a;

        public a(Context context, int i16, int i17) {
            File fileC = mz.a(context, (TencentMapOptions) null).c();
            if (kk.a("5.8.3", "4.4.6")) {
                ks.a(new File(fileC, "BitmapDescriptorCache"), new File(fileC, "bitmaps"));
            }
            MemoryCache.a aVar = new MemoryCache.a(i16);
            aVar.f30179b = i17;
            aVar.f30181d = true;
            aVar.f30180c = new jy.b<kh>() { // from class: com.tencent.mapsdk.internal.hl.a.1
                public AnonymousClass1() {
                }

                @Override // com.tencent.mapsdk.internal.jy.b
                public final /* synthetic */ boolean a(kh khVar) {
                    kh khVar2 = khVar;
                    if (khVar2 == null) {
                        return true;
                    }
                    String str = khVar2.f31522f;
                    if (!khVar2.f() || str == null) {
                        return true;
                    }
                    a.this.f31214a.a(str);
                    return true;
                }

                /* renamed from: a */
                private boolean a2(kh khVar) {
                    if (khVar == null) {
                        return true;
                    }
                    String str = khVar.f31522f;
                    if (!khVar.f() || str == null) {
                        return true;
                    }
                    a.this.f31214a.a(str);
                    return true;
                }
            };
            this.f31214a = (MemoryCache) kc.a(i16, kh.class, aVar);
            a();
        }

        public static int b() {
            return f31213b.get();
        }

        public final synchronized void c() {
            AtomicInteger atomicInteger = f31213b;
            if (atomicInteger.get() <= 0 || atomicInteger.decrementAndGet() == 0) {
                this.f31214a.j();
            }
        }

        public static void a() {
            AtomicInteger atomicInteger = f31213b;
            if (atomicInteger.get() < 0) {
                atomicInteger.set(0);
            }
            atomicInteger.incrementAndGet();
        }

        public final synchronized boolean b(String str) {
            kh khVar = (kh) this.f31214a.a(str, kh.class);
            if (khVar == null || !khVar.f()) {
                return false;
            }
            LogUtil.b(kx.f31656s, "remove:" + str + " bitmapData:" + khVar);
            this.f31214a.a(str);
            return true;
        }

        /* renamed from: com.tencent.mapsdk.internal.hl$a$1 */
        public class AnonymousClass1 implements jy.b<kh> {
            public AnonymousClass1() {
            }

            @Override // com.tencent.mapsdk.internal.jy.b
            public final /* synthetic */ boolean a(kh khVar) {
                kh khVar2 = khVar;
                if (khVar2 == null) {
                    return true;
                }
                String str = khVar2.f31522f;
                if (!khVar2.f() || str == null) {
                    return true;
                }
                a.this.f31214a.a(str);
                return true;
            }

            /* renamed from: a */
            private boolean a2(kh khVar) {
                if (khVar == null) {
                    return true;
                }
                String str = khVar.f31522f;
                if (!khVar.f() || str == null) {
                    return true;
                }
                a.this.f31214a.a(str);
                return true;
            }
        }

        public final synchronized void a(String str, Bitmap bitmap) {
            a(str, new kh(bitmap));
        }

        private synchronized void a(String str, kh khVar) {
            LogUtil.b(kx.f31656s, "putCache:" + str + " id:" + khVar.f31522f + " bitmapData:" + khVar);
            kh khVar2 = (kh) this.f31214a.a(str, kh.class);
            if (khVar2 != null) {
                LogUtil.b(kx.f31656s, "getCache:" + str + " id:" + khVar2.f31522f + " recycle:" + khVar2.g() + " bitmapData:" + khVar2);
            }
            if (khVar2 != null && !khVar2.g() && !TextUtils.isEmpty(khVar2.f31522f) && khVar2.f31522f.equals(khVar.f31522f)) {
                LogUtil.b(kx.f31656s, "same bitmap!!".concat(String.valueOf(str)));
                khVar2.e();
            } else {
                this.f31214a.b(str, (String) khVar);
            }
        }

        public final synchronized Bitmap a(String str) {
            kh khVarB = this.f31214a.b(str, (Class<kh>) kh.class);
            if (khVarB == null) {
                return null;
            }
            return khVarB.c();
        }
    }

    static {
        Paint paint = new Paint();
        f31208a = paint;
        paint.setAntiAlias(true);
    }

    private static Bitmap a(int[] iArr, int i16, int i17, Bitmap.Config config) {
        return Bitmap.createBitmap(iArr, i16, i17, config);
    }

    public static Bitmap b(Context context, String str) throws Throwable {
        InputStream inputStreamB;
        InputStream inputStream = null;
        bitmapDecodeStream = null;
        Bitmap bitmapDecodeStream = null;
        try {
            inputStreamB = kt.b(mz.a(context, (TencentMapOptions) null).e() + str);
            if (inputStreamB == null) {
                try {
                    if (mw.a() != null) {
                        inputStreamB = mw.b(context, mw.a() + str);
                    } else if (mw.b() != null) {
                        inputStreamB = kt.b(mw.b() + str);
                    }
                } catch (Exception | OutOfMemoryError unused) {
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = inputStreamB;
                    kt.a((Closeable) inputStream);
                    throw th;
                }
            }
            if (inputStreamB == null) {
                inputStreamB = mw.b(context, hn.f31243d.concat(String.valueOf(str)));
            }
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamB);
        } catch (Exception | OutOfMemoryError unused2) {
            inputStreamB = null;
        } catch (Throwable th7) {
            th = th7;
        }
        kt.a((Closeable) inputStreamB);
        return bitmapDecodeStream;
    }

    private static byte[] c(Bitmap bitmap) throws Throwable {
        if (bitmap == null || bitmap.isRecycled()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                kt.a(byteArrayOutputStream2);
                return byteArray;
            } catch (Throwable th6) {
                th = th6;
                byteArrayOutputStream = byteArrayOutputStream2;
                kt.a(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    private static Bitmap d(Bitmap bitmap) {
        Bitmap bitmapA;
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (bitmap.isRecycled() || width <= 0 || height <= 0 || (bitmapA = a(width, height, Bitmap.Config.ARGB_8888)) == null) {
                return null;
            }
            bitmapA.setDensity(bitmap.getDensity());
            Canvas canvas = new Canvas(bitmapA);
            bitmapA.eraseColor(0);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, f31208a);
            return bitmapA;
        }
        return null;
    }

    private static Bitmap e(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.setRotate(90.0f, width / 2.0f, height / 2.0f);
            try {
                return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
            } catch (OutOfMemoryError unused) {
                try {
                    return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                } catch (OutOfMemoryError unused2) {
                }
            }
        }
        return null;
    }

    private static Drawable f(Bitmap bitmap) {
        return new BitmapDrawable(bitmap);
    }

    private static Bitmap g(Bitmap bitmap) {
        try {
            return Bitmap.createBitmap(bitmap);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    public static byte[] a() {
        Bitmap bitmapA;
        if (f31212e == null && (bitmapA = a(256, 256, Bitmap.Config.ARGB_8888)) != null) {
            new Canvas(bitmapA).drawARGB(0, 255, 255, 255);
            f31212e = c(bitmapA);
        }
        return f31212e;
    }

    private static Bitmap c(String str, int i16) {
        Rect rect = new Rect();
        TextPaint textPaint = new TextPaint(65);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(Integer.MIN_VALUE);
        textPaint.setTextSize(i16);
        textPaint.clearShadowLayer();
        textPaint.getTextBounds(str, 0, str.length(), rect);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, Math.round(rect.width()), Layout.Alignment.ALIGN_CENTER, 0.0f, 0.0f, false);
        Bitmap bitmapA = a(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmapA == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapA);
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        staticLayout.draw(canvas);
        canvas.restore();
        return bitmapA;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap a(android.view.View r6) {
        /*
            r0 = 0
            if (r6 == 0) goto L6e
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L6a
            r1 = 0
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch: java.lang.Throwable -> L67
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch: java.lang.Throwable -> L67
            r6.measure(r2, r3)     // Catch: java.lang.Throwable -> L67
            int r2 = r6.getMeasuredWidth()     // Catch: java.lang.Throwable -> L67
            int r3 = r6.getMeasuredHeight()     // Catch: java.lang.Throwable -> L67
            r6.layout(r1, r1, r2, r3)     // Catch: java.lang.Throwable -> L67
            r2 = 1
            r6.setDrawingCacheEnabled(r2)     // Catch: java.lang.Throwable -> L67
            r6.buildDrawingCache()     // Catch: java.lang.Throwable -> L67
            android.graphics.Bitmap r2 = r6.getDrawingCache()     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L61
            boolean r3 = r2.isRecycled()     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L2f
            goto L61
        L2f:
            int r3 = r2.getWidth()     // Catch: java.lang.Throwable -> L67
            int r4 = r2.getHeight()     // Catch: java.lang.Throwable -> L67
            boolean r5 = r2.isRecycled()     // Catch: java.lang.Throwable -> L67
            if (r5 != 0) goto L61
            if (r3 <= 0) goto L61
            if (r4 > 0) goto L42
            goto L61
        L42:
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L67
            android.graphics.Bitmap r3 = a(r3, r4, r5)     // Catch: java.lang.Throwable -> L67
            if (r3 != 0) goto L4b
            goto L61
        L4b:
            int r4 = r2.getDensity()     // Catch: java.lang.Throwable -> L67
            r3.setDensity(r4)     // Catch: java.lang.Throwable -> L67
            android.graphics.Canvas r4 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L67
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L67
            r3.eraseColor(r1)     // Catch: java.lang.Throwable -> L67
            android.graphics.Paint r1 = com.tencent.mapsdk.internal.hl.f31208a     // Catch: java.lang.Throwable -> L67
            r5 = 0
            r4.drawBitmap(r2, r5, r5, r1)     // Catch: java.lang.Throwable -> L67
            goto L62
        L61:
            r3 = r0
        L62:
            r6.destroyDrawingCache()     // Catch: java.lang.Throwable -> L67
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L67
            return r3
        L67:
            r1 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L67
            throw r1     // Catch: java.lang.Throwable -> L6a
        L6a:
            r6 = move-exception
            android.util.Log.getStackTraceString(r6)
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.hl.a(android.view.View):android.graphics.Bitmap");
    }

    public static Bitmap b(Bitmap bitmap) {
        if (bitmap == null) {
            return bitmap;
        }
        try {
            return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() / hn.b()), (int) (bitmap.getHeight() / hn.b()), true);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    private static Bitmap b(String str, int i16) {
        Rect rect = new Rect();
        TextPaint textPaint = new TextPaint(65);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(Integer.MIN_VALUE);
        textPaint.setTextSize(i16);
        textPaint.clearShadowLayer();
        textPaint.getTextBounds(str, 0, str.length(), rect);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, Math.round(rect.width()), Layout.Alignment.ALIGN_CENTER, 0.0f, 0.0f, false);
        Bitmap bitmapA = a(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmapA == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapA);
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        staticLayout.draw(canvas);
        canvas.restore();
        return bitmapA;
    }

    public static Bitmap c(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        bitmapDecodeStream = null;
        Bitmap bitmapDecodeStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            } catch (Exception unused) {
                kt.a((Closeable) inputStreamOpen);
                return null;
            } catch (OutOfMemoryError unused2) {
            } catch (Throwable th6) {
                th = th6;
                inputStream = inputStreamOpen;
                kt.a((Closeable) inputStream);
                throw th;
            }
        } catch (Exception unused3) {
            inputStreamOpen = null;
        } catch (OutOfMemoryError unused4) {
            inputStreamOpen = null;
        } catch (Throwable th7) {
            th = th7;
        }
        kt.a((Closeable) inputStreamOpen);
        return bitmapDecodeStream;
    }

    private static Bitmap a(Bitmap bitmap, int i16, int i17) {
        Bitmap bitmapA;
        if (bitmap == null || bitmap.isRecycled() || i16 <= 0 || i17 <= 0 || (bitmapA = a(i16, i17, Bitmap.Config.ARGB_8888)) == null) {
            return null;
        }
        bitmapA.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(bitmapA);
        bitmapA.eraseColor(0);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, f31208a);
        return bitmapA;
    }

    public static Bitmap a(Bitmap bitmap, Context context, int i16, int i17) {
        int iMin;
        int iMin2;
        Bitmap bitmapA;
        if (bitmap == null || bitmap.isRecycled() || i16 <= 0 || i17 <= 0 || (bitmapA = a((iMin = Math.min(i16, 2048)), (iMin2 = Math.min(i17, 2048)), Bitmap.Config.ARGB_8888)) == null) {
            return null;
        }
        bitmapA.eraseColor(0);
        Canvas canvas = new Canvas(bitmapA);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, iMin, iMin2);
        bitmapDrawable.draw(canvas);
        return bitmapA;
    }

    public static String a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("@");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getAllocationByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        sb6.append(width);
        sb6.append("x");
        sb6.append(height);
        sb6.append("@");
        sb6.append(Util.getMD5String(byteBufferAllocate.array()));
        byteBufferAllocate.clear();
        return sb6.toString();
    }

    private static boolean a(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap != null && !bitmap.isRecycled() && !TextUtils.isEmpty(str)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Exception unused) {
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                bitmap.compress(compressFormat, 100, fileOutputStream);
                kt.a(fileOutputStream);
                return true;
            } catch (Exception unused2) {
                fileOutputStream2 = fileOutputStream;
                kt.a(fileOutputStream2);
                return false;
            } catch (Throwable th7) {
                th = th7;
                fileOutputStream2 = fileOutputStream;
                kt.a(fileOutputStream2);
                throw th;
            }
        }
        return false;
    }

    private static boolean a(Bitmap bitmap, String str) {
        return a(bitmap, str, Bitmap.CompressFormat.PNG);
    }

    private static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (!(drawable instanceof NinePatchDrawable)) {
            return null;
        }
        Bitmap bitmapA = a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        if (bitmapA == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapA);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapA;
    }

    private static Bitmap a(int i16, int i17, Bitmap.Config config) {
        try {
            try {
                return Bitmap.createBitmap(i16, i17, config);
            } catch (OutOfMemoryError unused) {
                return null;
            }
        } catch (OutOfMemoryError unused2) {
            return Bitmap.createBitmap(i16, i17, config);
        }
    }

    private static Bitmap a(Bitmap bitmap, float f16) {
        if (bitmap == null || f16 == 1.0f) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f16, f16);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static byte[] a(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap a(Context context, String str) throws Throwable {
        FileInputStream fileInputStream;
        String str2;
        Bitmap bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        FileInputStream fileInputStream2 = null;
        if (str != null) {
            try {
            } catch (Exception unused) {
                fileInputStream = null;
            } catch (Throwable th6) {
                th = th6;
            }
            if (str.trim().length() != 0) {
                if (str.trim().charAt(0) != '/') {
                    str2 = context.getFilesDir() + "/" + str;
                } else {
                    str2 = context.getFilesDir() + str;
                }
                fileInputStream = new FileInputStream(str2);
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                } catch (Exception unused2) {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return bitmapDecodeStream;
                } catch (Throwable th7) {
                    th = th7;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
                try {
                    fileInputStream.close();
                } catch (Exception unused4) {
                }
            }
        }
        return bitmapDecodeStream;
    }

    public static final Bitmap a(String str) {
        try {
            return BitmapFactory.decodeFile(str);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    public static Bitmap a(Context context, int i16) {
        try {
            return BitmapFactory.decodeResource(context.getResources(), i16);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    private static Bitmap a(String str, int i16) {
        Rect rect = new Rect();
        TextPaint textPaint = new TextPaint(65);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(Integer.MIN_VALUE);
        textPaint.setTextSize(i16);
        textPaint.clearShadowLayer();
        textPaint.getTextBounds(str, 0, str.length(), rect);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, Math.round(rect.width()), Layout.Alignment.ALIGN_CENTER, 0.0f, 0.0f, false);
        Bitmap bitmapA = a(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmapA == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapA);
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        staticLayout.draw(canvas);
        canvas.restore();
        return bitmapA;
    }
}
