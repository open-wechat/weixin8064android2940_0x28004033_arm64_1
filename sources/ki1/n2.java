package ki1;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes13.dex */
public class n2 extends View {

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f289821d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f289822e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f289823f;

    /* renamed from: g, reason: collision with root package name */
    public Path f289824g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f289825h;

    /* renamed from: i, reason: collision with root package name */
    public RectF f289826i;

    /* renamed from: m, reason: collision with root package name */
    public int f289827m;

    /* renamed from: n, reason: collision with root package name */
    public int f289828n;

    /* renamed from: o, reason: collision with root package name */
    public int f289829o;

    /* renamed from: p, reason: collision with root package name */
    public int f289830p;

    /* renamed from: q, reason: collision with root package name */
    public int f289831q;

    /* renamed from: r, reason: collision with root package name */
    public int f289832r;

    /* renamed from: s, reason: collision with root package name */
    public int f289833s;

    /* renamed from: t, reason: collision with root package name */
    public int f289834t;

    /* renamed from: u, reason: collision with root package name */
    public int f289835u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f289836v;

    /* renamed from: w, reason: collision with root package name */
    public int f289837w;

    /* renamed from: x, reason: collision with root package name */
    public AnimatorListenerAdapter f289838x;

    public n2(Context context, Bitmap bitmap) {
        super(context);
        this.f289835u = -1;
        this.f289822e = new Paint();
        this.f289824g = new Path();
        this.f289823f = new Paint();
        this.f289823f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f289821d = bitmap;
        this.f289833s = bitmap.getWidth();
        this.f289834t = bitmap.getHeight();
        this.f289825h = new Rect(0, 0, this.f289833s, this.f289834t);
        RectF rectF = new RectF();
        this.f289826i = rectF;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        int i16 = this.f289833s;
        rectF.right = i16;
        rectF.bottom = this.f289834t;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformToFloatBallAnimationMaskView", String.format("init: mWidth:%d mHeight:%d", Integer.valueOf(i16), Integer.valueOf(this.f289834t)), null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f289836v) {
            canvas.translate(this.f289827m, 0.0f);
        }
        this.f289824g.reset();
        Path path = this.f289824g;
        RectF rectF = this.f289826i;
        int i16 = this.f289828n;
        path.addRoundRect(rectF, i16, i16, Path.Direction.CW);
        canvas.clipPath(this.f289824g);
        Bitmap bitmap = this.f289821d;
        Rect rect = this.f289825h;
        canvas.drawBitmap(bitmap, rect, rect, this.f289822e);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f289833s, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f289834t, 1073741824));
    }

    public void setContentStartPosX(int i16) {
        this.f289835u = i16;
    }

    public void setListener(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f289838x = animatorListenerAdapter;
    }
}
