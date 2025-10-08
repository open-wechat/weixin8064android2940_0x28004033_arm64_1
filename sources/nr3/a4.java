package nr3;

import android.content.Context;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class a4 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f313543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f313544b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f313545c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx3.u f313546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f313547e;

    public a4(Button button, String str, Context context, nx3.u uVar, int i16) {
        this.f313543a = button;
        this.f313544b = str;
        this.f313545c = context;
        this.f313546d = uVar;
        this.f313547e = i16;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$3");
        Button button = this.f313543a;
        String str2 = (String) button.getTag(R.id.n1z);
        String strL = x8.K0(str2) ? "" : mx3.t0.l("adId", str2);
        if (!x8.K0(str) && str.equals(strL)) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            d4.d(this.f313545c, this.f313546d, button, str, this.f313547e);
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            button.hashCode();
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$3");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$3");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$3");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$3");
        Button button = this.f313543a;
        button.setTag(R.id.n1z, "");
        com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "onDownloadError, hash = " + button.hashCode() + ", url = " + this.f313544b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$3");
    }
}
