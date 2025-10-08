package com.tencent.mm.plugin.webview.ui.tools.media;

import android.view.View;
import android.widget.ProgressBar;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f175708d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175709e;

    public e0(boolean z16, MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175708d = z16;
        this.f175709e = mPVideoPlayFullScreenView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f175708d;
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175709e;
        if (z16) {
            View view = mPVideoPlayFullScreenView.f175659q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$updatePlayBtn$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$updatePlayBtn$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ProgressBar progressBar = mPVideoPlayFullScreenView.B;
            if (!(progressBar != null && progressBar.getVisibility() == 0)) {
                View view2 = mPVideoPlayFullScreenView.f175659q;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$updatePlayBtn$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$updatePlayBtn$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = mPVideoPlayFullScreenView.f175669z;
        if (redesignVideoPlayerSeekBar != null) {
            redesignVideoPlayerSeekBar.setIsPlay(mPVideoPlayFullScreenView.E);
        }
    }
}
