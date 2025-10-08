package com.tencent.mm.plugin.appbrand.widget.desktop;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.dynamicbackground.view.GradientColorBackgroundView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import td1.a0;
import td1.b;
import td1.c;
import td1.d;
import td1.d0;
import td1.o0;
import td1.p0;
import td1.y;
import yr.i3;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopContainerView;", "Landroid/widget/FrameLayout;", "Landroid/view/ViewGroup;", "d", "Landroid/view/ViewGroup;", "getContentView", "()Landroid/view/ViewGroup;", "contentView", "Ltd1/o0;", "value", "n", "Ltd1/o0;", "getCallback", "()Ltd1/o0;", "setCallback", "(Ltd1/o0;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "td1/c", "appbrand-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AppBrandDesktopContainerView extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public final ViewGroup contentView;

    /* renamed from: e */
    public final ViewGroup f85818e;

    /* renamed from: f */
    public final p0 f85819f;

    /* renamed from: g */
    public final TextView f85820g;

    /* renamed from: h */
    public final y f85821h;

    /* renamed from: i */
    public final y f85822i;

    /* renamed from: m */
    public boolean f85823m;

    /* renamed from: n, reason: from kotlin metadata */
    public o0 callback;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppBrandDesktopContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a() {
        if (b()) {
            m2.j("MicroMsg.AppBrandDesktopContainerView", "animateHideDesktopView", null);
            o0 o0Var = this.callback;
            if (o0Var != null) {
                ((c) o0Var).B();
            }
            this.f85823m = true;
            ViewGroup viewGroup = this.contentView;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationX", 0.0f, getWidth());
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat2.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f85818e, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat3.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.addListener(new d(this));
            animatorSet.start();
        }
    }

    public final boolean b() {
        return this.contentView.getVisibility() == 0;
    }

    public final o0 getCallback() {
        return this.callback;
    }

    public final ViewGroup getContentView() {
        return this.contentView;
    }

    public final void setCallback(o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        c cVar = new c(this, o0Var);
        this.callback = cVar;
        this.f85819f.setCallback(cVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandDesktopContainerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ((xr.c) ((i3) n0.c(i3.class))).getClass();
        this.f85821h = new a0();
        ((xr.c) ((i3) n0.c(i3.class))).getClass();
        this.f85822i = new d0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.f85818e = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        GradientColorBackgroundView gradientColorBackgroundView = new GradientColorBackgroundView(context2);
        frameLayout.addView(gradientColorBackgroundView, new RelativeLayout.LayoutParams(-1, -1));
        m2.j("MicroMsg.MultiTaskViewBgParticleColorConfig", "getColorConfig " + oj.C(), null);
        k93.d dVar = oj.C() ? k93.d.f287830f : k93.d.f287831g;
        gradientColorBackgroundView.post(new lp.y(gradientColorBackgroundView, dVar.f287835d, dVar.f287836e));
        gradientColorBackgroundView.setUpdateMode(1);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setBackgroundColor(a.d(getContext(), R.color.UN_BW_0_Alpha_0_3));
        frameLayout.addView(frameLayout2, new RelativeLayout.LayoutParams(-1, -1));
        frameLayout.setVisibility(8);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ((i3) n0.c(i3.class)).getClass();
        View viewInflate = layoutInflaterFrom.inflate(R.layout.ek, (ViewGroup) this, false);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.contentView = viewGroup;
        KeyEvent.Callback callbackFindViewById = viewGroup.findViewById(R.id.wq);
        o.f(callbackFindViewById, "findViewById(...)");
        this.f85819f = (p0) callbackFindViewById;
        View viewFindViewById = viewGroup.findViewById(R.id.wp);
        o.f(viewFindViewById, "findViewById(...)");
        this.f85820g = (TextView) viewFindViewById;
        ((WeImageView) viewGroup.findViewById(R.id.actionbar_up_indicator_btn)).setOnClickListener(new b(this));
        addView(viewGroup, new FrameLayout.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = nk.h(context);
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = a.f(getContext(), R.dimen.ma);
        viewGroup.setVisibility(8);
    }
}
