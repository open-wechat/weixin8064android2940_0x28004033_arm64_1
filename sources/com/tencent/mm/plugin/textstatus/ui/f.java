package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomStatusView f163970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f163971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f163972f;

    public f(CustomStatusView customStatusView, Context context, View view) {
        this.f163970d = customStatusView;
        this.f163971e = context;
        this.f163972f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        it.getAnimatedFraction();
        float animatedFraction = it.getAnimatedFraction();
        CustomStatusView customStatusView = this.f163970d;
        MMEditText mMEditText = customStatusView.f163472g;
        Context context = this.f163971e;
        CustomStatusView.a(customStatusView, mMEditText, 0, (int) (s65.x.a(context, 48.0f) - (s65.x.a(context, 48.0f) * animatedFraction)));
        CustomStatusView.a(customStatusView, customStatusView.f163477o, 0, (int) (s65.x.a(context, 64.0f) - (s65.x.a(context, 64.0f) * animatedFraction)));
        if (animatedFraction >= 0.5f) {
            View view = customStatusView.f163476n;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/CustomStatusView$fold$1$2$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/CustomStatusView$fold$1$2$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = customStatusView.f163479q;
            if (view2 != null) {
                view2.setBackground(null);
            }
            this.f163972f.setBackground(context.getDrawable(R.drawable.b6i));
        }
        if (animatedFraction >= 1.0d) {
            MMEditText mMEditText2 = customStatusView.f163472g;
            if (mMEditText2 != null) {
                mMEditText2.setVisibility(8);
            }
            TextView tvInputTips = customStatusView.getTvInputTips();
            if (tvInputTips != null) {
                tvInputTips.setVisibility(0);
            }
        }
    }
}
