package xm2;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class k8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425025d;

    public k8(FinderVideoLayout finderVideoLayout) {
        this.f425025d = finderVideoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l onCustomLoadingStatusChange;
        int i16 = FinderVideoLayout.f122927u1;
        FinderVideoLayout finderVideoLayout = this.f425025d;
        finderVideoLayout.getClass();
        if (finderVideoLayout.isEnableShowLoading) {
            o9 videoView = finderVideoLayout.getVideoView();
            if (videoView != null && videoView.getIsViewFocused()) {
                FinderLongVideoPlayerSeekBar longVideoSeekBar = finderVideoLayout.getLongVideoSeekBar();
                if (longVideoSeekBar != null && (onCustomLoadingStatusChange = longVideoSeekBar.getOnCustomLoadingStatusChange()) != null) {
                    onCustomLoadingStatusChange.invoke(Boolean.TRUE);
                    return;
                }
                if (finderVideoLayout.getNewSeekBarLayout() != null) {
                    a20 a20Var = a20.f118939a;
                    if (((Boolean) ((o32.g) ((oh5.n) a20.O4).getValue()).p()).booleanValue()) {
                        FinderFeedNewSeekBarLayout newSeekBarLayout = finderVideoLayout.getNewSeekBarLayout();
                        kotlin.jvm.internal.o.d(newSeekBarLayout);
                        View loadingView = newSeekBarLayout.getLoadingView();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        loadingView.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(loadingView, "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.argb(0, 161, 161, 161), Color.argb(255, 161, 161, 161)});
                        gradientDrawable.setCornerRadius(newSeekBarLayout.getContext().getResources().getDimension(R.dimen.f36459bj));
                        newSeekBarLayout.getLoadingView().setBackground(gradientDrawable);
                        newSeekBarLayout.getLoadingView().getLayoutParams().width = 0;
                        View loadingView2 = newSeekBarLayout.getLoadingView();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Float.valueOf(1.0f));
                        Collections.reverse(arrayList2);
                        ie0.a.d(loadingView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout", "showLoading", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        loadingView2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                        ie0.a.f(loadingView2, "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout", "showLoading", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, newSeekBarLayout.getContext().getResources().getDisplayMetrics().widthPixels - ((int) newSeekBarLayout.getContext().getResources().getDimension(R.dimen.f36526d7)));
                        valueAnimatorOfInt.addUpdateListener(new j0(newSeekBarLayout));
                        valueAnimatorOfInt.setDuration(500L);
                        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new k0(newSeekBarLayout));
                        valueAnimatorOfFloat.setDuration(500L);
                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playSequentially(valueAnimatorOfInt, valueAnimatorOfFloat);
                        animatorSet.addListener(new l0(newSeekBarLayout));
                        animatorSet.setStartDelay(((Number) ((o32.g) ((oh5.n) a20.P4).getValue()).p()).longValue() * 1000);
                        animatorSet.start();
                        newSeekBarLayout.B = animatorSet;
                        return;
                    }
                }
                View loading = finderVideoLayout.getLoading();
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(loading, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                loading.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(loading, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View loading2 = finderVideoLayout.getLoading();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList4);
                ie0.a.d(loading2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                loading2.setAlpha(((Float) arrayList4.get(0)).floatValue());
                ie0.a.f(loading2, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showLoading$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                com.tencent.mm.sdk.platformtools.m2.j(finderVideoLayout.getFTPPTag(), "[showLoading] " + finderVideoLayout.d0(), null);
                float fFloatValue = ((Number) ((o32.g) ((oh5.n) a20.Q4).getValue()).p()).floatValue();
                finderVideoLayout.getLoading().animate().alpha(fFloatValue).setDuration(300L).setListener(new j8(finderVideoLayout, fFloatValue)).start();
            }
        }
    }
}
