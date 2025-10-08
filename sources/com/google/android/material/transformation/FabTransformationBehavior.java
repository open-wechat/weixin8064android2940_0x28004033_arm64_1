package com.google.android.material.transformation;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import fa.g;
import m9.a;
import m9.i;
import m9.j;

/* loaded from: classes12.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: f, reason: collision with root package name */
    public final Rect f26260f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f26261g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f26262h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f26263i;

    public FabTransformationBehavior() {
        this.f26260f = new Rect();
        this.f26261g = new RectF();
        this.f26262h = new RectF();
        this.f26263i = new int[2];
    }

    public final float A(g gVar, i iVar, float f16, float f17) {
        long j16 = iVar.f303601a;
        i iVarD = gVar.f227583a.d("expansion");
        float interpolation = iVar.b().getInterpolation((((iVarD.f303601a + iVarD.f303602b) + 17) - j16) / iVar.f303602b);
        TimeInterpolator timeInterpolator = a.f303588a;
        return f16 + (interpolation * (f17 - f16));
    }

    public final void B(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f26263i);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract g C(Context context, boolean z16);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void c(c cVar) {
        if (cVar.f6688h == 0) {
            cVar.f6688h = 80;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0336  */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.AnimatorSet x(android.view.View r26, android.view.View r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transformation.FabTransformationBehavior.x(android.view.View, android.view.View, boolean, boolean):android.animation.AnimatorSet");
    }

    public final float y(View view, View view2, j jVar) {
        RectF rectF = this.f26261g;
        RectF rectF2 = this.f26262h;
        B(view, rectF);
        B(view2, rectF2);
        jVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float z(View view, View view2, j jVar) {
        RectF rectF = this.f26261g;
        RectF rectF2 = this.f26262h;
        B(view, rectF);
        B(view2, rectF2);
        jVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26260f = new Rect();
        this.f26261g = new RectF();
        this.f26262h = new RectF();
        this.f26263i = new int[2];
    }
}
