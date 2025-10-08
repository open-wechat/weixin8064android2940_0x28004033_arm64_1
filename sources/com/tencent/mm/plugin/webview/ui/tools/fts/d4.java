package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f174365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174366e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f174367f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f174368g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174369h;

    public d4(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, Bundle bundle, String str, boolean z16, String str2) {
        this.f174369h = fTSWeAppBaseWebViewUI;
        this.f174365d = bundle;
        this.f174366e = str;
        this.f174367f = z16;
        this.f174368g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = this.f174369h;
        if (fTSWeAppBaseWebViewUI.f173806x0 != null) {
            String str = this.f174366e;
            Bundle bundle = this.f174365d;
            if (bundle == null || bundle.getInt("isRefresh") != 1 || bundle.getString("widgetId") == null) {
                fTSWeAppBaseWebViewUI.f173806x0.Y(str, this.f174367f, this.f174368g);
            } else {
                fTSWeAppBaseWebViewUI.f173806x0.e0(bundle.getString("widgetId"), str);
            }
        }
    }
}
