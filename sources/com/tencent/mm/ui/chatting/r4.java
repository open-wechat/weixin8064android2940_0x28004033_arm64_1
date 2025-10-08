package com.tencent.mm.ui.chatting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class r4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ p4 f190088d;

    public r4(p4 p4Var) {
        this.f190088d = p4Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        p4 p4Var = this.f190088d;
        if (itemId == 1) {
            p4Var.f189835a.B();
        } else {
            if (itemId != 2) {
                return;
            }
            p4Var.f189835a.C();
        }
    }
}
