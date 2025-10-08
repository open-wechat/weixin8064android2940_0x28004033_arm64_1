package com.tencent.mm.plugin.finder.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class ki extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFixClickIssueRecyclerView f112312d;

    public ki(FinderLiveFixClickIssueRecyclerView finderLiveFixClickIssueRecyclerView) {
        this.f112312d = finderLiveFixClickIssueRecyclerView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderLiveFixClickIssueRecyclerView finderLiveFixClickIssueRecyclerView = this.f112312d;
        finderLiveFixClickIssueRecyclerView.setAnimating(false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFixClickIssueRecyclerView", "resetTranslationY finish translationY:" + finderLiveFixClickIssueRecyclerView.getTranslationY() + '!', null);
    }
}
