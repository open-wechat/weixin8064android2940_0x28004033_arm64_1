package nr3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes8.dex */
public class r3 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a */
    public final /* synthetic */ ImageView f313827a;

    /* renamed from: b */
    public final /* synthetic */ boolean f313828b;

    /* renamed from: c */
    public final /* synthetic */ boolean f313829c;

    public r3(ImageView imageView, boolean z16, boolean z17) {
        this.f313827a = imageView;
        this.f313828b = z16;
        this.f313829c = z17;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(h21.b5 b5Var) {
        int i16;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper$1");
        if (b5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdWeAppHelper", "onGetWeAppInfo, info==null", null);
            SnsMethodCalculate.markEndTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper$1");
            return;
        }
        h21.p4 p4VarD0 = b5Var.D0();
        if (p4VarD0 != null) {
            i16 = p4VarD0.f258304q;
            i18 = p4VarD0.f258305r;
            i17 = p4VarD0.f258306s;
            com.tencent.mm.sdk.platformtools.m2.j("AdWeAppHelper", "onGetWeAppInfo, relievedBuyFlag=" + i16 + ", flagshipFlag=" + i18 + ", showFinancialLicenseFlag=" + i17, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdWeAppHelper", "onGetWeAppInfo, wxaAppInfo==null", null);
            i16 = 0;
            i17 = 0;
            i18 = 0;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new q3(this, ud.r.b(i18, 8), ud.r.c(i16, 10), b5Var, ud.r.a(i17, 10)));
        SnsMethodCalculate.markEndTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper$1");
    }
}
