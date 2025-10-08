package os3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.f0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e implements bt3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f322131a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f322132b;

    public e(Context context, f0 f0Var) {
        this.f322131a = context;
        this.f322132b = f0Var;
    }

    @Override // bt3.a
    public final void onActivityResult(int i16, int i17, Intent intent) {
        Object obj = this.f322131a;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient$onShowFileChooser$1");
        try {
            ((bt3.b) obj).G3(2003);
            this.f322132b.b((Activity) obj, i16, i17, intent);
        } catch (Throwable th6) {
            vc5.g.a("SnsAd.WebViewChromeClient", "file chooser onActivityResult exception: " + th6.getMessage());
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient$onShowFileChooser$1");
    }
}
