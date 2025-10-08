package com.tencent.mm.plugin.webview.ui.tools.fts;

import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class i4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMFTSSearchTabWebViewUI f174435d;

    public i4(MMFTSSearchTabWebViewUI mMFTSSearchTabWebViewUI) {
        this.f174435d = mMFTSSearchTabWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        MMFTSSearchTabWebViewUI mMFTSSearchTabWebViewUI = this.f174435d;
        if (mMFTSSearchTabWebViewUI.N9().length() > 0) {
            mMFTSSearchTabWebViewUI.f173760g.setVisibility(0);
            AppCompatActivity activity = mMFTSSearchTabWebViewUI.getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((jk4.i0) d05.z.f207384a.a(activity).a(jk4.i0.class)).Q3(8);
            return;
        }
        mMFTSSearchTabWebViewUI.f173760g.setVisibility(8);
        AppCompatActivity activity2 = mMFTSSearchTabWebViewUI.getContext();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((jk4.i0) d05.z.f207384a.a(activity2).a(jk4.i0.class)).Q3(0);
        AppCompatActivity activity3 = mMFTSSearchTabWebViewUI.getContext();
        kotlin.jvm.internal.o.g(activity3, "activity");
        ((jk4.i0) d05.z.f207384a.a(activity3).a(jk4.i0.class)).L3(System.currentTimeMillis() + "_native", false);
    }
}
