package com.tencent.mm.ui.conversation;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class wb implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f195277d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.p3 f195278e;

    /* renamed from: f */
    public final /* synthetic */ xb f195279f;

    public wb(xb xbVar, String str, com.tencent.mm.storage.p3 p3Var) {
        this.f195279f = xbVar;
        this.f195277d = str;
        this.f195278e = p3Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            u1.c(this.f195277d, this.f195279f.f195302d, this.f195278e, true, new vb(this), null, false, true);
        }
    }
}
