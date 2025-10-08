package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.lk;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class kh extends jz {

    /* renamed from: a, reason: collision with root package name */
    public static final int f31515a = 10;

    /* renamed from: h, reason: collision with root package name */
    private static final lk.a f31516h;

    /* renamed from: i, reason: collision with root package name */
    private static final lk.g<lk.i<Bitmap>> f31517i;

    /* renamed from: c, reason: collision with root package name */
    protected Bitmap f31519c;

    /* renamed from: d, reason: collision with root package name */
    protected byte[] f31520d;

    /* renamed from: e, reason: collision with root package name */
    public int f31521e;

    /* renamed from: f, reason: collision with root package name */
    public String f31522f;

    /* renamed from: b, reason: collision with root package name */
    protected final AtomicInteger f31518b = new AtomicInteger();

    /* renamed from: g, reason: collision with root package name */
    protected final Object f31523g = new Object();

    static {
        lk.a aVar = new lk.a(Bitmap.Config.ARGB_8888);
        f31516h = aVar;
        f31517i = lk.a(aVar);
    }

    public kh() {
    }

    public static void a(lk.a aVar) {
        lk.a aVar2 = f31516h;
        if (aVar != null) {
            aVar2.f31752a = aVar.f31752a;
            aVar2.f31753b = aVar.f31753b;
            aVar2.f31754c = aVar.f31754c;
        }
    }

    private void h() {
        byte[] bArr;
        Bitmap bitmap = this.f31519c;
        if (bitmap == null && (bArr = this.f31520d) != null) {
            this.f31521e = bArr.length;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        synchronized (this.f31523g) {
            this.f31521e = this.f31519c.getAllocationByteCount();
        }
    }

    private void i() {
        Bitmap bitmap = this.f31519c;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        synchronized (this.f31523g) {
            this.f31522f = hl.a(this.f31519c);
        }
    }

    private String j() {
        return this.f31522f;
    }

    @Override // com.tencent.mapsdk.internal.jz
    public final byte[] b() {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th6;
        byte[] bArr = this.f31520d;
        if (bArr != null) {
            return bArr;
        }
        Bitmap bitmap = this.f31519c;
        if (bitmap != null && !bitmap.isRecycled()) {
            synchronized (this.f31523g) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable th7) {
                    byteArrayOutputStream = null;
                    th6 = th7;
                }
                try {
                    if (this.f31519c.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        kt.a(byteArrayOutputStream);
                        return byteArray;
                    }
                    kt.a(byteArrayOutputStream);
                } catch (Throwable th8) {
                    th6 = th8;
                    kt.a(byteArrayOutputStream);
                    throw th6;
                }
            }
        }
        return new byte[0];
    }

    public final synchronized Bitmap c() {
        if (this.f31519c == null) {
            a(this.f31520d);
        }
        Bitmap bitmap = this.f31519c;
        if (bitmap != null && bitmap.isRecycled()) {
            return null;
        }
        return this.f31519c;
    }

    public final void d() throws SecurityException {
        Bitmap bitmap = this.f31519c;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int iDecrementAndGet = this.f31518b.decrementAndGet();
        lb.a(kx.f31656s).a("decrement refCount:" + iDecrementAndGet + " id = " + this.f31522f);
    }

    public final void e() throws SecurityException {
        Bitmap bitmap = this.f31519c;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int iIncrementAndGet = this.f31518b.incrementAndGet();
        lb.a(kx.f31656s).a("increment refCount:" + iIncrementAndGet + " id = " + this.f31522f);
    }

    public boolean f() throws SecurityException {
        Bitmap bitmap = this.f31519c;
        if (bitmap != null && !bitmap.isRecycled() && this.f31518b.decrementAndGet() <= 0) {
            synchronized (this.f31523g) {
                this.f31519c.recycle();
            }
            lb.a(kx.f31656s).a("recycle out");
        }
        this.f31520d = null;
        Bitmap bitmap2 = this.f31519c;
        return bitmap2 == null || bitmap2.isRecycled();
    }

    public final boolean g() {
        boolean zIsRecycled;
        if (this.f31519c == null) {
            byte[] bArr = this.f31520d;
            return bArr == null || bArr.length == 0;
        }
        synchronized (this.f31523g) {
            zIsRecycled = this.f31519c.isRecycled();
        }
        return zIsRecycled;
    }

    public String toString() {
        return "BitmapData{id='" + this.f31522f + "'}";
    }

    public kh(Bitmap bitmap) {
        this.f31519c = bitmap;
        i();
        h();
    }

    @Override // com.tencent.mapsdk.internal.jz
    public final int a() {
        return this.f31521e;
    }

    @Override // com.tencent.mapsdk.internal.jz
    public final void a(byte[] bArr) throws SecurityException {
        int i16;
        f();
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.f31520d = bArr;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Exception e16) {
            LogUtil.a(kx.f31656s, "BitmapData testOpts decodingByteArray exception: ", e16.fillInStackTrace());
        }
        int i17 = options.outWidth;
        if (i17 <= 0 || (i16 = options.outHeight) <= 0) {
            return;
        }
        lk.a aVar = f31516h;
        aVar.f31752a = i17;
        aVar.f31753b = i16;
        boolean z16 = false;
        Bitmap bitmap = null;
        for (int i18 = 0; !z16 && i18 < 20; i18++) {
            lk.i<Bitmap> iVarA = f31517i.a();
            if (iVarA != null) {
                bitmap = iVarA.f31761a;
                if (!bitmap.isRecycled() && bitmap.getWidth() == options.outWidth && bitmap.getHeight() == options.outHeight) {
                    z16 = true;
                }
            }
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        if (z16) {
            options2.inBitmap = bitmap;
        }
        options2.inSampleSize = 1;
        options2.inMutable = true;
        try {
            synchronized (this.f31523g) {
                this.f31519c = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
            }
        } catch (Exception e17) {
            LogUtil.a(kx.f31656s, "BitmapData opts decodingByteArray exception: ", e17.fillInStackTrace());
        }
        this.f31520d = null;
        i();
        h();
    }

    public kh(byte[] bArr) throws SecurityException {
        this.f31520d = bArr;
        if (bArr != null) {
            a(bArr);
        }
    }
}
