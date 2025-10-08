package com.tencent.liteapp.ui;

import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class v implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f27756d;

    public v(WxaLiteAppFragment wxaLiteAppFragment, WeakReference weakReference) {
        this.f27756d = weakReference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        WxaLiteAppFragment wxaLiteAppFragment = (WxaLiteAppFragment) this.f27756d.get();
        if (wxaLiteAppFragment != null) {
            int i16 = WxaLiteAppFragment.f27585J;
            wxaLiteAppFragment.S();
        }
    }
}
