package com.tencent.mm.plugin.taskbar.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\b\f\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/taskbar/ui/TaskBarBottomView;", "Landroid/view/View;", "", "topRadius", "Loh5/f0;", "setTopRoundRadius", "color", "setDrawColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-taskbar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class TaskBarBottomView extends View {

    /* renamed from: d, reason: collision with root package name */
    public Context f162587d;

    /* renamed from: e, reason: collision with root package name */
    public int f162588e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f162589f;

    /* renamed from: g, reason: collision with root package name */
    public final Path f162590g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f162591h;

    /* renamed from: i, reason: collision with root package name */
    public float f162592i;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f162593m;

    /* renamed from: n, reason: collision with root package name */
    public final RectF f162594n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskBarBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f162589f = new Paint();
        this.f162590g = new Path();
        this.f162591h = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.f162593m = new RectF();
        this.f162594n = new RectF();
        this.f162587d = context;
        this.f162588e = getResources().getColor(R.color.f35480cz);
        a(8);
    }

    public final void a(int i16) {
        float fB = is4.a.b(getContext(), i16);
        this.f162592i = fB;
        float[] fArr = this.f162591h;
        fArr[0] = fB;
        fArr[1] = fB;
        fArr[2] = fB;
        fArr[3] = fB;
        com.tencent.mm.sdk.platformtools.m2.j("Mp.AppBrandDesktopBottomView", "computeRadius radius: %f", Float.valueOf(fB));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
        int i16 = this.f162588e;
        Paint paint = this.f162589f;
        paint.setColor(i16);
        paint.setStyle(Paint.Style.FILL);
        if (eo.h.b(20)) {
            this.f162590g.addRoundRect(getLeft(), getTop(), getRight(), getBottom(), this.f162591h, Path.Direction.CCW);
            Path path = this.f162590g;
            canvas.drawPath(path, paint);
            path.reset();
            return;
        }
        float f16 = 2;
        this.f162593m.set(getLeft(), getTop(), getLeft() + (this.f162592i * f16), getTop() + (this.f162592i * f16));
        this.f162594n.set(getRight() - (this.f162592i * f16), getTop(), getRight(), getTop() + (this.f162592i * f16));
        canvas.drawArc(this.f162593m, 180.0f, 90.0f, true, this.f162589f);
        canvas.drawArc(this.f162594n, 270.0f, 90.0f, true, this.f162589f);
        float left = getLeft() + this.f162592i;
        float top = getTop();
        float right = getRight();
        float f17 = this.f162592i;
        canvas.drawRect(left, top, right - f17, f17, this.f162589f);
        canvas.drawRect(getLeft(), getTop() + this.f162592i, getRight(), getBottom(), this.f162589f);
    }

    public final void setDrawColor(int i16) {
        this.f162588e = i16;
        invalidate();
    }

    public final void setTopRoundRadius(int i16) {
        a(i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskBarBottomView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f162589f = new Paint();
        this.f162590g = new Path();
        this.f162591h = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.f162593m = new RectF();
        this.f162594n = new RectF();
        this.f162587d = context;
        this.f162588e = getResources().getColor(R.color.f35480cz);
        a(8);
    }
}
