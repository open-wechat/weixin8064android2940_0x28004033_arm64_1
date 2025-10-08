package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class h5 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ j5 f148434d;

    public h5(j5 j5Var) {
        this.f148434d = j5Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            j5 j5Var = this.f148434d;
            com.tencent.mm.sdk.platformtools.b0.e(j5Var.f148455d.getText().toString());
            tw4.e1.V(j5Var.f148455d.getContext(), j5Var.f148455d.getContext().getString(R.string.st));
        }
    }
}
