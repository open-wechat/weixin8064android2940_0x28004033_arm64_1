package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class ib implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174792d;

    public ib(WebViewUI webViewUI) {
        this.f174792d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f174792d;
        View viewFindViewById = webViewUI.findViewById(R.id.f39224fr);
        if (viewFindViewById != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById, "split_view_icon");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById, 40, 26430);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(viewFindViewById, "split_view_scene_info", webViewUI.l7());
        }
    }
}
