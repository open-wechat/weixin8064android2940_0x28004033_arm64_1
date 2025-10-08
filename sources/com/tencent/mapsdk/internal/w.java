package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.tencent.map.tools.Util;
import com.tencent.mapsdk.engine.jni.models.IconImageInfo;
import com.tencent.mapsdk.internal.tk.AnonymousClass123;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes11.dex */
public final class w {

    /* renamed from: f, reason: collision with root package name */
    private static final int f33866f = -16711681;

    /* renamed from: g, reason: collision with root package name */
    private static final int f33867g = 16711680;

    /* renamed from: h, reason: collision with root package name */
    private static final int f33868h = -256;

    /* renamed from: i, reason: collision with root package name */
    private static final int f33869i = 255;

    /* renamed from: a, reason: collision with root package name */
    public bd f33870a;

    /* renamed from: b, reason: collision with root package name */
    public oq f33871b;

    /* renamed from: c, reason: collision with root package name */
    public float f33872c;

    /* renamed from: d, reason: collision with root package name */
    public Lock f33873d = new ReentrantLock();

    /* renamed from: e, reason: collision with root package name */
    public Lock f33874e = new ReentrantLock();

    /* renamed from: j, reason: collision with root package name */
    private WeakReference<Context> f33875j;

    /* renamed from: k, reason: collision with root package name */
    private final om f33876k;

    /* renamed from: l, reason: collision with root package name */
    private hg f33877l;

    public w(Context context, bd bdVar, oq oqVar, om omVar) {
        this.f33872c = 1.0f;
        this.f33875j = new WeakReference<>(context);
        this.f33870a = bdVar;
        this.f33871b = oqVar;
        this.f33876k = omVar;
        this.f33872c = hs.a(context);
        if (bdVar.d() != null) {
            this.f33877l = ((tr) bdVar.d()).f33689as.f30440e;
        }
    }

    private static int a(int i16) {
        return (i16 & f33866f & f33868h) | ((i16 & 255) << 16) | ((f33867g & i16) >> 16);
    }

    private IconImageInfo b(String str) {
        IconImageInfo iconImageInfo = new IconImageInfo();
        iconImageInfo.scale = this.f33872c;
        iconImageInfo.anchorPointX1 = 0.5f;
        iconImageInfo.anchorPointY1 = 0.5f;
        iconImageInfo.bitmap = a(str, Bitmap.Config.RGB_565);
        return iconImageInfo;
    }

    private bd d() {
        return this.f33870a;
    }

    public final void c() {
        tk tkVarI = this.f33870a.i();
        tkVarI.a(tkVarI.new AnonymousClass123(""));
    }

