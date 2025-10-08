package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.d3;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/ui/widget/TopRoundCornerConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y45/d3", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class TopRoundCornerConstraintLayout extends ConstraintLayout {

    /* renamed from: v, reason: collision with root package name */
    public d3 f198058v;

    /* renamed from: w, reason: collision with root package name */
    public final Path f198059w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopRoundCornerConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f198059w = new Path();
        A(context, attributeSet, 0);
    }

    public final void A(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.H, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f198058v = new d3(dimension, dimension, 0.0f, 0.0f);
        setWillNotDraw(false);
    }

    public final void C() {
        d3 d3Var;
        if (getWidth() <= 0 || getHeight() <= 0 || (d3Var = this.f198058v) == null) {
            return;
        }
        Path path = this.f198059w;
        path.reset();
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f16 = d3Var.f429816a;
        float f17 = d3Var.f429817b;
        path.addRoundRect(rectF, new float[]{f16, f16, f17, f17, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        path.close();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f198059w;
        if (path.isEmpty()) {
            C();
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        C();
    }

    public final void setRadius(float f16) {
        d3 d3Var = this.f198058v;
        o.d(d3Var);
        d3Var.f429816a = f16;
        d3 d3Var2 = this.f198058v;
        o.d(d3Var2);
        d3Var2.f429817b = f16;
        C();
        postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopRoundCornerConstraintLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f198059w = new Path();
        A(context, attributeSet, i16);
    }
}
