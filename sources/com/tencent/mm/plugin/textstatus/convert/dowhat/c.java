package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;
import rd5.u0;

/* loaded from: classes3.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f163321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f163322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f163323f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f163324g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f163325h;

    public c(i iVar, Context context, ViewGroup viewGroup, View view, View view2) {
        this.f163321d = iVar;
        this.f163322e = context;
        this.f163323f = viewGroup;
        this.f163324g = view;
        this.f163325h = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        it.getAnimatedFraction();
        float animatedFraction = it.getAnimatedFraction();
        MMEditText mMEditText = this.f163321d.f163334i;
        if (mMEditText != null) {
            mMEditText.setVisibility(0);
        }
        MMEditText mMEditText2 = this.f163321d.f163334i;
        int iA = (int) (s65.x.a(this.f163322e, 48.0f) * animatedFraction);
        if (mMEditText2 != null) {
            ViewGroup.LayoutParams layoutParams = mMEditText2.getLayoutParams();
            layoutParams.height = iA;
            mMEditText2.setLayoutParams(layoutParams);
        }
        i iVar = this.f163321d;
        ViewGroup viewGroup = this.f163323f;
        int iA2 = (int) (s65.x.a(this.f163322e, 64.0f) * animatedFraction);
        iVar.getClass();
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            layoutParams2.height = iA2;
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (animatedFraction >= 0.5f) {
            View view = this.f163324g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$expand$3$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$expand$3$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f163325h.setBackground(this.f163322e.getDrawable(R.drawable.btn));
        }
        if (animatedFraction >= 1.0d) {
            MMEditText mMEditText3 = this.f163321d.f163334i;
            if (mMEditText3 != null) {
                mMEditText3.requestFocus();
            }
            u0 u0Var = t0.f344539d;
            b bVar = new b(this.f163321d, this.f163322e);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(bVar, 50L, false);
        }
    }
}
