package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.ui.ok;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.k2;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/ui/widget/RoundCornerFrameLayout;", "Landroid/widget/FrameLayout;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y45/k2", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RoundCornerFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public k2 f198008d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f198009e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerFrameLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.f198009e = new Path();
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.H, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f198008d = new k2(dimension, dimension, dimension, dimension);
        setWillNotDraw(false);
    }

    public final void b() {
        k2 k2Var;
        if (getWidth() <= 0 || getHeight() <= 0 || (k2Var = this.f198008d) == null) {
            return;
        }
        Path path = this.f198009e;
        path.reset();
        path.addPath(ok.c(new RectF(0.0f, 0.0f, getWidth(), getHeight()), k2Var.f429869a, k2Var.f429870b, k2Var.f429872d, k2Var.f429871c, 0.6f));
        path.close();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f198009e;
        if (path.isEmpty()) {
            b();
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        b();
    }

    public final void setRadius(float f16) {
        k2 k2Var = this.f198008d;
        o.d(k2Var);
        k2Var.f429869a = f16;
        k2 k2Var2 = this.f198008d;
        o.d(k2Var2);
        k2Var2.f429870b = f16;
        k2 k2Var3 = this.f198008d;
        o.d(k2Var3);
        k2Var3.f429871c = f16;
        k2 k2Var4 = this.f198008d;
        o.d(k2Var4);
        k2Var4.f429872d = f16;
        b();
        postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f198009e = new Path();
        a(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f198009e = new Path();
        a(context, attributeSet, i16);
    }
}
