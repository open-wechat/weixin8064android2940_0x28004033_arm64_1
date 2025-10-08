package wd1;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.dialog.AppBrandGameEvaluateOptionView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.qq4;
import wq4.r37;

/* loaded from: classes7.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandGameEvaluateOptionView f390635d;

    public e1(AppBrandGameEvaluateOptionView appBrandGameEvaluateOptionView) {
        this.f390635d = appBrandGameEvaluateOptionView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppBrandGameEvaluateOptionView appBrandGameEvaluateOptionView = this.f390635d;
        d1 d1Var = appBrandGameEvaluateOptionView.f85875e;
        if (d1Var == null) {
            kotlin.jvm.internal.o.o("optionChooseCallback");
            throw null;
        }
        qq4 qq4Var = appBrandGameEvaluateOptionView.f85874d;
        if (qq4Var == null) {
            kotlin.jvm.internal.o.o("optionConfig");
            throw null;
        }
        b1 b1Var = (b1) d1Var;
        b1Var.f390582a.setVisibility(4);
        b1Var.f390583b.setVisibility(8);
        b1Var.f390584c.setVisibility(4);
        LinearLayout linearLayout = b1Var.f390585d;
        View viewFindViewById = linearLayout.findViewById(R.id.kkb);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$9", "onOptionChoose", "(Lcom/tencent/mm/protocal/protobuf/OptionItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$9", "onOptionChoose", "(Lcom/tencent/mm/protocal/protobuf/OptionItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c1 c1Var = b1Var.f390589h;
        if (c1Var.f390625p) {
            return;
        }
        View viewFindViewById2 = linearLayout.findViewById(R.id.ned);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper", "animateShowThanksViewAndSubmit", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntimeWC;Landroid/widget/LinearLayout;Lcom/tencent/mm/protocal/protobuf/OptionItem;Ljava/lang/Runnable;Lcom/tencent/mm/protocal/protobuf/WxagGameOriginalReviewConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper", "animateShowThanksViewAndSubmit", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntimeWC;Landroid/widget/LinearLayout;Lcom/tencent/mm/protocal/protobuf/OptionItem;Ljava/lang/Runnable;Lcom/tencent/mm/protocal/protobuf/WxagGameOriginalReviewConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = (ImageView) linearLayout.findViewById(R.id.o68);
        imageView.setAlpha(0.0f);
        imageView.setScaleX(0.48076922f);
        imageView.setScaleY(0.48076922f);
        imageView.setRotation(24.0f);
        imageView.setVisibility(0);
        TextView textView = (TextView) linearLayout.findViewById(R.id.o69);
        r37 r37Var = b1Var.f390588g;
        textView.setText(r37Var.f408710g);
        textView.setAlpha(0.0f);
        textView.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new q0(c1Var, imageView, textView));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.48076922f, 1.0f);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.addUpdateListener(new r0(c1Var, imageView));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 24.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(1300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, objectAnimatorOfFloat);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new s0(c1Var, b1Var.f390587f));
        animatorSet.start();
        c1Var.i(b1Var.f390586e, false, qq4Var, r37Var);
    }
}
