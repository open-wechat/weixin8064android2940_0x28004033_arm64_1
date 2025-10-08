package fs3;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f233166e;

    public c(e eVar, String str) {
        this.f233166e = eVar;
        this.f233165d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper$2");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        e eVar = this.f233166e;
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        if (eVar.f233169b == null) {
            ViewStub viewStub = (ViewStub) eVar.f233168a.findViewById(R.id.imh);
            if (viewStub != null) {
                eVar.f233169b = viewStub.inflate();
            }
            View view = eVar.f233169b;
            if (view != null) {
                eVar.f233170c = (TextView) eVar.f233169b.findViewById(R.id.f39401kk);
                eVar.f233169b.setOnClickListener(new b(eVar));
            }
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        if (e.a(eVar) != null) {
            String str = this.f233165d;
            if (TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                TextView textView = eVar.f233170c;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                textView.setVisibility(8);
            } else {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                TextView textView2 = eVar.f233170c;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                textView2.setText(str);
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                TextView textView3 = eVar.f233170c;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                textView3.setVisibility(0);
            }
            View viewA = e.a(eVar);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/AdLandingPageLoadingHelper$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/sns/ad/landingpage/AdLandingPageLoadingHelper$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper$2");
    }
}
