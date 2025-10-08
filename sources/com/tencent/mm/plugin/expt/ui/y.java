package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f94314d;

    public y(z zVar) {
        this.f94314d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.ExptReportBanner", "expt report banner close", null);
        z zVar = this.f94314d;
        if (zVar.f438414i) {
            View view = zVar.f94315m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/expt/ui/ExptReportBanner$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/expt/ui/ExptReportBanner$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = zVar.f94316n;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/expt/ui/ExptReportBanner$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/expt/ui/ExptReportBanner$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
