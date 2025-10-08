package com.tencent.mm.plugin.finder.view;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class mp implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.vf f124653d;

    /* renamed from: e */
    public final /* synthetic */ String f124654e;

    public mp(com.tencent.mm.plugin.finder.live.plugin.vf vfVar, String str) {
        this.f124653d = vfVar;
        this.f124654e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 162) {
            com.tencent.mm.plugin.finder.live.plugin.vf vfVar = this.f124653d;
            qb2.i4 i4Var = vfVar.C;
            String str = this.f124654e;
            String str2 = str == null ? "" : str;
            i4Var.getClass();
            i4Var.f334472f = str2;
            i4Var.f334473g = true;
            qb2.dd ddVarV0 = vfVar.V0();
            if (ddVarV0 != null) {
                ((qb2.e4) ddVarV0).e0(str, true, vfVar.C);
            }
        }
    }
}
