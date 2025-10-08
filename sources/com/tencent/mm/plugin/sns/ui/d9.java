package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class d9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightVideoFullScreenView f158364d;

    public d9(SightVideoFullScreenView sightVideoFullScreenView) {
        this.f158364d = sightVideoFullScreenView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$9");
        View viewE = SightVideoFullScreenView.e(this.f158364d);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewE, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$9", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewE.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewE, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$9", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$9");
    }
}
