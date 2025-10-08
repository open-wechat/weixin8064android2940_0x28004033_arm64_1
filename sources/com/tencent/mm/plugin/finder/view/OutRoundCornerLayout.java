package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/OutRoundCornerLayout;", "Landroid/widget/FrameLayout;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/jq", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class OutRoundCornerLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public jq f123739d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f123740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutRoundCornerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123740e = new Path();
        a(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.H, i16, 0);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f123739d = new jq(dimension, dimension, dimension, dimension);
        setWillNotDraw(false);
    }

    public final void b() {
        jq jqVar;
        if (getWidth() <= 0 || getHeight() <= 0 || (jqVar = this.f123739d) == null) {
            return;
        }
        Path path = this.f123740e;
        path.reset();
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f16 = jqVar.f124458a;
        float f17 = jqVar.f124459b;
        float f18 = jqVar.f124461d;
        float f19 = jqVar.f124460c;
        path.addRoundRect(rectF, new float[]{f16, f16, f17, f17, f18, f18, f19, f19}, Path.Direction.CCW);
        path.close();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Path path = this.f123740e;
        if (path.isEmpty()) {
            b();
        }
        int iSave = canvas.save();
        canvas.clipPath(path, Region.Op.DIFFERENCE);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        b();
    }

    public final void setRadius(float f16) {
        jq jqVar = this.f123739d;
        kotlin.jvm.internal.o.d(jqVar);
        jqVar.f124458a = f16;
        jq jqVar2 = this.f123739d;
        kotlin.jvm.internal.o.d(jqVar2);
        jqVar2.f124459b = f16;
        jq jqVar3 = this.f123739d;
        kotlin.jvm.internal.o.d(jqVar3);
        jqVar3.f124460c = f16;
        jq jqVar4 = this.f123739d;
        kotlin.jvm.internal.o.d(jqVar4);
        jqVar4.f124461d = f16;
        b();
        postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutRoundCornerLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123740e = new Path();
        a(context, attributeSet, i16);
    }
}
