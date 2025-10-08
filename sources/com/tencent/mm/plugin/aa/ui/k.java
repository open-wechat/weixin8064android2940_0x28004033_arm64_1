package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class k implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f68504d;

    public k(l lVar) {
        this.f68504d = lVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "onMMMenuItemSelected %s", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        l lVar = this.f68504d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            lVar.f68516a.setResult(-1);
            lVar.f68516a.finish();
            return;
        }
        AAImagPreviewUI aAImagPreviewUI = lVar.f68516a;
        int i17 = AAImagPreviewUI.f68249t;
        aAImagPreviewUI.getClass();
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(aAImagPreviewUI, new s(aAImagPreviewUI), new t(aAImagPreviewUI));
    }
}
