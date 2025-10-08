package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class h0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GeolocationPermissions.Callback f155491d;

    /* renamed from: e */
    public final /* synthetic */ String f155492e;

    /* renamed from: f */
    public final /* synthetic */ Activity f155493f;

    public h0(j0 j0Var, GeolocationPermissions.Callback callback, String str, Activity activity) {
        this.f155491d = callback;
        this.f155492e = str;
        this.f155493f = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient$1");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "onGeolocationPermissionsShowPrompt ok", null);
        try {
            this.f155491d.invoke(this.f155492e, true, true);
            ka.f(this.f155493f);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "GeolocationPermissions.Callback has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient$1");
    }
}
