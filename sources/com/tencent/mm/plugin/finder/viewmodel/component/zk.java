package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;

/* loaded from: classes2.dex */
public final class zk implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f128502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f128503e;

    public zk(fl flVar, float f16) {
        this.f128502d = flVar;
        this.f128503e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        FinderEdgeTransparentView finderEdgeTransparentView = (FinderEdgeTransparentView) this.f128502d.findViewById(R.id.nuq);
        if (finderEdgeTransparentView != null) {
            finderEdgeTransparentView.setEdgeWidth(animatedFraction * this.f128503e);
        }
    }
}
