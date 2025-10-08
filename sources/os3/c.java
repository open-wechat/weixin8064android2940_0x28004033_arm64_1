package os3;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public final class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GeolocationPermissions.Callback f322127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322128e;

    public c(GeolocationPermissions.Callback callback, String str) {
        this.f322127d = callback;
        this.f322128e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient$onGeolocationPermissionsShowPrompt$1");
        vc5.g.c("SnsAd.WebViewChromeClient", "onGeolocationPermissionsShowPrompt ok");
        try {
            this.f322127d.invoke(this.f322128e, true, true);
        } catch (Throwable unused) {
            vc5.g.a("SnsAd.WebViewChromeClient", "GeolocationPermissions.Callback has something wrong!");
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient$onGeolocationPermissionsShowPrompt$1");
    }
}
