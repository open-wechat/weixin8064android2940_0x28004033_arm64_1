package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import fa.h;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import m9.b;
import m9.i;

/* loaded from: classes12.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: f, reason: collision with root package name */
    public final i f26264f;

    /* renamed from: g, reason: collision with root package name */
    public final i f26265g;

    public FabTransformationScrimBehavior() {
        this.f26264f = new i(75L, 150L);
        this.f26265g = new i(0L, 150L);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet x(View view, View view2, boolean z16, boolean z17) {
        ObjectAnimator objectAnimatorOfFloat;
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        i iVar = z16 ? this.f26264f : this.f26265g;
        if (z16) {
            if (!z17) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/google/android/material/transformation/FabTransformationScrimBehavior", "createScrimAnimation", "(Landroid/view/View;ZZLjava/util/List;Ljava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                a.f(view2, "com/google/android/material/transformation/FabTransformationScrimBehavior", "createScrimAnimation", "(Landroid/view/View;ZZLjava/util/List;Ljava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        iVar.a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        AnimatorSet animatorSet = new AnimatorSet();
        b.a(animatorSet, arrayList);
        animatorSet.addListener(new h(this, z16, view2));
        return animatorSet;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26264f = new i(75L, 150L);
        this.f26265g = new i(0L, 150L);
    }
}
