package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class t7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FinderDrawerLayout f125049d;

    public t7(FinderDrawerLayout finderDrawerLayout) {
        this.f125049d = finderDrawerLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderDrawerLayout finderDrawerLayout = this.f125049d;
        View view = finderDrawerLayout.f123202h;
        if (view == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        float translationY = (1.0f * view.getTranslationY()) / finderDrawerLayout.f123205n;
        Iterator it5 = finderDrawerLayout.f123212u.iterator();
        while (it5.hasNext()) {
            ((w65.d) it5.next()).a(translationY);
        }
        di5.l translationCallback = finderDrawerLayout.getTranslationCallback();
        if (translationCallback != null) {
            translationCallback.invoke(Float.valueOf(translationY));
        }
    }
}
