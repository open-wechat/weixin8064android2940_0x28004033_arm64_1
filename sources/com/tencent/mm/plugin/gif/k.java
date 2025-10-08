package com.tencent.mm.plugin.gif;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.IGIFJNIService;
import com.tencent.mm.feature.emoji.api.k5;
import com.tencent.mm.feature.emoji.api.u6;
import com.tencent.mm.feature.emoji.la;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r3;
import java.io.InputStream;
import x61.a1;

/* loaded from: classes14.dex */
public class k extends b {
    public long A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public x F;
    public int G;
    public final r3 H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f133670J;
    public final Runnable K;
    public final Runnable L;
    public final Runnable M;
    public final Runnable N;
    public final Runnable P;
    public final Runnable Q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f133671d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f133672e;

    /* renamed from: f, reason: collision with root package name */
    public volatile long f133673f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f133674g;

    /* renamed from: h, reason: collision with root package name */
    public float f133675h;

    /* renamed from: i, reason: collision with root package name */
    public float f133676i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f133677m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f133678n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f133679o;

    /* renamed from: p, reason: collision with root package name */
    public int[] f133680p;

    /* renamed from: q, reason: collision with root package name */
    public final Bitmap f133681q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f133682r;

    /* renamed from: s, reason: collision with root package name */
    public int f133683s;

    /* renamed from: t, reason: collision with root package name */
    public int f133684t;

    /* renamed from: u, reason: collision with root package name */
    public float f133685u;

    /* renamed from: v, reason: collision with root package name */
    public long f133686v;

    /* renamed from: w, reason: collision with root package name */
    public long f133687w;

    /* renamed from: x, reason: collision with root package name */
    public long f133688x;

    /* renamed from: y, reason: collision with root package name */
    public long f133689y;

    /* renamed from: z, reason: collision with root package name */
    public long f133690z;

