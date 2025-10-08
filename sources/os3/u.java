package os3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import yb0.r2;

/* loaded from: classes6.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f322166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322167e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f322168f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f322169g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f322170h;

    public u(r2 r2Var, String str, String str2, Bundle bundle, boolean z16) {
        this.f322166d = r2Var;
        this.f322167e = str;
        this.f322168f = str2;
        this.f322169g = bundle;
        this.f322170h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback$onHandleEnd$1");
        try {
            r2 r2Var = this.f322166d;
            if (r2Var != null) {
                ((gj4.m) r2Var).M(this.f322167e, this.f322168f, gj4.a.a(this.f322169g), this.f322170h);
            }
        } catch (Throwable unused) {
            m2.e("SnsAd.WebViewStubCallback", "In jsapi onHandleEnd method, it happens something unwanted!", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback$onHandleEnd$1");
    }
}
