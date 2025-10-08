package com.tencent.mm.ui.tools;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class na implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f197303d;

    /* renamed from: e */
    public final /* synthetic */ pa f197304e;

    public na(pa paVar, com.tencent.mm.storage.i8 i8Var) {
        this.f197304e = paVar;
        this.f197303d = i8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        pa paVar = this.f197304e;
        if (paVar.f197342d.isDestroyed() || paVar.f197342d.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "[download_and_save] receive onMMMenuItemSelected but activity is invalid", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "[download_and_save] menuItem id:%d", Integer.valueOf(menuItem.getItemId()));
        if (menuItem.getItemId() != 2) {
            return;
        }
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(paVar.f197342d, this.f197303d, 4, 2, false);
        ShowVideoUI showVideoUI = paVar.f197342d;
        showVideoUI.R6(showVideoUI.f196973g, showVideoUI);
    }
}
