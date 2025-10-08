package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f163326d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163327e;

    public e(i iVar, s0 s0Var) {
        this.f163326d = iVar;
        this.f163327e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f163326d;
        iVar.getClass();
        s0 s0Var = this.f163327e;
        Context context = s0Var.f20431e;
        TextView textView = (TextView) s0Var.n(R.id.om3);
        if (textView != null) {
            textView.setVisibility(8);
        }
        View viewN = s0Var.n(R.id.hl4);
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.hvt);
        View viewN2 = s0Var.n(R.id.hl3);
        View viewN3 = s0Var.n(R.id.nhv);
        viewGroup.setVisibility(0);
        AccelerateInterpolator accelerateInterpolator = iVar.f163333h;
        long j16 = iVar.f163332g;
        if (viewN2 != null) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.42f, 1.0f, 1.42f, viewN2.getWidth() * 0.5f, viewN2.getHeight() * 0.5f);
            scaleAnimation.setInterpolator(accelerateInterpolator);
            scaleAnimation.setDuration(j16);
            scaleAnimation.setFillEnabled(true);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setFillBefore(false);
            scaleAnimation.setAnimationListener(new h());
            viewN2.startAnimation(scaleAnimation);
        }
        if (viewN3 != null) {
            viewN3.setOnClickListener(a.f163318d);
        }
        ViewGroup viewGroup2 = (ViewGroup) s0Var.n(R.id.cpc);
        if (viewGroup2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup2.animate();
            viewPropertyAnimatorAnimate.setDuration(j16);
            viewPropertyAnimatorAnimate.setInterpolator(accelerateInterpolator);
            viewPropertyAnimatorAnimate.setUpdateListener(new c(iVar, context, viewGroup, viewN, viewN3));
            viewPropertyAnimatorAnimate.setListener(new d());
            viewPropertyAnimatorAnimate.start();
        }
        ViewGroup viewGroup3 = (ViewGroup) s0Var.n(R.id.cpo);
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        TextView textView2 = (TextView) s0Var.n(R.id.oqc);
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
