package com.tencent.mm.plugin.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class n extends b {
    public final Resources A;

    /* renamed from: e, reason: collision with root package name */
    public final int f133694e;

    /* renamed from: f, reason: collision with root package name */
    public final int f133695f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f133696g;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f133698i;

    /* renamed from: m, reason: collision with root package name */
    public final int f133699m;

    /* renamed from: n, reason: collision with root package name */
    public final int f133700n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f133701o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f133702p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f133703q;

    /* renamed from: r, reason: collision with root package name */
    public final String f133704r;

    /* renamed from: s, reason: collision with root package name */
    public int f133705s;

    /* renamed from: v, reason: collision with root package name */
    public boolean f133708v;

    /* renamed from: z, reason: collision with root package name */
    public final Context f133712z;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f133693d = false;

    /* renamed from: h, reason: collision with root package name */
    public int f133697h = 0;

    /* renamed from: t, reason: collision with root package name */
    public float f133706t = 1.0f;

    /* renamed from: u, reason: collision with root package name */
    public float f133707u = 1.0f;

    /* renamed from: w, reason: collision with root package name */
    public final Rect f133709w = new Rect();

    /* renamed from: x, reason: collision with root package name */
    public final Paint f133710x = new Paint(6);

    /* renamed from: y, reason: collision with root package name */
    public final q3 f133711y = new q3(Looper.getMainLooper());
    public long B = 0;
    public final Runnable C = new l(this);
    public final Runnable D = new m(this);

    public n(Context context, boolean z16, boolean z17, boolean z18, int i16, int[] iArr, String str) {
        this.f133698i = null;
        this.f133701o = false;
        this.f133702p = true;
        this.f133703q = true;
        this.f133705s = 0;
        this.f133712z = context;
        Resources resources = context.getResources();
        this.A = resources;
        this.f133701o = z16;
        this.f133702p = z17;
        this.f133703q = z18;
        this.f133704r = str;
        this.f133695f = i16;
        this.f133696g = iArr;
        if (z16) {
            this.f133698i = e(i16);
        } else if (z17) {
            this.f133698i = e(iArr[0]);
        } else {
            int identifier = resources.getIdentifier(str.split("\\.")[0], "drawable", context.getPackageName());
            context.getPackageName();
            this.f133698i = e(identifier);
        }
        Bitmap bitmap = this.f133698i;
        if (bitmap != null) {
            this.f133699m = bitmap.getWidth();
            this.f133700n = this.f133698i.getHeight();
        } else {
            this.f133699m = 1;
            this.f133700n = 1;
        }
        if (iArr.length == 3) {
            this.f133694e = 300;
        } else {
            this.f133694e = 100;
        }
        this.f133705s = 0;
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void a() {
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void b() {
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void c() {
    }

    @Override // com.tencent.mm.plugin.gif.b
    public void d() {
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z16 = this.f133708v;
        Rect rect = this.f133709w;
        if (z16) {
            rect.set(getBounds());
            this.f133706t = rect.width() / this.f133699m;
            this.f133707u = rect.height() / this.f133700n;
            this.f133708v = false;
        }
        Paint paint = this.f133710x;
        if (paint.getShader() != null) {
            m2.j("MicroMsg.GIF.MMGIFGameDrawable", "shader is not null.", null);
            canvas.drawRect(rect, paint);
            return;
        }
        canvas.scale(this.f133706t, this.f133707u);
        if (this.f133701o) {
            Bitmap bitmapE = e(this.f133695f);
            this.f133698i = bitmapE;
            if (bitmapE == null || bitmapE.isRecycled()) {
                return;
            }
            canvas.drawBitmap(this.f133698i, 0.0f, 0.0f, paint);
            return;
        }
        if (!this.f133702p) {
            String str = this.f133704r.split("\\.")[0];
            Context context = this.f133712z;
            int identifier = this.A.getIdentifier(str, "drawable", context.getPackageName());
            context.getPackageName();
            Bitmap bitmapE2 = e(identifier);
            this.f133698i = bitmapE2;
            if (bitmapE2 == null || bitmapE2.isRecycled()) {
                return;
            }
            canvas.drawBitmap(this.f133698i, 0.0f, 0.0f, paint);
            return;
        }
        int i16 = this.f133697h;
        int[] iArr = this.f133696g;
        Bitmap bitmapE3 = e(iArr[i16]);
        this.f133698i = bitmapE3;
        if (bitmapE3 != null && !bitmapE3.isRecycled()) {
            canvas.drawBitmap(this.f133698i, 0.0f, 0.0f, paint);
        }
        int i17 = this.f133697h + 1;
        this.f133697h = i17;
        int i18 = this.f133705s;
        Runnable runnable = this.C;
        q3 q3Var = this.f133711y;
        int i19 = this.f133694e;
        if (i18 < 3) {
            if (i17 >= iArr.length) {
                this.f133697h = 0;
                if (this.f133703q) {
                    this.f133705s = i18 + 1;
                } else {
                    this.f133705s = 0;
                }
            }
            long j16 = i19;
            this.B = SystemClock.uptimeMillis() + j16;
            if (q3Var != null) {
                q3Var.postDelayed(runnable, j16);
                return;
            }
            return;
        }
        this.f133702p = false;
        long j17 = i19;
        this.B = SystemClock.uptimeMillis() + j17;
        if (q3Var != null) {
            q3Var.postDelayed(runnable, j17);
        }
        Runnable runnable2 = this.D;
        this.B = SystemClock.uptimeMillis() + 0;
        if (q3Var != null) {
            q3Var.postDelayed(runnable2, 0L);
        }
    }

    public Bitmap e(int i16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(this.A);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/gif/MMGIFGameDrawable", "getBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/gif/MMGIFGameDrawable", "getBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f133700n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f133699m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f133693d;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f133708v = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f133710x.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f133710x.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f133693d = true;
        this.f133711y.post(this.C);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f133693d = false;
    }
}
