package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/ui/widget/RCLinearLayout;", "Landroid/widget/LinearLayout;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class RCLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public float f198003d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f198004e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RCLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        float fB = is4.a.b(getContext(), 4) * 1.0f;
        this.f198003d = fB;
        this.f198004e = new float[]{fB, fB, fB, fB, fB, fB, fB, fB};
        if (attributeSet != null) {
            a(attributeSet, 0);
        }
    }

    public final void a(AttributeSet attributeSet, int i16) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, hh0.a.B, i16, 0);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                float dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, is4.a.b(getContext(), 4) * 1.0f);
                this.f198003d = dimension;
                this.f198004e = new float[]{dimension, dimension, dimension, dimension, dimension, dimension, dimension, dimension};
                m2.j("RCLinearLayout", "initAttribute cornerDp:" + this.f198003d, null);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f198004e, Path.Direction.CW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    public final void setRadius(float f16) {
        this.f198003d = f16;
        this.f198004e = new float[]{f16, f16, f16, f16, f16, f16, f16, f16};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RCLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        float fB = is4.a.b(getContext(), 4) * 1.0f;
        this.f198003d = fB;
        this.f198004e = new float[]{fB, fB, fB, fB, fB, fB, fB, fB};
        if (attributeSet != null) {
            a(attributeSet, i16);
        }
    }
}
