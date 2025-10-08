package com.tencent.mm.plugin.ipcall.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes10.dex */
public class u1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallDynamicTextView f134543d;

    public u1(IPCallDynamicTextView iPCallDynamicTextView) {
        this.f134543d = iPCallDynamicTextView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        IPCallDynamicTextView iPCallDynamicTextView = this.f134543d;
        if (iPCallDynamicTextView.f134141f != iPCallDynamicTextView.f134142g) {
            iPCallDynamicTextView.f134148p.sendEmptyMessage(1);
        }
    }
}
