package com.tencent.mm.plugin.finder.live.widget;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView;

/* loaded from: classes.dex */
public final class ux implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f113350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveTaskBannerViewNew f113351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f113352f;

    public ux(di5.a aVar, FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew, String str) {
        this.f113350d = aVar;
        this.f113351e = finderLiveTaskBannerViewNew;
        this.f113352f = str;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (((Boolean) this.f113350d.invoke()).booleanValue()) {
            return;
        }
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew = this.f113351e;
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = finderLiveTaskBannerViewNew.f111178e;
        if (finderLiveMarqueeTextView == null) {
            kotlin.jvm.internal.o.o("txtView");
            throw null;
        }
        int edge13A = finderLiveTaskBannerViewNew.getEdge13A() - finderLiveTaskBannerViewNew.getEdge2A();
        View view = finderLiveTaskBannerViewNew.f111180g;
        if (view == null) {
            kotlin.jvm.internal.o.o("iconView");
            throw null;
        }
        int width = view.getWidth();
        View view2 = finderLiveTaskBannerViewNew.f111180g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("iconView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        int iB = width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams) : 0);
        View view3 = finderLiveTaskBannerViewNew.f111180g;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("iconView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i16 = edge13A - (iB + (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0));
        ViewGroup.LayoutParams layoutParams3 = finderLiveMarqueeTextView.getLayoutParams();
        layoutParams3.width = i16;
        finderLiveMarqueeTextView.setLayoutParams(layoutParams3);
        FinderLiveMarqueeTextView finderLiveMarqueeTextView2 = finderLiveTaskBannerViewNew.f111178e;
        if (finderLiveMarqueeTextView2 == null) {
            kotlin.jvm.internal.o.o("txtView");
            throw null;
        }
        finderLiveMarqueeTextView2.d(this.f113352f, true);
        FinderLiveMarqueeTextView finderLiveMarqueeTextView3 = finderLiveTaskBannerViewNew.f111178e;
        if (finderLiveMarqueeTextView3 != null) {
            finderLiveMarqueeTextView3.e();
        } else {
            kotlin.jvm.internal.o.o("txtView");
            throw null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
