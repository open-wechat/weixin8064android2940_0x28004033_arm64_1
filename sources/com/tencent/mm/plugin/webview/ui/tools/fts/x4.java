package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class x4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f174663d;

    public x4(a5 a5Var) {
        this.f174663d = a5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Float fValueOf = Float.valueOf(1.0f);
        double dAbs = Math.abs(fFloatValue - 1.0f);
        a5 a5Var = this.f174663d;
        if (dAbs > 0.001d) {
            View view = a5Var.f174323f;
            float f16 = 1.0f - fFloatValue;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view2 = a5Var.f174322e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(f16));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        a5Var.f174322e.setX(a5Var.f174332o[1][0]);
        a5Var.f174322e.setY(a5Var.f174332o[0][0]);
        a5Var.f174323f.setY(a5Var.f174333p[0]);
        a5Var.getClass();
        a5Var.f174322e.setPadding(0, 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) a5Var.f174322e.getLayoutParams();
        int i16 = a5Var.f174318a;
        layoutParams.leftMargin = i16;
        layoutParams.rightMargin = i16;
        layoutParams.width = (int) a5Var.f174332o[2][0];
        a5Var.f174322e.setLayoutParams(layoutParams);
        View view3 = a5Var.f174322e;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(fValueOf);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view4 = a5Var.f174323f;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(fValueOf);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$7", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
