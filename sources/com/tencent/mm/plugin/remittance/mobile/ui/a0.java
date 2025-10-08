package com.tencent.mm.plugin.remittance.mobile.ui;

import android.animation.Animator;
import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class a0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f147329d;

    /* renamed from: e */
    public final /* synthetic */ int f147330e;

    public a0(MobileRemitNumberInputUI mobileRemitNumberInputUI, WeakReference weakReference, int i16) {
        this.f147329d = weakReference;
        this.f147330e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        View view = (View) this.f147329d.get();
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
            layoutParams2.setMargins(layoutParams.leftMargin, this.f147330e, layoutParams.rightMargin, layoutParams.bottomMargin);
            view.setLayoutParams(layoutParams2);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
