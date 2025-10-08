package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.ok;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.j2;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/ui/widget/RoundCornerConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y45/j2", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RoundCornerConstraintLayout extends ConstraintLayout {

    /* renamed from: v, reason: collision with root package name */
    public j2 f198006v;

    /* renamed from: w, reason: collision with root package name */
    public final Path f198007w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f198007w = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352103e, 0, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f198006v = new j2(dimension, dimension, dimension, dimension);
        setWillNotDraw(false);
    }

    public final void A() {
        j2 j2Var;
        if (getWidth() <= 0 || getHeight() <= 0 || (j2Var = this.f198006v) == null) {
            return;
        }
        Path path = this.f198007w;
        path.reset();
        path.addPath(ok.c(new RectF(0.0f, 0.0f, getWidth(), getHeight()), j2Var.f429862a, j2Var.f429863b, j2Var.f429865d, j2Var.f429864c, 0.6f));
        path.close();
    }

    public final void C(float f16, float f17, float f18, float f19) {
        j2 j2Var = this.f198006v;
        o.d(j2Var);
        j2Var.f429862a = f16;
        j2 j2Var2 = this.f198006v;
        o.d(j2Var2);
        j2Var2.f429863b = f17;
        j2 j2Var3 = this.f198006v;
        o.d(j2Var3);
        j2Var3.f429864c = f18;
        j2 j2Var4 = this.f198006v;
        o.d(j2Var4);
        j2Var4.f429865d = f19;
        A();
        postInvalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f198007w;
        if (path.isEmpty()) {
            A();
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        A();
    }

    public final void setRadius(float f16) {
        C(f16, f16, f16, f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerConstraintLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f198007w = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352103e, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f198006v = new j2(dimension, dimension, dimension, dimension);
        setWillNotDraw(false);
    }
}
