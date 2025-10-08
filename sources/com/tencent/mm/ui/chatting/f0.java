package com.tencent.mm.ui.chatting;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class f0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.d1 f188516d;

    public f0(AppAttachNewDownloadUI appAttachNewDownloadUI, tw4.d1 d1Var) {
        this.f188516d = d1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        tw4.d1 d1Var = this.f188516d;
        if (d1Var != null) {
            d1Var.a(i16, menuItem.getItemId());
        }
    }
}
