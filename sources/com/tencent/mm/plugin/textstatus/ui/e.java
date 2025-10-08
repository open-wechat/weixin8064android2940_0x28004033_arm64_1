package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ CustomStatusView f163885d;

    /* renamed from: e */
    public final /* synthetic */ Context f163886e;

    /* renamed from: f */
    public final /* synthetic */ View f163887f;

    public e(CustomStatusView customStatusView, Context context, View view) {
        this.f163885d = customStatusView;
        this.f163886e = context;
        this.f163887f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        it.getAnimatedFraction();
        float animatedFraction = it.getAnimatedFraction();
        MMEditText mMEditText = this.f163885d.f163472g;
        if (mMEditText != null) {
            mMEditText.setVisibility(0);
        }
        CustomStatusView customStatusView = this.f163885d;
        CustomStatusView.a(customStatusView, customStatusView.f163472g, 0, (int) (s65.x.a(this.f163886e, 48.0f) * animatedFraction));
        CustomStatusView customStatusView2 = this.f163885d;
        CustomStatusView.a(customStatusView2, customStatusView2.f163477o, 0, (int) (s65.x.a(this.f163886e, 64.0f) * animatedFraction));
        if (animatedFraction >= 0.5f) {
            if (p64.i.a().x()) {
                View view = this.f163885d.f163476n;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/CustomStatusView$expand$1$2$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/CustomStatusView$expand$1$2$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                View view2 = this.f163885d.f163476n;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/CustomStatusView$expand$1$2$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/CustomStatusView$expand$1$2$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            View view3 = this.f163885d.f163479q;
            if (view3 != null) {
                view3.setBackground(this.f163886e.getDrawable(R.drawable.b6h));
            }
            this.f163887f.setBackground(this.f163886e.getDrawable(R.drawable.btj));
        }
        if (animatedFraction >= 1.0d) {
            MMEditText mMEditText2 = this.f163885d.f163472g;
            if (mMEditText2 != null) {
                mMEditText2.requestFocus();
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            d dVar = new d(this.f163885d, this.f163886e);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(dVar, 50L, false);
        }
    }
}
