package qt2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class g6 extends Drawable {

    /* renamed from: o */
    public static final Paint f339827o;

    /* renamed from: a */
    public final ImageView f339828a;

    /* renamed from: b */
    public Bitmap f339829b;

    /* renamed from: c */
    public z10.a f339830c;

    /* renamed from: f */
    public long f339833f;

    /* renamed from: g */
    public int f339834g;

    /* renamed from: h */
    public int f339835h;

    /* renamed from: i */
    public ft2.i2 f339836i;

    /* renamed from: j */
    public long f339837j;

    /* renamed from: k */
    public final Rect f339838k = new Rect();

    /* renamed from: l */
    public boolean f339839l = false;

    /* renamed from: m */
    public boolean f339840m = false;

    /* renamed from: n */
    public boolean f339841n = false;

    /* renamed from: d */
    public String f339831d = "";

    /* renamed from: e */
    public String f339832e = "";

    static {
        Paint paint = new Paint();
        f339827o = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
    }

    public g6(ImageView imageView) {
        this.f339828a = imageView;
    }

    public static void a(ImageView imageView, int i16, String str, String str2, long j16, int i17, long j17) {
        c(imageView, i16, str, str2, j16, i17, null, null, j17);
    }

    public static void b(ImageView imageView, int i16, String str, String str2, long j16, int i17, z10.a aVar, long j17) {
        c(imageView, i16, str, str2, j16, i17, aVar, null, j17);
    }

    public static void c(ImageView imageView, int i16, String str, String str2, long j16, int i17, z10.a aVar, ft2.i2 i2Var, long j17) {
        ImageView imageView2;
        Bitmap bitmap;
        Drawable drawable = imageView.getDrawable();
        g6 g6Var = drawable instanceof g6 ? (g6) drawable : new g6(imageView);
        if (i2Var == null) {
            g6Var.f339836i = null;
            g6Var.f339839l = false;
        } else if (!i2Var.equals(g6Var.f339836i)) {
            g6Var.f339839l = true;
            g6Var.f339836i = i2Var;
        }
        if (g6Var.f339835h != i17) {
            g6Var.f339840m = true;
            g6Var.f339835h = i17;
        }
        if (g6Var.f339837j != j17) {
            g6Var.f339841n = true;
            g6Var.f339837j = j17;
        }
        g6Var.f339830c = aVar;
        String str3 = x8.K0(str) ? str2 : str;
        if (x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ThumbDrawable", "filepath is null or nil", null);
        } else if (!g6Var.f339831d.equals(str3) || (bitmap = g6Var.f339829b) == null || bitmap.isRecycled() || g6Var.f339839l || g6Var.f339840m || g6Var.f339841n) {
            ft2.i2 i2Var2 = g6Var.f339836i;
            if (i2Var2 != null) {
                i2Var2.toString();
            }
            if (g6Var.f339839l) {
                g6Var.f339839l = false;
            }
            g6Var.f339831d.equals(str3);
            if (g6Var.f339840m) {
                g6Var.f339840m = false;
            }
            if (g6Var.f339841n) {
                g6Var.f339841n = false;
            }
            g6Var.f339831d = str3;
            g6Var.f339832e = str2;
            g6Var.f339833f = j16;
            g6Var.f339834g = i16;
            Bitmap bitmapF = ft2.p0.g().f(g6Var.f339831d, g6Var.f339832e, g6Var.f339833f, g6Var.f339836i, g6Var.f339837j);
            g6Var.f339829b = bitmapF;
            if (bitmapF != null) {
                bitmapF.isRecycled();
            }
            Bitmap bitmap2 = g6Var.f339829b;
            ImageView imageView3 = g6Var.f339828a;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                ft2.p0.g().a(new f6(imageView3, st2.a0.d(g6Var.f339831d, g6Var.f339836i, g6Var.f339835h)));
                imageView2 = imageView3;
                Bitmap bitmapE = ft2.p0.g().e(g6Var.f339831d, i16, str2, j16, g6Var.f339836i, g6Var.f339835h, g6Var.f339837j);
                g6Var.f339829b = bitmapE;
                if (bitmapE != null) {
                    bitmapE.isRecycled();
                }
            } else {
                Bitmap bitmap3 = g6Var.f339829b;
                if (bitmap3 != null) {
                    bitmap3.isRecycled();
                }
                imageView2 = imageView3;
            }
            Bitmap bitmap4 = g6Var.f339829b;
            if (bitmap4 != null && !bitmap4.isRecycled()) {
                imageView2.invalidate();
            }
        } else {
            Bitmap bitmap5 = g6Var.f339829b;
            if (bitmap5 != null) {
                bitmap5.isRecycled();
            }
        }
        imageView.setImageDrawable(g6Var);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f339829b;
        if (bitmap == null || bitmap.isRecycled()) {
            ft2.p0.g().a(new f6(this.f339828a, st2.a0.d(this.f339831d, this.f339836i, this.f339835h)));
            Bitmap bitmapE = ft2.p0.g().e(this.f339831d, this.f339834g, this.f339832e, this.f339833f, this.f339836i, this.f339835h, this.f339837j);
            this.f339829b = bitmapE;
            if (bitmapE != null) {
                bitmapE.isRecycled();
            }
        }
        Bitmap bitmap2 = this.f339829b;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        z10.a aVar = this.f339830c;
        if (aVar != null) {
            aVar.a();
            this.f339830c = null;
        }
        Bitmap bitmap3 = this.f339829b;
        int width = bitmap3.getWidth();
        int height = bitmap3.getHeight();
        Rect rect = this.f339838k;
        if (width > height) {
            rect.top = 0;
            rect.bottom = bitmap3.getHeight();
            int width2 = (bitmap3.getWidth() - bitmap3.getHeight()) >> 1;
            rect.left = width2;
            rect.right = width2 + bitmap3.getHeight();
        } else {
            rect.left = 0;
            rect.right = bitmap3.getWidth();
            int height2 = (bitmap3.getHeight() - bitmap3.getWidth()) >> 1;
            rect.top = height2;
            rect.bottom = height2 + bitmap3.getWidth();
        }
        canvas.drawBitmap(this.f339829b, rect, getBounds(), f339827o);
        getBounds().toString();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return 400;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return 400;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i16, int i17, int i18, int i19) {
        super.setBounds(i16, i17, i18, i19);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        rect.toString();
        super.setBounds(rect);
    }
}
