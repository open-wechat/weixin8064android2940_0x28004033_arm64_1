package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSightTopCountdownCoverView f140623d;

    public t0(MMSightTopCountdownCoverView mMSightTopCountdownCoverView) {
        this.f140623d = mMSightTopCountdownCoverView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSightTopCountdownCoverView mMSightTopCountdownCoverView = this.f140623d;
        View view = mMSightTopCountdownCoverView.f140415e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/MMSightTopCountdownCoverView", "switchToAlmostEndState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/MMSightTopCountdownCoverView", "switchToAlmostEndState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mMSightTopCountdownCoverView.f140418h.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mMSightTopCountdownCoverView.f140417g.getLayoutParams();
        layoutParams.removeRule(13);
        layoutParams.addRule(14);
        layoutParams.addRule(2, mMSightTopCountdownCoverView.f140415e.getId());
        mMSightTopCountdownCoverView.requestLayout();
        mMSightTopCountdownCoverView.invalidate();
    }
}
