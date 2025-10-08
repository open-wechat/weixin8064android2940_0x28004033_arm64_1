package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.MenuItem;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;
import tw4.t4;

/* loaded from: classes10.dex */
public class x0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ j1 f178094d;

    public x0(j1 j1Var) {
        this.f178094d = j1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            j1 j1Var = this.f178094d;
            vd.f(j1Var.f178018d.getTaskId(), null);
            ui.f(j1Var.f178018d, true);
        }
    }
}
