package com.tencent.mm.plugin.textstatus.ui;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public final class ze implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusRecentStatusView f164497d;

    public ze(TextStatusRecentStatusView textStatusRecentStatusView) {
        this.f164497d = textStatusRecentStatusView;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f164497d.f163753m = null;
    }
}
