package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f174414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f174416f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f174417g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174418h;

    public h1(FTSBaseWebViewUI fTSBaseWebViewUI, Bundle bundle, String str, boolean z16, String str2) {
        this.f174418h = fTSBaseWebViewUI;
        this.f174414d = bundle;
        this.f174415e = str;
        this.f174416f = z16;
        this.f174417g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSBaseWebViewUI fTSBaseWebViewUI = this.f174418h;
        if (fTSBaseWebViewUI.f173806x0 != null) {
            String str = this.f174415e;
            Bundle bundle = this.f174414d;
            if (bundle == null || bundle.getInt("isRefresh") != 1 || bundle.getString("widgetId") == null) {
                fTSBaseWebViewUI.f173806x0.Y(str, this.f174416f, this.f174417g);
            } else {
                fTSBaseWebViewUI.f173806x0.e0(bundle.getString("widgetId"), str);
            }
        }
    }
}
