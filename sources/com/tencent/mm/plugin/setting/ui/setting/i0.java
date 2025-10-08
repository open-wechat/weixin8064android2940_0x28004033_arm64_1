package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class i0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151651d;

    public i0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151651d = colorfulChatroomQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI = this.f151651d;
        colorfulChatroomQRCodeUI.hideVKB();
        colorfulChatroomQRCodeUI.finish();
        return true;
    }
}
