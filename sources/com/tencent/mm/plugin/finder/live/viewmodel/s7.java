package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.MenuItem;
import org.json.JSONException;
import pp2.qa;

/* loaded from: classes3.dex */
public final class s7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110949d;

    public s7(w7 w7Var) {
        this.f110949d = w7Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        w7 w7Var = this.f110949d;
        if (itemId == 1) {
            ((yc2.h0) ((qa) bv4.n0.c(qa.class))).Ra(2);
            w7.O3(w7Var);
        } else {
            if (itemId != 2) {
                return;
            }
            ((yc2.h0) ((qa) bv4.n0.c(qa.class))).Ra(3);
            w7.N3(w7Var, false, false);
        }
    }
}
