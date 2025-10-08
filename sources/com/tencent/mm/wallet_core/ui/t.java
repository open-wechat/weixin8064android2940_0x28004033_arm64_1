package com.tencent.mm.wallet_core.ui;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class t implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ w f200875d;

    public t(w wVar) {
        this.f200875d = wVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f200875d.f200888a.getWindow().clearFlags(1024);
    }
}
