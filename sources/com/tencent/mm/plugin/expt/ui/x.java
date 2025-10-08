package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f94313d;

    public x(z zVar) {
        this.f94313d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f94313d;
        zVar.g();
        m2.j("MicroMsg.ExptReportBanner", "expt report banner show", null);
        zVar.f94317o.setText("expt debug now!!! key=" + ny1.b.aa().f315310d);
        View view = zVar.f94315m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/expt/ui/ExptReportBanner$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/expt/ui/ExptReportBanner$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = zVar.f94316n;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/expt/ui/ExptReportBanner$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/expt/ui/ExptReportBanner$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
