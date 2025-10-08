package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class m1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151799d;

    public m1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151799d = colorfulSelfQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151799d;
        colorfulSelfQRCodeUI.hideVKB();
        colorfulSelfQRCodeUI.finish();
        return true;
    }
}
