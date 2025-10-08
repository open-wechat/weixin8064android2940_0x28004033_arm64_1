package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class e0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69493d;

    public e0(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69493d = baseLoginVoiceUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        BaseLoginVoiceUI.K6(this.f69493d, menuItem.getItemId());
    }
}
