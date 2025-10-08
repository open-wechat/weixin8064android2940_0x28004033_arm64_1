package com.tencent.mm.mj_publisher.finder.shoot_composing.crop;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropDrawView;", "Landroid/view/View;", "Landroid/graphics/RectF;", "i", "Landroid/graphics/RectF;", "getClipRect", "()Landroid/graphics/RectF;", "clipRect", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class CropDrawView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f65531d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f65532e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f65533f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f65534g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f65535h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final RectF clipRect;

    /* renamed from: m, reason: collision with root package name */
    public boolean f65537m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f65538n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f65539o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f65540p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f65541q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f65542r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f65543s;

    /* renamed from: t, reason: collision with root package name */
    public final float f65544t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropDrawView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final RectF getClipRect() {
        return this.clipRect;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        boolean z16 = this.f65539o;
        RectF rectF = this.clipRect;
        if (z16) {
            float width = getWidth();
            float f16 = rectF.top;
            Paint paint = this.f65533f;
            canvas.drawRect(0.0f, 0.0f, width, f16, paint);
            canvas.drawRect(0.0f, rectF.top, rectF.left, rectF.bottom, paint);
            canvas.drawRect(0.0f, rectF.bottom, getWidth(), getHeight(), paint);
            canvas.drawRect(rectF.right, rectF.top, getWidth(), rectF.bottom, paint);
        }
        canvas.drawRect(rectF, this.f65531d);
        boolean z17 = this.f65541q;
        Paint paint2 = this.f65534g;
        float f17 = this.f65544t;
        if (z17) {
            float f18 = rectF.left;
            float f19 = rectF.top;
            canvas.drawRect(f18, f19, rectF.right, f19 + f17, paint2);
        }
        if (this.f65542r) {
            float f26 = rectF.right;
            canvas.drawRect(f26 - f17, rectF.top, f26, rectF.bottom, paint2);
        }
        if (this.f65543s) {
            float f27 = rectF.left;
            float f28 = rectF.bottom;
            canvas.drawRect(f27, f28 - f17, rectF.right, f28, paint2);
        }
        if (this.f65540p) {
            float f29 = rectF.left;
            canvas.drawRect(f29, rectF.top, f29 + f17, rectF.bottom, paint2);
        }
        boolean z18 = this.f65537m;
        Paint paint3 = this.f65532e;
        if (z18) {
            float f36 = (rectF.top + rectF.bottom) / 2.0f;
            canvas.drawLine(rectF.left, f36, rectF.right, f36, paint3);
        }
        if (this.f65538n) {
            float f37 = (rectF.left + rectF.right) / 2.0f;
            canvas.drawLine(f37, rectF.top, f37, rectF.bottom, paint3);
        }
        String string = m.a(getContext()).getString(R.string.o8j);
        o.f(string, "getString(...)");
        Rect rect = new Rect();
        Paint paint4 = this.f65535h;
        paint4.getTextBounds(string, 0, string.length(), rect);
        canvas.drawText(string, (rectF.right + rectF.left) / 2, (rectF.top - (m.a(a3.f181960a).getDisplayMetrics().density * 10.0f)) - paint4.getFontMetricsInt().descent, paint4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropDrawView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5.0f);
        paint.setPathEffect(null);
        this.f65531d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(5.0f);
        float f16 = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 5);
        paint2.setPathEffect(new DashPathEffect(new float[]{f16, f16}, 0.0f));
        this.f65532e = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(m.a(context).getColor(R.color.afm, null));
        paint3.setStyle(Paint.Style.FILL);
        this.f65533f = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(-1);
        paint4.setStyle(Paint.Style.FILL);
        this.f65534g = paint4;
        Paint paint5 = new Paint();
        paint5.setAntiAlias(true);
        paint5.setColor(-1);
        paint5.setStrokeWidth(2.0f);
        paint5.setTextSize((int) (m.a(a3.f181960a).getDisplayMetrics().density * 12));
        paint5.setTextAlign(Paint.Align.CENTER);
        this.f65535h = paint5;
        this.clipRect = new RectF();
        this.f65539o = true;
        this.f65544t = 10.0f;
    }
}
