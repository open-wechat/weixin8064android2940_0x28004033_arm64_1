package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class k6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fDynamicCodeUI f148470d;

    public k6(RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI) {
        this.f148470d = remittanceF2fDynamicCodeUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            RemittanceF2fDynamicCodeUI.M6(this.f148470d, 1);
        }
    }
}
