package gf0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class f implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public final Context f237914d;

    /* renamed from: e, reason: collision with root package name */
    public final String f237915e;

    /* renamed from: f, reason: collision with root package name */
    public IEmojiInfo f237916f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f237917g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f237918h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f237919i;

    /* renamed from: m, reason: collision with root package name */
    public PointF f237920m;

    /* renamed from: q, reason: collision with root package name */
    public boolean f237924q;

    /* renamed from: s, reason: collision with root package name */
    public final PointF f237926s;

    /* renamed from: t, reason: collision with root package name */
    public float f237927t;

    /* renamed from: u, reason: collision with root package name */
    public float f237928u;

    /* renamed from: y, reason: collision with root package name */
    public PointF f237932y;

    /* renamed from: z, reason: collision with root package name */
    public float f237933z;

    /* renamed from: n, reason: collision with root package name */
    public int f237921n = 0;

    /* renamed from: o, reason: collision with root package name */
    public float f237922o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    public float f237923p = 1.0f;

    /* renamed from: r, reason: collision with root package name */
    public boolean f237925r = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f237929v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f237930w = true;

    /* renamed from: x, reason: collision with root package name */
    public String f237931x = null;

    public f(Context context, Matrix matrix, String str, IEmojiInfo iEmojiInfo, Rect rect, Rect rect2) {
        new ArrayList();
        this.f237915e = str;
        this.f237916f = iEmojiInfo;
        this.f237914d = context;
        this.f237918h = rect;
        this.f237919i = rect2;
        this.f237920m = new PointF();
        this.f237926s = new PointF();
    }

    public void A(float f16, float f17, float f18, int i16) {
        this.f237920m.offset(f16, f17);
        if (0.0f != f18) {
            this.f237922o = f18;
        }
        this.f237921n = i16;
    }

    public void clear() {
        m2.j("MicroMsg.EmojiItem", "[clear]", null);
        Bitmap bitmap = this.f237917g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.EmojiItem", "bitmap recycle %s", this.f237917g.toString());
        this.f237917g.recycle();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public f clone() {
        f fVar;
        CloneNotSupportedException e16;
        try {
            fVar = (f) super.clone();
        } catch (CloneNotSupportedException e17) {
            fVar = null;
            e16 = e17;
        }
        try {
            PointF pointF = this.f237920m;
            fVar.f237920m = new PointF(pointF.x, pointF.y);
            fVar.f237916f = this.f237916f;
        } catch (CloneNotSupportedException e18) {
            e16 = e18;
            m2.n("MicroMsg.EmojiItem", e16, "", new Object[0]);
            return fVar;
        }
        return fVar;
    }

    public void g(float f16, float f17, float f18, int i16) {
        this.f237917g = j(r());
        Rect rect = this.f237918h;
        this.f237927t = (rect.width() * 1.2f) / this.f237917g.getWidth();
        float f19 = this.f237927t * f18;
        this.f237927t = f19;
        float fWidth = ((rect.width() * 0.1f) / this.f237917g.getWidth()) * f18;
        this.f237928u = fWidth;
        if (this.f237930w) {
            this.f237923p = (float) (fWidth + ((f19 - fWidth) * 0.28d));
        } else {
            this.f237923p = 1.0f;
        }
        this.f237921n = i16;
        this.f237922o *= this.f237923p;
        m2.j("MicroMsg.EmojiItem", "MAX_SCALE:%s MIN_SCALE:%s mInitScale:%s, mScale:%s", Float.valueOf(f19), Float.valueOf(this.f237928u), Float.valueOf(this.f237923p), Float.valueOf(this.f237922o));
        x(f16, f17);
    }

    public void h(float f16, float f17, int i16, float f18, int i17) {
        this.f237917g = j(r());
        float f19 = i17;
        this.f237927t = (1.2f * f19) / r0.getWidth();
        this.f237928u = (f19 * 0.1f) / this.f237917g.getWidth();
        this.f237923p = 1.0f;
        this.f237921n = i16;
        this.f237922o = f18;
        m2.j("MicroMsg.EmojiItem", "MAX_SCALE:%s MIN_SCALE:%s mInitScale:%s, mScale:%s, mRotation:%s", Float.valueOf(this.f237927t), Float.valueOf(this.f237928u), Float.valueOf(this.f237923p), Float.valueOf(this.f237922o), Integer.valueOf(this.f237921n));
        x(f16, f17);
    }

    public void i(Canvas canvas) {
        Bitmap bitmap = this.f237917g;
        if (bitmap == null || bitmap.isRecycled()) {
            m2.s("MicroMsg.EmojiItem", "[draw] null == bitmap || bitmap isRecycled", null);
            return;
        }
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        float f16 = this.f237927t;
        float f17 = this.f237922o;
        if (f16 < f17) {
            this.f237922o = f16;
        } else {
            float f18 = this.f237928u;
            if (f18 > f17) {
                this.f237922o = f18;
            }
        }
        canvas.save();
        PointF pointF = this.f237920m;
        canvas.translate(pointF.x, pointF.y);
        canvas.rotate(this.f237921n);
        float f19 = this.f237922o;
        canvas.scale(f19, f19);
        canvas.setDensity(this.f237917g.getDensity());
        if (u()) {
            canvas.drawBitmap(this.f237917g, (-p()) / 2, (-o()) / 2, (Paint) null);
        } else {
            canvas.clipRect(((-p()) / 2) + 40.0f, ((-o()) / 2) + 40.0f, (this.f237917g.getWidth() / 2) - 40.0f, (this.f237917g.getHeight() / 2) - 40.0f);
            canvas.drawBitmap(this.f237917g, (-p()) / 2, (-o()) / 2, (Paint) null);
        }
        this.f237917g.getDensity();
        m();
        p();
        m();
        canvas.restore();
        canvas.setDrawFilter(null);
    }

    public Bitmap j(Bitmap bitmap) {
        int width = (int) (bitmap.getWidth() + (m() * 2.0f));
        int height = (int) (bitmap.getHeight() + (m() * 2.0f));
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/items/EmojiItem", "drawBox", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/items/EmojiItem", "drawBox", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        bitmapCreateBitmap.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, m(), m(), (Paint) null);
        Context context = this.f237914d;
        Resources resources = context.getResources();
        ArrayList arrayList2 = new ArrayList();
        Integer numValueOf = Integer.valueOf(R.drawable.emoji_box);
        arrayList2.add(numValueOf);
        arrayList2.add(resources);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/items/EmojiItem", "drawBox", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
        ie0.a.e(obj2, bitmapDecodeResource, "com/tencent/mm/items/EmojiItem", "drawBox", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        byte[] ninePatchChunk = bitmapDecodeResource.getNinePatchChunk();
        Resources resources2 = context.getResources();
        Resources resources3 = context.getResources();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(numValueOf);
        arrayList3.add(resources3);
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/items/EmojiItem", "drawBox", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue());
        ie0.a.e(obj3, bitmapDecodeResource2, "com/tencent/mm/items/EmojiItem", "drawBox", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(resources2, bitmapDecodeResource2, ninePatchChunk, new Rect(), null);
        ninePatchDrawable.setBounds(0, 0, width, height);
        ninePatchDrawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public boolean k() {
        return true;
    }

    public boolean l() {
        return true;
    }

    public float m() {
        return 40.0f;
    }

    public int o() {
        Bitmap bitmap = this.f237917g;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return 0;
    }

    public int p() {
        Bitmap bitmap = this.f237917g;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return 0;
    }

    public Bitmap r() {
        Bitmap bitmap = this.f237917g;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f237917g = this.f237916f.g0(this.f237914d, 480);
        }
        if (this.f237917g == null) {
            m2.e("MicroMsg.EmojiItem", "[getEmojiBitmap] NULL!", null);
            this.f237917g = x.k(120, 120, Bitmap.Config.ARGB_4444, false);
            new Canvas(this.f237917g).drawColor(-7829368);
        }
        return this.f237917g;
    }

    public String s() {
        return this.f237915e;
    }

    public void t(Rect rect, boolean z16) {
        float f16 = this.f237922o;
        float fM = m();
        if (z16) {
            fM = 0.0f;
        }
        double dP = ((p() / 2) - fM) * 1.0f * f16;
        double dO = ((o() / 2) - fM) * 1.0f * f16;
        double d16 = (((this.f237921n + this.f237933z) - 180.0f) * 3.141592653589793d) / 180.0d;
        double dSqrt = (float) Math.sqrt((dP * dP) + (dO * dO));
        int iCos = (int) (this.f237920m.x + ((float) (Math.cos(d16) * dSqrt)));
        int iSin = (int) (this.f237920m.y + ((float) (Math.sin(d16) * dSqrt)));
        double d17 = ((this.f237921n - this.f237933z) * 3.141592653589793d) / 180.0d;
        int iCos2 = (int) (this.f237920m.x + ((float) (Math.cos(d17) * dSqrt)));
        int iSin2 = (int) (this.f237920m.y + ((float) (Math.sin(d17) * dSqrt)));
        double d18 = (((this.f237921n - this.f237933z) + 180.0f) * 3.141592653589793d) / 180.0d;
        double d19 = ((this.f237921n + this.f237933z) * 3.141592653589793d) / 180.0d;
        rect.set(Math.min(iCos, (int) (this.f237920m.x + ((float) (dSqrt * Math.cos(d18))))), Math.min(iSin, iSin2), Math.max(iCos2, (int) (this.f237920m.x + ((float) (Math.cos(d19) * dSqrt)))), Math.max((int) (this.f237920m.y + ((float) (Math.sin(d18) * dSqrt))), (int) (this.f237920m.y + ((float) (dSqrt * Math.sin(d19))))));
    }

    public boolean u() {
        if (this.f237925r) {
            return this.f237924q;
        }
        return false;
    }

    public boolean v() {
        Bitmap bitmap = this.f237917g;
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        m2.j("MicroMsg.EmojiItem", "bitmap recycle %s", this.f237917g.toString());
        this.f237917g.recycle();
        return true;
    }

    public void w() {
        float f16 = this.f237923p;
        double dP = ((p() * 1.0f) / 2.0f) * f16;
        double dO = ((o() * 1.0f) / 2.0f) * f16;
        Math.sqrt((dP * dP) + (dO * dO));
        this.f237933z = (float) Math.toDegrees(Math.atan(dO / dP));
    }

    public void x(float f16, float f17) {
        this.f237920m.set(f16, f17);
        w();
    }

    public void y(boolean z16) {
        this.f237924q = z16;
        if (this.f237925r) {
            return;
        }
        this.f237924q = false;
    }

    public void z(float f16, float f17) {
        this.f237932y = new PointF(f16, f17);
    }

    public f(Context context, Matrix matrix, String str, Rect rect, Rect rect2) {
        new ArrayList();
        this.f237915e = str;
        this.f237914d = context;
        this.f237918h = rect;
        this.f237919i = rect2;
        this.f237920m = new PointF();
        this.f237926s = new PointF();
    }
}
