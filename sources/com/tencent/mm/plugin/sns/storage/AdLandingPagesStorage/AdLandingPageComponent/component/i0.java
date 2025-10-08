package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class i0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GeolocationPermissions.Callback f155512d;

    /* renamed from: e */
    public final /* synthetic */ String f155513e;

    /* renamed from: f */
    public final /* synthetic */ Activity f155514f;

    public i0(j0 j0Var, GeolocationPermissions.Callback callback, String str, Activity activity) {
        this.f155512d = callback;
        this.f155513e = str;
        this.f155514f = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient$2");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "onGeolocationPermissionsShowPrompt cancel", null);
        try {
            this.f155512d.invoke(this.f155513e, false, false);
            ka.f(this.f155514f);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "GeolocationPermissions.Callback has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient$2");
    }
}
