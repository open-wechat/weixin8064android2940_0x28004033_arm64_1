package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f174462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFTSSearchTabWebViewUI f174463e;

    public k4(MMFTSSearchTabWebViewUI mMFTSSearchTabWebViewUI, Bundle bundle) {
        this.f174463e = mMFTSSearchTabWebViewUI;
        this.f174462d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        Bundle bundle = this.f174462d;
        bundle.putString("fts_key_data", "configNavBar");
        this.f174463e.E7(154, bundle);
    }
}
