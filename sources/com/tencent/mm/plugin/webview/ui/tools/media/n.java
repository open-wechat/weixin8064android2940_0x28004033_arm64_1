package com.tencent.mm.plugin.webview.ui.tools.media;

import android.view.View;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175744d;

    public n(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175744d = mPVideoPlayFullScreenView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProgressBar progressBar;
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175744d;
        ProgressBar progressBar2 = mPVideoPlayFullScreenView.B;
        if ((progressBar2 != null && progressBar2.getVisibility() == 0) && (progressBar = mPVideoPlayFullScreenView.B) != null) {
            progressBar.setVisibility(8);
        }
        if (mPVideoPlayFullScreenView.E) {
            return;
        }
        View view = mPVideoPlayFullScreenView.f175659q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$hideLoading$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$hideLoading$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
