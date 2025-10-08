package com.tencent.mm.ui.chatting.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h0 f190403d;

    public z(h0 h0Var) {
        this.f190403d = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/view/MMRemindDatePickerRemake$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h0 h0Var = this.f190403d;
        Context context = h0Var.f190347a;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cu);
        ViewGroup viewGroup = h0Var.f190353g;
        int height = viewGroup != null ? viewGroup.getHeight() : context.getResources().getDimensionPixelSize(R.dimen.dj);
        ViewGroup viewGroup2 = h0Var.f190353g;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = h0Var.f190355i;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, dimensionPixelSize);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new v(h0Var));
        valueAnimatorOfInt.addListener(new w(h0Var));
        valueAnimatorOfInt.start();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/view/MMRemindDatePickerRemake$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
