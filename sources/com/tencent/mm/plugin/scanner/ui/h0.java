package com.tencent.mm.plugin.scanner.ui;

import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class h0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150219d;

    public h0(ProductUI productUI) {
        this.f150219d = productUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String string;
        go3.e3 e3Var;
        int i16 = ProductUI.T;
        ProductUI productUI = this.f150219d;
        productUI.getClass();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        linkedList.add(productUI.getString(R.string.lah));
        linkedList2.add(0);
        linkedList.add(productUI.getString(R.string.lag));
        linkedList2.add(1);
        if (productUI.getIntent().getBooleanExtra("key_is_favorite_item", false)) {
            if (productUI.getIntent().getBooleanExtra("key_can_delete_favorite_item", true)) {
                string = productUI.getString(R.string.f46338t0);
                linkedList.add(productUI.getString(R.string.f45815da));
                linkedList2.add(3);
            }
            String str = string;
            e3Var = productUI.f149974r;
            if (e3Var != null && !TextUtils.isEmpty(e3Var.field_exposeurl)) {
                linkedList.add(productUI.getString(R.string.bdb));
                linkedList2.add(4);
            }
            tw4.e1.d(productUI, "", linkedList, linkedList2, str, false, new l0(productUI));
            return true;
        }
        linkedList.add(productUI.getString(R.string.hjg));
        linkedList2.add(2);
        string = "";
        String str2 = string;
        e3Var = productUI.f149974r;
        if (e3Var != null) {
            linkedList.add(productUI.getString(R.string.bdb));
            linkedList2.add(4);
        }
        tw4.e1.d(productUI, "", linkedList, linkedList2, str2, false, new l0(productUI));
        return true;
    }
}
