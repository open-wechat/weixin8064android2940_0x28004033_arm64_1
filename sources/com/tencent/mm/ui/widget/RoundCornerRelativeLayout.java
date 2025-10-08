package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.ok;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.m2;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/ui/widget/RoundCornerRelativeLayout;", "Landroid/widget/RelativeLayout;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y45/m2", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class RoundCornerRelativeLayout extends RelativeLayout {

    /* renamed from: d */
    public m2 f198020d;

    /* renamed from: e */
    public final Path f198021e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerRelativeLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.f198021e = new Path();
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.H, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f198020d = new m2(dimension, dimension, dimension, dimension);
        setWillNotDraw(false);
    }

    public final void b() {
        m2 m2Var;
        if (getWidth() <= 0 || getHeight() <= 0 || (m2Var = this.f198020d) == null) {
            return;
        }
        Path path = this.f198021e;
        path.reset();
        path.addPath(ok.c(new RectF(0.0f, 0.0f, getWidth(), getHeight()), m2Var.f429883a, m2Var.f429884b, m2Var.f429886d, m2Var.f429885c, 0.6f));
        path.close();
    }

    public final void c(float f16, float f17, float f18, float f19) {
        m2 m2Var = this.f198020d;
        o.d(m2Var);
        m2Var.f429883a = f16;
        m2 m2Var2 = this.f198020d;
        o.d(m2Var2);
        m2Var2.f429884b = f17;
        m2 m2Var3 = this.f198020d;
        o.d(m2Var3);
        m2Var3.f429885c = f18;
        m2 m2Var4 = this.f198020d;
        o.d(m2Var4);
        m2Var4.f429886d = f19;
        b();
        postInvalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f198021e;
        if (path.isEmpty()) {
            b();
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        b();
    }

    public final void setRadius(float f16) {
        c(f16, f16, f16, f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f198021e = new Path();
        a(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f198021e = new Path();
        a(context, attributeSet, i16);
    }
}
