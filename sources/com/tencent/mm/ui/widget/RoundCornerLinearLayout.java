package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.ui.ok;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.l2;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/ui/widget/RoundCornerLinearLayout;", "Landroid/widget/LinearLayout;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y45/l2", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class RoundCornerLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public l2 f198018d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f198019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerLinearLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.f198019e = new Path();
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352103e, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f198018d = new l2(dimension, dimension, dimension, dimension);
        setWillNotDraw(false);
    }

    public final void b() {
        l2 l2Var;
        if (getWidth() <= 0 || getHeight() <= 0 || (l2Var = this.f198018d) == null) {
            return;
        }
        Path path = this.f198019e;
        path.reset();
        path.addPath(ok.c(new RectF(0.0f, 0.0f, getWidth(), getHeight()), l2Var.f429875a, l2Var.f429876b, l2Var.f429878d, l2Var.f429877c, 0.6f));
        path.close();
    }

    public final void c(float f16, float f17, float f18, float f19) {
        l2 l2Var = this.f198018d;
        o.d(l2Var);
        l2Var.f429875a = f16;
        l2 l2Var2 = this.f198018d;
        o.d(l2Var2);
        l2Var2.f429876b = f17;
        l2 l2Var3 = this.f198018d;
        o.d(l2Var3);
        l2Var3.f429877c = f18;
        l2 l2Var4 = this.f198018d;
        o.d(l2Var4);
        l2Var4.f429878d = f19;
        b();
        postInvalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f198019e;
        if (path.isEmpty()) {
            b();
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        b();
    }

    public final void setRadius(float f16) {
        c(f16, f16, f16, f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f198019e = new Path();
        a(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f198019e = new Path();
        a(context, attributeSet, i16);
    }
}
