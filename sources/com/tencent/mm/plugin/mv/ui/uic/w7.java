package com.tencent.mm.plugin.mv.ui.uic;

import android.animation.Animator;
import android.view.View;
import android.view.animation.AlphaAnimation;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class w7 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ View f142703d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvSongInfoUIC f142704e;

    public w7(View view, MusicMvSongInfoUIC musicMvSongInfoUIC) {
        this.f142703d = view;
        this.f142704e = musicMvSongInfoUIC;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f142703d;
        View viewFindViewById = view != null ? view.findViewById(R.id.gsl) : null;
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$showLongTryListen$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$showLongTryListen$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MusicMvSongInfoUIC musicMvSongInfoUIC = this.f142704e;
        musicMvSongInfoUIC.getClass();
        if (!(1.0f == viewFindViewById.getAlpha())) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(150L);
            alphaAnimation.setAnimationListener(new r7(viewFindViewById, 1.0f));
            alphaAnimation.setFillAfter(true);
            viewFindViewById.startAnimation(alphaAnimation);
        }
        musicMvSongInfoUIC.f142191n = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
