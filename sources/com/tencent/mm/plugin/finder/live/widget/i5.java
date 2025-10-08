package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class i5 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ j5 f112056d;

    public i5(j5 j5Var) {
        this.f112056d = j5Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        j5 j5Var = this.f112056d;
        j5Var.getClass();
        if (numValueOf != null && numValueOf.intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(j5Var.f112162g, "SHEET_MORE_ACTION_STOP_LINK", null);
            if (j5Var.f112160e.getLiveRole() == 0) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434228v1 = true;
            }
            aj0.c.e(j5Var.f112160e, aj0.b.f3843y3, null, 2, null);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = j5Var.f112170r;
            if (i1Var != null) {
                i1Var.t();
            }
        }
    }
}
