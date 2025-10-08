package nr3;

import android.content.Context;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class z3 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ Button f313950a;

    /* renamed from: b */
    public final /* synthetic */ String f313951b;

    /* renamed from: c */
    public final /* synthetic */ Context f313952c;

    /* renamed from: d */
    public final /* synthetic */ nx3.u f313953d;

    public z3(Button button, String str, Context context, nx3.u uVar) {
        this.f313950a = button;
        this.f313951b = str;
        this.f313952c = context;
        this.f313953d = uVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        Button button = this.f313950a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$2");
        try {
            String str2 = (String) button.getTag(R.id.n1z);
            String strL = x8.K0(str2) ? "" : mx3.t0.l("adId", str2);
            if (!x8.K0(str) && str.equals(strL)) {
                Context context = this.f313952c;
                nx3.u uVar = this.f313953d;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
                d4.c(context, uVar, button, str);
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
                button.hashCode();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$2");
        Button button = this.f313950a;
        button.setTag(R.id.n1z, "");
        com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "onDownloadError, hash = " + button.hashCode() + ", url = " + this.f313951b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$2");
    }
}
