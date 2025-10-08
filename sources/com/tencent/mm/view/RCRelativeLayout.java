package com.tencent.mm.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.j3;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/view/RCRelativeLayout;", "Landroid/widget/RelativeLayout;", "", "r", "Loh5/f0;", "setRadius", "Ls65/j3;", "cornerRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RCRelativeLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public j3 f200095d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f200096e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RCRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f200095d = new j3(0.0f, 0.0f, 0.0f, 0.0f);
        this.f200096e = new Path();
        if (attributeSet != null) {
            a(attributeSet, 0);
        }
    }

    public final void a(AttributeSet attributeSet, int i16) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, hh0.a.A, i16, 0);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                float dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, is4.a.b(getContext(), 4) * 1.0f);
                j3 j3Var = this.f200095d;
                j3Var.f352519a = dimension;
                j3Var.f352520b = dimension;
                j3Var.f352521c = dimension;
                j3Var.f352522d = dimension;
                m2.j("RCRelativeLayout", "initAttribute radius:" + this.f200095d, null);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        j3 j3Var = this.f200095d;
        if (j3Var.f352519a > 0.0f || j3Var.f352520b > 0.0f || j3Var.f352521c > 0.0f || j3Var.f352522d > 0.0f) {
            Path path = this.f200096e;
            path.reset();
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            j3 j3Var2 = this.f200095d;
            float f16 = j3Var2.f352519a;
            float f17 = j3Var2.f352520b;
            float f18 = j3Var2.f352522d;
            float f19 = j3Var2.f352521c;
            path.addRoundRect(rectF, new float[]{f16, f16, f17, f17, f18, f18, f19, f19}, Path.Direction.CCW);
            path.close();
            canvas.clipPath(path);
        }
        super.dispatchDraw(canvas);
    }

    public final void setRadius(j3 cornerRadius) {
        o.g(cornerRadius, "cornerRadius");
        this.f200095d = cornerRadius;
        requestLayout();
    }

    public final void setRadius(float f16) {
        j3 j3Var = this.f200095d;
        j3Var.f352519a = f16;
        j3Var.f352520b = f16;
        j3Var.f352521c = f16;
        j3Var.f352522d = f16;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RCRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f200095d = new j3(0.0f, 0.0f, 0.0f, 0.0f);
        this.f200096e = new Path();
        if (attributeSet != null) {
            a(attributeSet, i16);
        }
    }
}
