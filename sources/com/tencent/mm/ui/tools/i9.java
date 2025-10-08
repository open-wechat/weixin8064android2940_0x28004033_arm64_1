package com.tencent.mm.ui.tools;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class i9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197169d;

    public i9(ShowImageUI showImageUI) {
        this.f197169d = showImageUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ShowImageUI showImageUI = this.f197169d;
        if (showImageUI.isDestroyed() || showImageUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShowImageUI", "[show_image_ui][download_and_save] receive onMMMenuItemSelected but activity is invalid", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShowImageUI", "[show_image_ui][download_and_save] menuItem id:%d", Integer.valueOf(menuItem.getItemId()));
        if (menuItem.getItemId() != 2) {
            return;
        }
        showImageUI.O6(showImageUI.f196951n);
        v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
        ShowImageUI showImageUI2 = this.f197169d;
        ((u40.s) vVar).Ra(showImageUI2, showImageUI2.f196951n, 4, 2, false);
    }
}
