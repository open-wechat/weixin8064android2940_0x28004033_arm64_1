package com.tencent.liteapp.ui;

import android.content.res.Resources;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class m0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f27727d;

    public m0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, WeakReference weakReference) {
        this.f27727d = weakReference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = (WxaLiteAppTransparentUI) this.f27727d.get();
        if (wxaLiteAppTransparentUI != null) {
            wxaLiteAppTransparentUI.H = wxaLiteAppTransparentUI.getResources().getConfiguration().orientation == 2;
            rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "onGlobalLayout activityId=%d size=%d,%d", Long.valueOf(wxaLiteAppTransparentUI.f27618z), Integer.valueOf(wxaLiteAppTransparentUI.f27608p.getWidth()), Integer.valueOf(wxaLiteAppTransparentUI.f27608p.getHeight()));
            wxaLiteAppTransparentUI.K6(true, false);
        }
    }
}
