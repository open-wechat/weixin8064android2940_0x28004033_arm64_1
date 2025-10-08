package com.tencent.mm.plugin.finder.uniComments;

import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(TextStatusCommentFooter textStatusCommentFooter) {
        super(0);
        this.f122490d = textStatusCommentFooter;
    }

    @Override // di5.a
    public Object invoke() {
        this.f122490d.animate().setInterpolator(new DecelerateInterpolator()).setDuration(220L).setListener(null).translationY(0.0f).start();
        return oh5.f0.f319900a;
    }
}
