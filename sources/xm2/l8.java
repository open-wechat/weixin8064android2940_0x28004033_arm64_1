package xm2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class l8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425043d;

    public l8(FinderVideoLayout finderVideoLayout) {
        this.f425043d = finderVideoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoLayout finderVideoLayout = this.f425043d;
        finderVideoLayout.getRetryBtn().animate().cancel();
        View retryBtn = finderVideoLayout.getRetryBtn();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(retryBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showRetryBtn$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        retryBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(retryBtn, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$showRetryBtn$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n9 seekBarLayout = finderVideoLayout.getSeekBarLayout();
        if (seekBarLayout != null) {
            seekBarLayout.setVisibility(8);
        }
        finderVideoLayout.x();
    }
}
