package com.tencent.liteapp.ui;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class u implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppFragment f27753d;

    public u(WxaLiteAppFragment wxaLiteAppFragment) {
        this.f27753d = wxaLiteAppFragment;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        rc.c.c("WxaLiteAp.WxaLiteAppFragment", "content view attach to Window", new Object[0]);
        int i16 = WxaLiteAppFragment.f27585J;
        WxaLiteAppFragment wxaLiteAppFragment = this.f27753d;
        if (wxaLiteAppFragment.f27590s != null) {
            wxaLiteAppFragment.f27590s.getViewTreeObserver().addOnGlobalLayoutListener(new v(wxaLiteAppFragment, new WeakReference(wxaLiteAppFragment)));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
