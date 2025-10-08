package com.tencent.mm.mj_publisher.finder.shoot_composing;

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
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/RecordButtonCircularProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RecordButtonCircularProgressBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f65443d;

    /* renamed from: e, reason: collision with root package name */
    public final int f65444e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f65445f;

    /* renamed from: g, reason: collision with root package name */
    public float f65446g;

    /* renamed from: h, reason: collision with root package name */
    public float f65447h;

    /* renamed from: i, reason: collision with root package name */
    public final RectF f65448i;

    /* renamed from: m, reason: collision with root package name */
    public float f65449m;

    /* renamed from: n, reason: collision with root package name */
    public float f65450n;

    /* renamed from: o, reason: collision with root package name */
    public final Context f65451o;

    public RecordButtonCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65443d = Color.parseColor("#07C160");
        this.f65444e = 255;
        this.f65448i = new RectF();
        this.f65450n = 100.0f;
        this.f65451o = context;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        Paint paint = this.f65445f;
        if (paint != null) {
            canvas.drawArc(this.f65448i, -90.0f, (this.f65449m / this.f65450n) * v2helper.VOIP_ENC_HEIGHT_LV1, false, paint);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Resources resources;
        super.onLayout(z16, i16, i17, i18, i19);
        Context context = this.f65451o;
        float dimensionPixelSize = (context == null || (resources = context.getResources()) == null) ? 0.0f : resources.getDimensionPixelSize(R.dimen.f36464bn);
        this.f65446g = dimensionPixelSize;
        float f16 = dimensionPixelSize / 2;
        this.f65447h = f16;
        RectF rectF = this.f65448i;
        rectF.top = f16;
        rectF.left = f16;
        rectF.right = getWidth() - this.f65447h;
        rectF.bottom = getHeight() - this.f65447h;
        Paint paint = new Paint();
        this.f65445f = paint;
        paint.setColor(this.f65443d);
        paint.setAlpha(this.f65444e);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f65446g);
        paint.setAntiAlias(true);
    }

    public RecordButtonCircularProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f65443d = Color.parseColor("#07C160");
        this.f65444e = 255;
        this.f65448i = new RectF();
        this.f65450n = 100.0f;
        this.f65451o = context;
    }
}
