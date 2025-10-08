package cr3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f205580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f205582f;

    public g(k kVar, String str, View view) {
        this.f205580d = kVar;
        this.f205581e = str;
        this.f205582f = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$refreshUI$1$1");
        k kVar = this.f205580d;
        if (kVar.d() != null) {
            View viewD = kVar.d();
            Object tag = viewD != null ? viewD.getTag(R.id.nug) : null;
            StringBuilder sb6 = new StringBuilder("resetComplianceViewUI, snsId is ");
            String str = this.f205581e;
            sb6.append(str);
            sb6.append(", tagSnsId is ");
            sb6.append(tag);
            m2.j("AdDownloadHelper", sb6.toString(), null);
            if ((tag instanceof String) && !x8.N0(str, tag) && ((String) tag).equals(str)) {
                SnsMethodCalculate.markStartTimeMs("access$resetCardAdBottomLabel", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                kVar.getClass();
                SnsMethodCalculate.markStartTimeMs("resetCardAdBottomLabel", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                View view = this.f205582f;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper", "resetCardAdBottomLabel", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper", "resetCardAdBottomLabel", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                kVar.j();
                SnsMethodCalculate.markEndTimeMs("resetCardAdBottomLabel", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                SnsMethodCalculate.markEndTimeMs("access$resetCardAdBottomLabel", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$refreshUI$1$1");
    }
}
