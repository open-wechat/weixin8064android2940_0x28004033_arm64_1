package xm2;

import android.animation.AnimatorSet;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class u7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425224d;

    public u7(FinderVideoLayout finderVideoLayout) {
        this.f425224d = finderVideoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l onCustomLoadingStatusChange;
        FinderVideoLayout finderVideoLayout = this.f425224d;
        FinderLongVideoPlayerSeekBar longVideoSeekBar = finderVideoLayout.getLongVideoSeekBar();
        if (longVideoSeekBar != null && (onCustomLoadingStatusChange = longVideoSeekBar.getOnCustomLoadingStatusChange()) != null) {
            onCustomLoadingStatusChange.invoke(Boolean.FALSE);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderVideoLayout.getFTPPTag(), "[dismissLoading] " + finderVideoLayout.d0(), null);
        FinderFeedNewSeekBarLayout newSeekBarLayout = finderVideoLayout.getNewSeekBarLayout();
        if (newSeekBarLayout != null) {
            AnimatorSet animatorSet = newSeekBarLayout.B;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            newSeekBarLayout.B = null;
            View loadingView = newSeekBarLayout.getLoadingView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout", "dismissLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loadingView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loadingView, "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout", "dismissLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        finderVideoLayout.getLoading().animate().cancel();
        if (finderVideoLayout.getLoading().getVisibility() != 8) {
            View loading = finderVideoLayout.getLoading();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(loading, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout$dismissLoading$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loading.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(loading, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$dismissLoading$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
