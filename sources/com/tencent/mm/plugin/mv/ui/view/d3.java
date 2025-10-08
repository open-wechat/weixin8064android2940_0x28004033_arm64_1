package com.tencent.mm.plugin.mv.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class d3 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricView f143006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f143007e;

    public d3(MusicMvLyricView musicMvLyricView, View view) {
        this.f143006d = musicMvLyricView;
        this.f143007e = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        MusicMvLyricView musicMvLyricView = this.f143006d;
        if (!musicMvLyricView.f142887y) {
            musicMvLyricView.f142887y = true;
            WxRecyclerView wxRecyclerView = musicMvLyricView.lyricRv;
            if (wxRecyclerView != null) {
                wxRecyclerView.setFadingEdgeLength(0);
            }
            musicMvLyricView.f142878p.setFade(true);
        }
        View view = this.f143007e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$doInFadingAnimation$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$doInFadingAnimation$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f143007e.invalidate();
    }
}
