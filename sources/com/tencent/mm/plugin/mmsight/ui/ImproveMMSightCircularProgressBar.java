package com.tencent.mm.plugin.mmsight.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/mmsight/ui/ImproveMMSightCircularProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mmsightui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ImproveMMSightCircularProgressBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f140332d;

    /* renamed from: e, reason: collision with root package name */
    public final int f140333e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f140334f;

    /* renamed from: g, reason: collision with root package name */
    public float f140335g;

    /* renamed from: h, reason: collision with root package name */
    public float f140336h;

    /* renamed from: i, reason: collision with root package name */
    public final RectF f140337i;

    /* renamed from: m, reason: collision with root package name */
    public b2 f140338m;

    /* renamed from: n, reason: collision with root package name */
    public float f140339n;

    /* renamed from: o, reason: collision with root package name */
    public float f140340o;

    /* renamed from: p, reason: collision with root package name */
    public float f140341p;

    /* renamed from: q, reason: collision with root package name */
    public final Context f140342q;

    /* renamed from: r, reason: collision with root package name */
    public q f140343r;

    public ImproveMMSightCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140332d = Color.parseColor("#07C160");
        this.f140333e = 255;
        this.f140337i = new RectF();
        this.f140340o = 100.0f;
        this.f140342q = context;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Paint paint = this.f140334f;
        if (paint != null) {
            canvas.drawArc(this.f140337i, -90.0f, (this.f140339n / this.f140340o) * v2helper.VOIP_ENC_HEIGHT_LV1, false, paint);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Resources resources;
        super.onLayout(z16, i16, i17, i18, i19);
        Context context = this.f140342q;
        float dimensionPixelSize = (context == null || (resources = context.getResources()) == null) ? 0.0f : resources.getDimensionPixelSize(R.dimen.f36464bn);
        this.f140335g = dimensionPixelSize;
        float f16 = dimensionPixelSize / 2;
        this.f140336h = f16;
        RectF rectF = this.f140337i;
        rectF.top = f16;
        rectF.left = f16;
        rectF.right = getWidth() - this.f140336h;
        rectF.bottom = getHeight() - this.f140336h;
        Paint paint = new Paint();
        this.f140334f = paint;
        paint.setColor(this.f140332d);
        paint.setAlpha(this.f140333e);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f140335g);
        paint.setAntiAlias(true);
    }

    public ImproveMMSightCircularProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140332d = Color.parseColor("#07C160");
        this.f140333e = 255;
        this.f140337i = new RectF();
        this.f140340o = 100.0f;
        this.f140342q = context;
    }
}
