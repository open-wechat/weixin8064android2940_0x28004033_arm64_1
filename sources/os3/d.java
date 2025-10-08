package os3;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GeolocationPermissions.Callback f322129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322130e;

    public d(GeolocationPermissions.Callback callback, String str) {
        this.f322129d = callback;
        this.f322130e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient$onGeolocationPermissionsShowPrompt$2");
        vc5.g.c("SnsAd.WebViewChromeClient", "onGeolocationPermissionsShowPrompt cancel");
        try {
            this.f322129d.invoke(this.f322130e, false, false);
        } catch (Throwable unused) {
            vc5.g.a("SnsAd.WebViewChromeClient", "GeolocationPermissions.Callback has something wrong!");
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient$onGeolocationPermissionsShowPrompt$2");
    }
}
