package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class be implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ze f100520d;

    public be(ze zeVar) {
        this.f100520d = zeVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        ze zeVar = this.f100520d;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            ze.E3(zeVar, true);
            ze.D3(zeVar);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            ze.F3(zeVar, true);
            ze.D3(zeVar);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            ze.E3(zeVar, false);
            ze.D3(zeVar);
        } else if (numValueOf == null || numValueOf.intValue() != 3) {
            ze.D3(zeVar);
        } else {
            ze.F3(zeVar, false);
            ze.D3(zeVar);
        }
    }
}
