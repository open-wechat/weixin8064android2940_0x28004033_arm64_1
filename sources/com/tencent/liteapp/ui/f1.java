package com.tencent.liteapp.ui;

import android.content.res.Resources;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class f1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f27676d;

    public f1(WxaLiteAppUI wxaLiteAppUI, WeakReference weakReference) {
        this.f27676d = weakReference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        WxaLiteAppUI wxaLiteAppUI = (WxaLiteAppUI) this.f27676d.get();
        if (wxaLiteAppUI != null) {
            wxaLiteAppUI.P = wxaLiteAppUI.getResources().getConfiguration().orientation == 2;
            rc.c.c("WxaLiteApp.WxaLiteAppUI", "onGlobalLayout activityId=%d size=%d,%d", Long.valueOf(wxaLiteAppUI.B), Integer.valueOf(wxaLiteAppUI.f27626r.getWidth()), Integer.valueOf(wxaLiteAppUI.f27626r.getHeight()));
            wxaLiteAppUI.Q6(true, false);
        }
    }
}
