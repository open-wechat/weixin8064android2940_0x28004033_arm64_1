package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69646d;

    public k0(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69646d = baseLoginVoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = BaseLoginVoiceUI.L;
        this.f69646d.P6();
        return true;
    }
}
