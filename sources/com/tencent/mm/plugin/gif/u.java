package com.tencent.mm.plugin.gif;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.IWXGFJNIService;
import com.tencent.mm.feature.emoji.api.k5;
import com.tencent.mm.feature.emoji.api.u6;
import com.tencent.mm.feature.emoji.la;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r3;

/* loaded from: classes14.dex */
public class u extends b {
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public boolean G;
    public boolean H;
    public final r3 I;

    /* renamed from: J, reason: collision with root package name */
    public int f133723J;
    public boolean K;
    public final Runnable L;
    public final Runnable M;
    public final Runnable N;
    public Runnable P;
    public int Q;
    public int R;
    public final Runnable S;

    /* renamed from: d, reason: collision with root package name */
    public boolean f133724d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f133725e;

    /* renamed from: f, reason: collision with root package name */
    public volatile long f133726f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f133727g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f133728h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f133729i;

    /* renamed from: m, reason: collision with root package name */
    public float f133730m;

    /* renamed from: n, reason: collision with root package name */
    public float f133731n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f133732o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f133733p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f133734q;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap[] f133735r;

    /* renamed from: s, reason: collision with root package name */
    public final Bitmap f133736s;

    /* renamed from: t, reason: collision with root package name */
    public int f133737t;

    /* renamed from: u, reason: collision with root package name */
    public int f133738u;

    /* renamed from: v, reason: collision with root package name */
    public int f133739v;

    /* renamed from: w, reason: collision with root package name */
    public int f133740w;

    /* renamed from: x, reason: collision with root package name */
    public int f133741x;

    /* renamed from: y, reason: collision with root package name */
    public int f133742y;

    /* renamed from: z, reason: collision with root package name */
    public float f133743z;

