package com.tencent.mm.plugin.finder.view;

import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f125361d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(FinderCommentFooter finderCommentFooter) {
        super(0);
        this.f125361d = finderCommentFooter;
    }

    @Override // di5.a
    public Object invoke() {
        this.f125361d.animate().setInterpolator(new DecelerateInterpolator()).setDuration(220L).setListener(null).translationY(0.0f).start();
        return oh5.f0.f319900a;
    }
}
