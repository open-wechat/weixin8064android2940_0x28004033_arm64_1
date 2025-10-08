package qu3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class m1 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f340341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f340342b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1 f340343c;

    public m1(p1 p1Var, WeakReference weakReference, String str) {
        this.f340343c = p1Var;
        this.f340341a = weakReference;
        this.f340342b = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        LivingDescBarLayout livingDescBarLayout;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
        try {
            livingDescBarLayout = (LivingDescBarLayout) this.f340341a.get();
        } catch (Throwable th6) {
            m2.e("SnsAdRollHelper", "onDownloaded, exp = " + th6.toString(), null);
        }
        if (livingDescBarLayout == null) {
            m2.s("SnsAdRollHelper", "realBar released", null);
            SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
            return;
        }
        String str2 = (String) livingDescBarLayout.getTag(R.id.n1z);
        String strL = x8.K0(str2) ? "" : mx3.t0.l("adId_mm", str2);
        if (!x8.K0(str) && str.equals(strL)) {
            p1 p1Var = this.f340343c;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            p1Var.c(str, livingDescBarLayout);
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
        LivingDescBarLayout livingDescBarLayout = (LivingDescBarLayout) this.f340341a.get();
        if (livingDescBarLayout == null) {
            m2.s("SnsAdRollHelper", "realBar released", null);
            SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
            return;
        }
        livingDescBarLayout.setTag(R.id.n1z, "");
        SnsMethodCalculate.markStartTimeMs("setDefaultIconImage", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        ImageView imageView = livingDescBarLayout.f153877d;
        if (imageView != null) {
            imageView.setImageResource(R.raw.ad_living_description_icon);
        }
        SnsMethodCalculate.markEndTimeMs("setDefaultIconImage", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        m2.e("SnsAdRollHelper", "onDownloadError, hash = " + livingDescBarLayout.hashCode() + ", url = " + this.f340342b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$1");
    }
}