    public u(byte[] bArr, String str) {
        this(bArr);
        ((com.tencent.mm.feature.emoji.g) ((k5) n0.c(k5.class))).getClass();
        Bitmap bitmapA = vp.c.f385283a.a(str);
        if (bitmapA != null) {
            this.f133736s = bitmapA;
        }
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void a() {
        this.f133724d = false;
    }

    @Override // com.tencent.mm.plugin.gif.b
    public synchronized void b() {
        synchronized (this.f133727g) {
            this.f133725e = true;
            this.f133724d = false;
            long j16 = this.f133726f;
            this.f133726f = 0L;
            this.I.removeCallbacks(this.L);
            if (((IWXGFJNIService) n0.c(IWXGFJNIService.class)).nativeUninit(j16) == -906) {
                ql3.f.INSTANCE.idkeyStat(401L, 10L, 1L, false);
            }
            this.f133735r = null;
            this.P = null;
        }
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void c() {
        this.f133724d = true;
        ((la) ((u6) n0.c(u6.class))).aa(this.N, 0L);
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void d() {
        if (this.f133725e) {
            return;
        }
        this.f133724d = true;
        Runnable runnable = this.L;
        this.F = SystemClock.uptimeMillis();
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ((q) runnable).run();
            return;
        }
        r3 r3Var = this.I;
        if (r3Var != null) {
            r3Var.d(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z16 = this.f133733p;
        Rect rect = this.f133732o;
        if (z16) {
            rect.set(getBounds());
            this.f133730m = rect.width() / this.f133739v;
            this.f133731n = rect.height() / this.f133740w;
            this.f133733p = false;
        }
        Paint paint = this.f133734q;
        if (paint.getShader() != null) {
            canvas.drawRect(rect, paint);
            return;
        }
        if (this.D == 0) {
            this.D = System.currentTimeMillis();
        }
        boolean z17 = true;
        if (this.K) {
            this.f133737t = (this.f133737t + 1) % this.f133735r.length;
        }
        Bitmap[] bitmapArr = this.f133735r;
        int i16 = this.f133737t;
        Bitmap bitmap = bitmapArr[i16];
        if (bitmap == null) {
            bitmap = bitmapArr[(i16 + 1) % bitmapArr.length];
            m2.j("MicroMsg.GIF.MMWXGFDrawable", "use last decode bitmap %s  hash:[%s]", bitmap, Integer.valueOf(hashCode()));
        }
        if (bitmap == null || bitmap.isRecycled() || this.f133725e) {
            Bitmap bitmap2 = this.f133736s;
            if (bitmap2 != null) {
                canvas.scale(rect.width() / bitmap2.getWidth(), rect.height() / bitmap2.getHeight());
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
            } else {
                m2.e("MicroMsg.GIF.MMWXGFDrawable", "Cpan draw bitmap failed. Bitmap buffer is null or recycle %s", Integer.valueOf(hashCode()));
            }
        } else {
            canvas.scale(this.f133730m, this.f133731n);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        }
        this.E = System.currentTimeMillis() - this.D;
        if (this.K) {
            int i17 = this.Q;
            if (i17 > 0 && this.f133742y == -1) {
                int i18 = this.R + 1;
                this.R = i18;
                if (i18 >= i17) {
                    this.f133724d = false;
                    f(this.P, this.B);
                    z17 = false;
                }
            }
            if (z17) {
                ((la) ((u6) n0.c(u6.class))).aa(this.S, 0L);
            }
            this.K = false;
        }
    }

    public float e() {
        if (this.f133743z == 0.0f) {
            float fG = is4.a.g(a3.f181960a) / 2.0f;
            this.f133743z = fG;
            if (fG < 1.0f) {
                this.f133743z = 1.0f;
            } else if (fG > 2.0f) {
                this.f133743z = 2.0f;
            }
        }
        return this.f133743z;
    }

    public final void f(Runnable runnable, long j16) {
        long jUptimeMillis = SystemClock.uptimeMillis() + j16;
        this.F = jUptimeMillis;
        r3 r3Var = this.I;
        if (r3Var != null) {
            r3Var.postAtTime(runnable, jUptimeMillis);
        }
    }

    public void finalize() throws Throwable {
        try {
            b();
        } catch (Throwable th6) {
            m2.n("MicroMsg.GIF.MMWXGFDrawable", th6, "", new Object[0]);
            super.finalize();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (this.f133740w * e());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (this.f133739v * e());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f133724d;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f133733p = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f133734q.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f133734q.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f133724d = true;
        ((la) ((u6) n0.c(u6.class))).aa(this.M, 0L);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f133724d = false;
        int i16 = this.f133723J;
        if (i16 != 0) {
            m2.j("MicroMsg.GIF.MMWXGFDrawable", "summerhardcoder stopPerformance startPerformance:%x ", Integer.valueOf(i16));
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcGifEnable() || WXHardCoderJNI.getInstance().getHcGifFrameEnable(), this.f133723J);
            this.f133723J = 0;
        }
    }

    public u(byte[] bArr) throws MMGIFException {
        this.f133724d = false;
        this.f133725e = false;
        this.f133727g = new Object();
        int[] iArr = new int[4];
        this.f133728h = iArr;
        this.f133729i = new int[4];
        this.f133730m = 1.0f;
        this.f133731n = 1.0f;
        this.f133732o = new Rect();
        this.f133734q = new Paint(6);
        this.f133735r = new Bitmap[2];
        this.f133737t = 0;
        this.f133738u = 0;
        this.f133741x = 0;
        this.f133742y = -1;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.F = 0L;
        this.G = false;
        this.H = true;
        this.I = f4.f182064b.f182065a;
        this.K = true;
        this.L = new q(this);
        this.M = new r(this);
        this.N = new s(this);
        this.Q = -1;
        this.R = 0;
        this.S = new t(this);
        if (bArr != null) {
            this.f133723J = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMWXGFDrawable");
            this.f133726f = ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).nativeInitWxAMDecoder();
            if (this.f133726f != 0 && this.f133726f != -1 && this.f133726f != -901) {
                int iNativeDecodeBufferHeader = ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).nativeDecodeBufferHeader(this.f133726f, bArr, bArr.length);
                if (iNativeDecodeBufferHeader != 0) {
                    m2.s("MicroMsg.GIF.MMWXGFDrawable", "Cpan WXGF decode buffer header failed. result:%d", Integer.valueOf(iNativeDecodeBufferHeader));
                    if (iNativeDecodeBufferHeader == -904) {
                        ql3.f.INSTANCE.idkeyStat(711L, 8L, 1L, false);
                    } else {
                        ql3.f.INSTANCE.idkeyStat(711L, 3L, 1L, false);
                    }
                    throw new MMGIFException(iNativeDecodeBufferHeader);
                }
                int iNativeGetOption = ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).nativeGetOption(this.f133726f, bArr, bArr.length, iArr);
                if (iNativeGetOption != 0) {
                    m2.s("MicroMsg.GIF.MMWXGFDrawable", "Cpan WXGF get option failed. result:%d", Integer.valueOf(iNativeGetOption));
                    if (iNativeGetOption == -903) {
                        ql3.f.INSTANCE.idkeyStat(711L, 7L, 1L, false);
                    } else {
                        ql3.f.INSTANCE.idkeyStat(711L, 3L, 1L, false);
                    }
                    throw new MMGIFException(iNativeGetOption);
                }
                this.f133738u = iArr[0];
                int i16 = iArr[1];
                this.f133739v = i16;
                int i17 = iArr[2];
                this.f133740w = i17;
                int i18 = iArr[3];
                this.f133741x = i18;
                if (i18 <= 0) {
                    this.f133741x = 1;
                }
                if (i16 == 0 || i17 == 0) {
                    int iH = is4.a.h(a3.f181960a, R.dimen.f37208wm);
                    this.f133740w = iH;
                    this.f133739v = iH;
                    return;
                }
                return;
            }
            m2.s("MicroMsg.GIF.MMWXGFDrawable", "Cpan init wxam decoder failed. mWXGFJNIHandle:%d", Long.valueOf(this.f133726f));
            if (this.f133726f == -901) {
                ql3.f.INSTANCE.idkeyStat(711L, 5L, 1L, false);
            }
            ql3.f.INSTANCE.idkeyStat(711L, 4L, 1L, false);
            throw new MMGIFException(201);
        }
        throw new NullPointerException("bytes is null.");
    }
}
