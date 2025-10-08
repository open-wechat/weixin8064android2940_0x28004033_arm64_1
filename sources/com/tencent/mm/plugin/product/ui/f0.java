package com.tencent.mm.plugin.product.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.u7;
import wq4.d85;

/* loaded from: classes8.dex */
public class f0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductReceiptUI f144483d;

    public f0(MallProductReceiptUI mallProductReceiptUI) {
        this.f144483d = mallProductReceiptUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MallProductReceiptUI mallProductReceiptUI = this.f144483d;
        String string = mallProductReceiptUI.f144402h.getText().toString();
        if (x8.K0(string)) {
            u7.makeText(mallProductReceiptUI, R.string.grs, 0).show();
        } else {
            nf3.j jVar = mallProductReceiptUI.f144401g;
            jVar.getClass();
            d85 d85Var = new d85();
            jVar.f310907j = d85Var;
            d85Var.f397220d = !x8.K0(string) ? 1 : 0;
            jVar.f310907j.f397221e = string;
            mallProductReceiptUI.finish();
        }
        return true;
    }
}
