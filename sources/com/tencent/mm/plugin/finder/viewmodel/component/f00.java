package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f00 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h00 f126276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f126278f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f126279g;

    public f00(h00 h00Var, BaseFinderFeed baseFinderFeed, boolean z16, View view) {
        this.f126276d = h00Var;
        this.f126277e = baseFinderFeed;
        this.f126278f = z16;
        this.f126279g = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        h00 h00Var = this.f126276d;
        com.tencent.mm.sdk.platformtools.m2.j(h00Var.f126506d, "hideTips, feedId: " + this.f126277e.getItemId() + ", fromPayLoad: " + this.f126278f, null);
        View view = this.f126279g;
        h00Var.getClass();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC", "animHideTipsView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC", "animHideTipsView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (viewPropertyAnimatorScaleX = viewPropertyAnimatorAlpha.scaleX(0.5f)) == null || (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(0.5f)) == null || (duration = viewPropertyAnimatorScaleY.setDuration(500L)) == null || (listener = duration.setListener(new d00(view))) == null) {
            return;
        }
        listener.start();
    }
}
