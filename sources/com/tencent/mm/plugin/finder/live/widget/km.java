package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class km implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zm f112345d;

    public km(zm zmVar) {
        this.f112345d = zmVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            zm zmVar = this.f112345d;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = zmVar.M1;
            if (i1Var != null) {
                i1Var.t();
            }
            zmVar.U(2);
        }
    }
}
