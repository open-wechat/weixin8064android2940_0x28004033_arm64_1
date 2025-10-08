package com.tencent.liteapp.ui;

import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class r implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f27744d;

    public r(WxaLiteAppBaseView wxaLiteAppBaseView, WeakReference weakReference) {
        this.f27744d = weakReference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) this.f27744d.get();
        if (wxaLiteAppBaseView != null) {
            wxaLiteAppBaseView.e();
        }
    }
}
