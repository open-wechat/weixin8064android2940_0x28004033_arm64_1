package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class p9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f102862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s9 f102863e;

    public p9(s9 s9Var, long j16) {
        this.f102863e = s9Var;
        this.f102862d = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        View view;
        View viewFindViewById;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY3;
        ViewPropertyAnimator duration3;
        s9 s9Var = this.f102863e;
        s9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "startAdAnimView invoke", null);
        androidx.recyclerview.widget.h3 h3VarG = s9Var.g(this.f102862d);
        if (h3VarG != null && (view = h3VarG.itemView) != null && (viewFindViewById = view.findViewById(R.id.e9w)) != null) {
            if (viewFindViewById.getVisibility() != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "finder_ad_feed_hint_container not visible", null);
                s9Var.f103136q = null;
            } else {
                float dimension = view.getContext().getResources().getDimension(R.dimen.f36543dn);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "startAdAnimView", null);
                View viewFindViewById2 = view.findViewById(R.id.f41053ee3);
                if (viewFindViewById2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "startAdAnimView footer translationY " + viewFindViewById2.getTranslationY() + " footer :0.0", null);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = viewFindViewById2.animate();
                    if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationY3 = viewPropertyAnimatorAnimate.translationY(dimension + 0.0f)) != null && (duration3 = viewPropertyAnimatorTranslationY3.setDuration(300L)) != null) {
                        duration3.start();
                    }
                }
                View viewFindViewById3 = view.findViewById(s9Var.f103129j);
                if (viewFindViewById3 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "startAdAnimView seekLayoutId translationY " + viewFindViewById3.getTranslationY() + " seekLayoutId :0.0", null);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewFindViewById3.animate();
                    if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorAnimate2.translationY(0.0f + dimension)) != null && (duration2 = viewPropertyAnimatorTranslationY2.setDuration(300L)) != null) {
                        duration2.start();
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "startAdAnimView adTip translationY " + viewFindViewById.getTranslationY() + " adTip :0.0", null);
                ViewPropertyAnimator viewPropertyAnimatorAnimate3 = viewFindViewById.animate();
                if (viewPropertyAnimatorAnimate3 != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate3.translationY(0.0f + dimension)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null && (listener = duration.setListener(new r9(s9Var))) != null) {
                    listener.start();
                }
                s9Var.f103136q = view;
            }
        }
        s9Var.f103132m = null;
    }
}
