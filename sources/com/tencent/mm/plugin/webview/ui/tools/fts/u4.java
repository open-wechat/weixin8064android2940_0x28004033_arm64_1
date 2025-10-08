package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class u4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f174632d;

    public u4(a5 a5Var) {
        this.f174632d = a5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        a5 a5Var = this.f174632d;
        float[][] fArr = a5Var.f174332o;
        float[] fArr2 = fArr[1];
        float f16 = fArr2[1];
        float f17 = fArr2[0];
        float f18 = ((f16 - f17) * fFloatValue) + f17;
        float[] fArr3 = fArr[0];
        float f19 = fArr3[1];
        float f26 = fArr3[0];
        a5Var.f174322e.setX(f18);
        a5Var.f174322e.setY(((f19 - f26) * fFloatValue) + f26);
        float[] fArr4 = a5Var.f174333p;
        float f27 = fArr4[1];
        float f28 = fArr4[0];
        a5Var.f174323f.setY(((f27 - f28) * fFloatValue) + f28);
        View view2 = a5Var.f174323f;
        float f29 = 1.0f - fFloatValue;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f29));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        int i16 = a5Var.f174337t;
        if (i16 == 1 || i16 == 3) {
            View view3 = a5Var.f174330m;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(fFloatValue));
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                View view4 = a5Var.f174330m;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = a5Var.f174330m;
                if (view5 != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view5.getLayoutParams();
                    layoutParams.leftMargin = (int) (a5Var.f174319b * f29);
                    a5Var.f174330m.setLayoutParams(layoutParams);
                }
            }
            View view6 = a5Var.f174331n;
            if (view6 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view7 = a5Var.f174331n;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Float.valueOf(fFloatValue));
                Collections.reverse(arrayList5);
                ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view7.setAlpha(((Float) arrayList5.get(0)).floatValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        } else if (i16 == 2 && (view = a5Var.f174330m) != null) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(Float.valueOf(fFloatValue));
            Collections.reverse(arrayList6);
            ie0.a.d(view, arrayList6.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList6.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view8 = a5Var.f174330m;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        a5Var.getClass();
        View view9 = a5Var.f174322e;
        int i17 = a5Var.f174321d;
        a5Var.getClass();
        a5Var.getClass();
        view9.setPadding((int) ((fFloatValue * (i17 - 0)) + 0), 0, 0, 0);
        a5Var.f174322e.getPaddingLeft();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) a5Var.f174322e.getLayoutParams();
        int i18 = a5Var.f174318a;
        int i19 = (int) (i18 * f29);
        layoutParams2.leftMargin = i19;
        layoutParams2.rightMargin = 0;
        layoutParams2.width = ((int) a5Var.f174332o[2][0]) + ((i18 - i19) * 2);
        a5Var.f174322e.setLayoutParams(layoutParams2);
    }
}
