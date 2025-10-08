package fs3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f233167d;

    public d(e eVar) {
        this.f233167d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper$3");
        e eVar = this.f233167d;
        if (e.a(eVar) != null) {
            View viewA = e.a(eVar);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/AdLandingPageLoadingHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/sns/ad/landingpage/AdLandingPageLoadingHelper$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper$3");
    }
}
