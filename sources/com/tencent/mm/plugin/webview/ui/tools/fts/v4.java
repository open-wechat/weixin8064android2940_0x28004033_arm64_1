package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class v4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f174643d;

    public v4(a5 a5Var) {
        this.f174643d = a5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        a5 a5Var = this.f174643d;
        View view = a5Var.f174322e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$5", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$5", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = a5Var.f174323f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$5", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/SosAnimatorBaseController$5", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        a5Var.f174322e.setX(a5Var.f174332o[1][1]);
        a5Var.f174322e.setY(a5Var.f174332o[0][1]);
        a5Var.f174323f.setY(a5Var.f174333p[1]);
        a5Var.getClass();
        View view3 = a5Var.f174322e;
        int i16 = a5Var.f174321d;
        a5Var.getClass();
        a5Var.getClass();
        view3.setPadding((int) ((fFloatValue * (i16 - 0)) + 0), 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) a5Var.f174322e.getLayoutParams();
        if (layoutParams.leftMargin != 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.width = ((int) a5Var.f174332o[2][0]) + (a5Var.f174318a * 2);
            a5Var.f174322e.setLayoutParams(layoutParams);
        }
    }
}