    public final IconImageInfo a(String str) throws NumberFormatException {
        hg hgVar;
        hg hgVar2;
        hg hgVar3;
        String[] strArrSplit;
        Bitmap bitmap = null;
        if (this.f33876k == null) {
            return null;
        }
        IconImageInfo iconImageInfo = new IconImageInfo();
        iconImageInfo.anchorPointX1 = 0.5f;
        iconImageInfo.anchorPointY1 = 0.5f;
        if (!str.startsWith("drawRoundRect")) {
            try {
                try {
                    this.f33874e.lock();
                    this.f33876k.a(str, iconImageInfo);
                    this.f33874e.unlock();
                    if (iconImageInfo.bitmap == null) {
                        str.equals(om.f32031a);
                    }
                    if (iconImageInfo.bitmap == null && (hgVar2 = this.f33877l) != null) {
                        hgVar2.a().a(System.currentTimeMillis(), str);
                    }
                    return iconImageInfo;
                } catch (Throwable th6) {
                    this.f33874e.unlock();
                    throw th6;
                }
            } catch (Exception unused) {
                if (iconImageInfo.bitmap == null && (hgVar = this.f33877l) != null) {
                    hgVar.a().a(System.currentTimeMillis(), str);
                }
                return null;
            }
        }
        iconImageInfo.scale = 1.0f;
        String strSubstring = str.substring(14);
        if (!hr.a(strSubstring) && (strArrSplit = strSubstring.split(", ")) != null && strArrSplit.length >= 5) {
            int i16 = Integer.parseInt(strArrSplit[0]);
            int i17 = Integer.parseInt(strArrSplit[1]);
            long j16 = Long.parseLong(strArrSplit[2]);
            long j17 = Long.parseLong(strArrSplit[3]);
            float f16 = Float.parseFloat(strArrSplit[4]);
            if (i16 >= 0 && i17 >= 0) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStrokeWidth(f16);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(a((int) j17));
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i16, i17, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(a((int) j16));
                RectF rectF = new RectF();
                rectF.left = 0.0f;
                rectF.top = 0.0f;
                rectF.right = i16;
                rectF.bottom = i17;
                canvas.drawRoundRect(rectF, i16 >> 3, i17 >> 3, paint);
                bitmap = bitmapCreateBitmap;
            }
        }
        iconImageInfo.bitmap = bitmap;
        if (bitmap == null && (hgVar3 = this.f33877l) != null) {
            hgVar3.a().a(System.currentTimeMillis(), str);
        }
        return iconImageInfo;
    }

    private static Bitmap c(String str) throws NumberFormatException {
        String[] strArrSplit;
        String strSubstring = str.substring(14);
        if (!hr.a(strSubstring) && (strArrSplit = strSubstring.split(", ")) != null && strArrSplit.length >= 5) {
            int i16 = Integer.parseInt(strArrSplit[0]);
            int i17 = Integer.parseInt(strArrSplit[1]);
            long j16 = Long.parseLong(strArrSplit[2]);
            long j17 = Long.parseLong(strArrSplit[3]);
            float f16 = Float.parseFloat(strArrSplit[4]);
            if (i16 >= 0 && i17 >= 0) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStrokeWidth(f16);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(a((int) j17));
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i16, i17, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(a((int) j16));
                RectF rectF = new RectF();
                rectF.left = 0.0f;
                rectF.top = 0.0f;
                rectF.right = i16;
                rectF.bottom = i17;
                canvas.drawRoundRect(rectF, i16 >> 3, i17 >> 3, paint);
                return bitmapCreateBitmap;
            }
        }
        return null;
    }

    public final void b() {
        this.f33873d.unlock();
    }

    private boolean b(String str, byte[] bArr) {
        oq oqVar = this.f33871b;
        if (oqVar == null) {
            return false;
        }
        return a(new File(oqVar.e()), str, bArr, this.f33874e);
    }

    public final void a() {
        this.f33873d.lock();
    }

    private boolean a(String str, byte[] bArr) {
        oq oqVar = this.f33871b;
        if (oqVar == null) {
            return false;
        }
        return a(new File(oqVar.c()), str, bArr, this.f33873d);
    }

    public final Bitmap a(String str, Bitmap.Config config) {
        WeakReference<Context> weakReference;
        if (new File(str).exists() && (weakReference = this.f33875j) != null && weakReference.get() != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = config;
            try {
                return BitmapFactory.decodeFile(str, options);
            } catch (OutOfMemoryError unused) {
            }
        }
        return null;
    }

    public static boolean a(File file, String str, byte[] bArr, Lock lock) throws Throwable {
        if (!hr.a(str) && bArr != null && bArr.length != 0) {
            String str2 = str + "_" + Arrays.hashCode(bArr);
            try {
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str2);
                if (file2.exists()) {
                    file2.delete();
                }
                file2.createNewFile();
                ks.a(file2, bArr);
                try {
                    if (!Util.getMD5String(bArr).equals(lh.a(file2))) {
                        return false;
                    }
                } catch (FileNotFoundException unused) {
                }
                File file3 = new File(file, str);
                File file4 = new File(file, str + ".bak");
                if (file4.exists() && !file4.delete()) {
                    file4.deleteOnExit();
                    return false;
                }
                try {
                    lock.lock();
                    if (file3.exists() && !file3.renameTo(file4)) {
                        if (!file2.delete()) {
                            file2.deleteOnExit();
                        }
                        return false;
                    }
                    if (!file2.renameTo(file3)) {
                        file4.renameTo(file3);
                        if (!file2.delete()) {
                            file2.deleteOnExit();
                        }
                        return false;
                    }
                    if (!file4.delete()) {
                        file4.deleteOnExit();
                    }
                    lock.unlock();
                    return true;
                } finally {
                    lock.unlock();
                }
            } catch (Exception unused2) {
            }
        }
        return false;
    }
}
