package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class o2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditSignatureUI f151864d;

    public o2(EditSignatureUI editSignatureUI) {
        this.f151864d = editSignatureUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        EditSignatureUI editSignatureUI = this.f151864d;
        String strTrim = editSignatureUI.f150769e.getText().toString().trim();
        String strF = ho.c.f();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strF)) {
            if (strTrim.matches(".*[" + strF + "].*")) {
                tw4.e1.r(editSignatureUI.getContext(), editSignatureUI.getString(R.string.g1m, strF), editSignatureUI.getString(R.string.yv));
                return false;
            }
        }
        com.tencent.mm.plugin.report.service.c1.e(4, 6);
        editSignatureUI.hideVKB();
        com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(editSignatureUI.getContext(), editSignatureUI.getString(R.string.zq), false, 3, null);
        nt0.w1.O(18, strTrim);
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).b(64, new n2(this, r3VarG, strTrim));
        return true;
    }
}