    public k(Resources resources, int i16, boolean z16) throws Resources.NotFoundException {
        this.f133671d = true;
        this.f133672e = false;
        int[] iArr = new int[6];
        this.f133674g = iArr;
        this.f133675h = 1.0f;
        this.f133676i = 1.0f;
        this.f133678n = new Rect();
        this.f133679o = new Paint(6);
        this.f133682r = false;
        this.f133683s = 0;
        this.f133684t = -1;
        this.f133686v = 0L;
        this.f133687w = 0L;
        this.f133688x = 0L;
        this.f133689y = 0L;
        this.A = 0L;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.H = f4.f182064b.f182065a;
        this.I = true;
        this.f133670J = false;
        this.K = new e(this);
        this.L = new f(this);
        this.M = new g(this);
        this.N = new h(this);
        this.P = new i(this);
        this.Q = new j(this);
        this.f133670J = z16;
        InputStream inputStreamOpenRawResource = resources.openRawResource(i16);
        if (inputStreamOpenRawResource == null) {
            throw new NullPointerException("input stream is null.");
        }
        this.G = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMGIFDrawable");
        try {
            this.f133673f = ((IGIFJNIService) n0.c(IGIFJNIService.class)).openByInputStrem(inputStreamOpenRawResource, iArr);
        } catch (Throwable th6) {
            m2.n("MicroMsg.GIF.MMGIFDrawable", th6, "[-] Fail to open gif.", new Object[0]);
            this.f133673f = 0L;
        }
        f();
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void a() {
        this.f133671d = false;
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void b() {
        this.f133672e = true;
        this.f133671d = false;
        long j16 = this.f133673f;
        this.f133673f = 0L;
        ((IGIFJNIService) n0.c(IGIFJNIService.class)).recycle(j16);
        this.f133680p = null;
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void c() {
        this.f133672e = false;
        this.f133671d = true;
        ((la) ((u6) n0.c(u6.class))).aa(this.N, 0L);
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void d() {
        if (this.f133672e) {
            return;
        }
        this.f133671d = true;
        Runnable runnable = this.L;
        this.A = SystemClock.uptimeMillis();
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ((f) runnable).run();
            return;
        }
        r3 r3Var = this.H;
        if (r3Var != null) {
            r3Var.d(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        String str;
        if (this.f133673f == 0) {
            return;
        }
        if (this.f133677m) {
            this.f133678n.set(getBounds());
            this.f133675h = this.f133678n.width() / this.f133674g[0];
            this.f133676i = this.f133678n.height() / this.f133674g[1];
            this.f133677m = false;
        }
        if (this.f133679o.getShader() != null) {
            m2.j("MicroMsg.GIF.MMGIFDrawable", "colors drawRect ", null);
            canvas.drawRect(this.f133678n, this.f133679o);
            return;
        }
        if (this.f133689y == 0) {
            this.f133689y = System.currentTimeMillis();
        }
        int[] iArr = this.f133680p;
        if (iArr == null) {
            str = "MicroMsg.GIF.MMGIFDrawable";
            m2.e(str, "colors is null.", null);
        } else if (this.f133682r || this.f133681q == null) {
            int length = iArr.length;
            int[] iArr2 = this.f133674g;
            if (length == iArr2[0] * iArr2[1]) {
                canvas.scale(this.f133675h, this.f133676i);
                int[] iArr3 = this.f133674g;
                int i16 = iArr3[0];
                str = "MicroMsg.GIF.MMGIFDrawable";
                canvas.drawBitmap(iArr, 0, i16, 0.0f, 0.0f, i16, iArr3[1], true, this.f133679o);
            } else {
                str = "MicroMsg.GIF.MMGIFDrawable";
                canvas.scale(this.f133675h, this.f133676i);
                canvas.drawRGB(a1.CTRL_INDEX, a1.CTRL_INDEX, a1.CTRL_INDEX);
                m2.s(str, "colors is not equal width*height. length:%d width:%d height:%d", Integer.valueOf(iArr.length), Integer.valueOf(this.f133674g[0]), Integer.valueOf(this.f133674g[1]));
            }
        } else {
            canvas.scale(this.f133678n.width() / this.f133681q.getWidth(), this.f133678n.width() / this.f133681q.getHeight());
            canvas.drawBitmap(this.f133681q, 0.0f, 0.0f, this.f133679o);
            str = "MicroMsg.GIF.MMGIFDrawable";
        }
        this.f133690z = System.currentTimeMillis() - this.f133689y;
        if (!this.C) {
            int[] iArr4 = this.f133674g;
            if (iArr4[2] >= 1) {
                if (iArr4[4] < 0) {
                    m2.j(str, "current index error. start first frame", null);
                }
                int i17 = this.D;
                if (i17 != 0 && this.E > i17 - 1) {
                    g(this.K, 0L);
                    return;
                } else {
                    if (this.I) {
                        ((la) ((u6) n0.c(u6.class))).aa(this.Q, 0L);
                        this.I = false;
                        return;
                    }
                    return;
                }
            }
        }
        m2.e(str, "framecount:%d errorcode:%d no post and oversize:%b", Integer.valueOf(this.f133674g[2]), Integer.valueOf(this.f133674g[4]), Boolean.valueOf(this.C));
    }

    public float e() {
        if (this.f133685u == 0.0f) {
            float fG = is4.a.g(a3.f181960a) / 2.0f;
            this.f133685u = fG;
            if (fG < 1.0f) {
                this.f133685u = 1.0f;
            } else if (fG > 2.0f) {
                this.f133685u = 2.0f;
            }
        }
        return this.f133685u;
    }

    public void f() {
        int[] iArr;
        int i16;
        m2.j("MicroMsg.GIF.MMGIFDrawable", "gif info pointer:%d", Long.valueOf(this.f133673f));
        if (this.f133673f == 0) {
            return;
        }
        this.f133683s = this.f133674g[2];
        this.B = is4.a.h(a3.f181960a, R.dimen.f37208wm);
        if (this.f133670J || ((i16 = (iArr = this.f133674g)[0]) <= 1024 && iArr[1] <= 1024)) {
            int[] iArr2 = this.f133674g;
            this.f133680p = new int[iArr2[0] * iArr2[1]];
            return;
        }
        m2.s("MicroMsg.GIF.MMGIFDrawable", "emoji width or height over size. Width:%d Height:%d", Integer.valueOf(i16), Integer.valueOf(this.f133674g[1]));
        int i17 = this.B;
        this.f133680p = new int[i17 * i17];
        this.C = true;
        ql3.f.INSTANCE.idkeyStat(401L, 2L, 1L, false);
    }

    public void finalize() throws Throwable {
        try {
            b();
        } catch (Throwable unused) {
            super.finalize();
        }
    }

    public final void g(Runnable runnable, long j16) {
        long jUptimeMillis = SystemClock.uptimeMillis() + j16;
        this.A = jUptimeMillis;
        r3 r3Var = this.H;
        if (r3Var != null) {
            r3Var.postAtTime(runnable, jUptimeMillis);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (this.f133674g[1] * e());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (this.f133674g[0] * e());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f133671d;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f133677m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f133679o.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f133679o.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f133671d = true;
        ((la) ((u6) n0.c(u6.class))).aa(this.M, 0L);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f133671d = false;
        int i16 = this.G;
        if (i16 != 0) {
            m2.j("MicroMsg.GIF.MMGIFDrawable", "summerhardcoder stopPerformance startPerformance:%x ", Integer.valueOf(i16));
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcGifEnable() || WXHardCoderJNI.getInstance().getHcGifFrameEnable(), this.G);
            this.G = 0;
        }
        ((la) ((u6) n0.c(u6.class))).aa(this.P, 300L);
    }

    public k(String str, boolean z16) {
        this.f133671d = true;
        this.f133672e = false;
        int[] iArr = new int[6];
        this.f133674g = iArr;
        this.f133675h = 1.0f;
        this.f133676i = 1.0f;
        this.f133678n = new Rect();
        this.f133679o = new Paint(6);
        this.f133682r = false;
        this.f133683s = 0;
        this.f133684t = -1;
        this.f133686v = 0L;
        this.f133687w = 0L;
        this.f133688x = 0L;
        this.f133689y = 0L;
        this.A = 0L;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.H = f4.f182064b.f182065a;
        this.I = true;
        this.f133670J = false;
        this.K = new e(this);
        this.L = new f(this);
        this.M = new g(this);
        this.N = new h(this);
        this.P = new i(this);
        this.Q = new j(this);
        this.f133670J = z16;
        if (!TextUtils.isEmpty(str)) {
            this.G = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMGIFDrawable");
            try {
                this.f133673f = ((IGIFJNIService) n0.c(IGIFJNIService.class)).openByFilePath(str, iArr);
            } catch (Throwable th6) {
                m2.n("MicroMsg.GIF.MMGIFDrawable", th6, "[-] Fail to open gif.", new Object[0]);
                this.f133673f = 0L;
            }
            f();
            return;
        }
        throw new NullPointerException("file path is null.");
    }

    public k(String str) {
        this.f133671d = true;
        this.f133672e = false;
        int[] iArr = new int[6];
        this.f133674g = iArr;
        this.f133675h = 1.0f;
        this.f133676i = 1.0f;
        this.f133678n = new Rect();
        this.f133679o = new Paint(6);
        this.f133682r = false;
        this.f133683s = 0;
        this.f133684t = -1;
        this.f133686v = 0L;
        this.f133687w = 0L;
        this.f133688x = 0L;
        this.f133689y = 0L;
        this.A = 0L;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.H = f4.f182064b.f182065a;
        this.I = true;
        this.f133670J = false;
        this.K = new e(this);
        this.L = new f(this);
        this.M = new g(this);
        this.N = new h(this);
        this.P = new i(this);
        this.Q = new j(this);
        if (!TextUtils.isEmpty(str)) {
            this.G = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMGIFDrawable");
            try {
                this.f133673f = ((IGIFJNIService) n0.c(IGIFJNIService.class)).openByFilePath(rj.w.a(str, false), iArr);
            } catch (Throwable th6) {
                m2.n("MicroMsg.GIF.MMGIFDrawable", th6, "[-] Fail to open gif.", new Object[0]);
                this.f133673f = 0L;
            }
            f();
            return;
        }
        throw new NullPointerException("file path is null.");
    }

    public k(InputStream inputStream) {
        this.f133671d = true;
        this.f133672e = false;
        int[] iArr = new int[6];
        this.f133674g = iArr;
        this.f133675h = 1.0f;
        this.f133676i = 1.0f;
        this.f133678n = new Rect();
        this.f133679o = new Paint(6);
        this.f133682r = false;
        this.f133683s = 0;
        this.f133684t = -1;
        this.f133686v = 0L;
        this.f133687w = 0L;
        this.f133688x = 0L;
        this.f133689y = 0L;
        this.A = 0L;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.H = f4.f182064b.f182065a;
        this.I = true;
        this.f133670J = false;
        this.K = new e(this);
        this.L = new f(this);
        this.M = new g(this);
        this.N = new h(this);
        this.P = new i(this);
        this.Q = new j(this);
        if (inputStream != null) {
            this.G = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMGIFDrawable");
            try {
                this.f133673f = ((IGIFJNIService) n0.c(IGIFJNIService.class)).openByInputStrem(inputStream, iArr);
            } catch (Throwable th6) {
                m2.n("MicroMsg.GIF.MMGIFDrawable", th6, "[-] Fail to open gif.", new Object[0]);
                this.f133673f = 0L;
            }
            f();
            return;
        }
        throw new NullPointerException("input stream is null.");
    }

    public k(byte[] bArr, String str) {
        this(bArr, false);
        ((com.tencent.mm.feature.emoji.g) ((k5) n0.c(k5.class))).getClass();
        Bitmap bitmapA = vp.c.f385283a.a(str);
        if (bitmapA != null) {
            this.f133681q = bitmapA;
        }
    }

    public k(byte[] bArr, boolean z16) {
        this.f133671d = true;
        this.f133672e = false;
        int[] iArr = new int[6];
        this.f133674g = iArr;
        this.f133675h = 1.0f;
        this.f133676i = 1.0f;
        this.f133678n = new Rect();
        this.f133679o = new Paint(6);
        this.f133682r = false;
        this.f133683s = 0;
        this.f133684t = -1;
        this.f133686v = 0L;
        this.f133687w = 0L;
        this.f133688x = 0L;
        this.f133689y = 0L;
        this.A = 0L;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.H = f4.f182064b.f182065a;
        this.I = true;
        this.f133670J = false;
        this.K = new e(this);
        this.L = new f(this);
        this.M = new g(this);
        this.N = new h(this);
        this.P = new i(this);
        this.Q = new j(this);
        this.f133670J = z16;
        if (bArr != null) {
            this.G = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMGIFDrawable");
            try {
                this.f133673f = ((IGIFJNIService) n0.c(IGIFJNIService.class)).openByByteArray(bArr, iArr);
            } catch (Throwable th6) {
                m2.n("MicroMsg.GIF.MMGIFDrawable", th6, "[-] Fail to open gif.", new Object[0]);
                this.f133673f = 0L;
            }
            f();
            return;
        }
        throw new NullPointerException("bytes is null.");
    }
}
