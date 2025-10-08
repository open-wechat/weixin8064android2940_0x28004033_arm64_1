package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.widget.TextView;
import wq4.dt5;
import wq4.hh2;

/* loaded from: classes2.dex */
public final class ff implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f124194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f124195e;

    public ff(FinderPopupBubbleView finderPopupBubbleView, us4.n nVar) {
        this.f124194d = finderPopupBubbleView;
        this.f124195e = nVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f124195e.a(oh5.f0.f319900a);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        le leVar = FinderPopupBubbleView.B;
        this.f124194d.v();
        this.f124195e.a(oh5.f0.f319900a);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", "animation_end", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        String str;
        dt5 dt5Var;
        kotlin.jvm.internal.o.g(p06, "p0");
        FinderPopupBubbleView finderPopupBubbleView = this.f124194d;
        TextView title = finderPopupBubbleView.getTitle();
        hh2 hh2Var = finderPopupBubbleView.f123538u;
        if (hh2Var == null || (dt5Var = hh2Var.f400793e) == null || (str = dt5Var.f397624d) == null) {
            str = "";
        }
        title.setText(str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", "animation_start=" + finderPopupBubbleView.getTopPlaceHolderHeight() + ',' + finderPopupBubbleView.getRightPlaceHolderWidth() + ',' + finderPopupBubbleView.getIconSize() + ',' + finderPopupBubbleView.f123534q + ',' + finderPopupBubbleView.f123535r, null);
    }
}
