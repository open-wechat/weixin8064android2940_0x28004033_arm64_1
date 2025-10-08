package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class vc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ wc f108666d;

    /* renamed from: e */
    public final /* synthetic */ View f108667e;

    public vc(wc wcVar, View view) {
        this.f108666d = wcVar;
        this.f108667e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        Drawable background;
        wc wcVar = this.f108666d;
        if (wcVar.v0()) {
            ViewGroup viewGroup = wcVar.f108857w;
            if (viewGroup != null && (background = viewGroup.getBackground()) != null) {
                wcVar.E = background;
            }
            ViewGroup viewGroup2 = wcVar.f108857w;
            if (viewGroup2 != null) {
                viewGroup2.setBackground(null);
            }
        } else {
            wc.s1(wcVar);
            View view = this.f108667e;
            if (view.getMeasuredWidth() == 0 || view.getMeasuredHeight() == 0) {
                StringBuilder sb6 = new StringBuilder("showFinishBg but costInnerContainer size:");
                sb6.append(view.getMeasuredWidth());
                sb6.append('-');
                sb6.append(view.getMeasuredHeight());
                sb6.append(",freeTimeOverPag:");
                MMPAGView mMPAGView = wcVar.D;
                sb6.append((mMPAGView == null || (layoutParams2 = mMPAGView.getLayoutParams()) == null) ? null : Integer.valueOf(layoutParams2.width));
                sb6.append('-');
                MMPAGView mMPAGView2 = wcVar.D;
                sb6.append((mMPAGView2 == null || (layoutParams = mMPAGView2.getLayoutParams()) == null) ? null : Integer.valueOf(layoutParams.height));
                sb6.append('!');
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", sb6.toString(), null);
                view.getViewTreeObserver().addOnGlobalLayoutListener((mc) ((oh5.n) wcVar.F).getValue());
            }
            Drawable background2 = view.getBackground();
            if (background2 != null) {
                wcVar.E = background2;
            }
            view.setBackground(null);
        }
        MMPAGView mMPAGView3 = wcVar.D;
        if (mMPAGView3 != null) {
            mMPAGView3.setVisibility(0);
        }
        MMPAGView mMPAGView4 = wcVar.D;
        if (mMPAGView4 != null) {
            mMPAGView4.g();
        }
        MMPAGView mMPAGView5 = wcVar.D;
        if (mMPAGView5 != null) {
            mMPAGView5.setAlpha(0.0f);
        }
        MMPAGView mMPAGView6 = wcVar.D;
        if (mMPAGView6 == null || (viewPropertyAnimatorAnimate = mMPAGView6.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.start();
    }
}
