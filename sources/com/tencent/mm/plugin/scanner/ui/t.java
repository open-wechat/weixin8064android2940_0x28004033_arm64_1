package com.tencent.mm.plugin.scanner.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProductFurtherInfoUI f150306d;

    public t(ProductFurtherInfoUI productFurtherInfoUI) {
        this.f150306d = productFurtherInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        ProductFurtherInfoUI productFurtherInfoUI = this.f150306d;
        linkedList.add(productFurtherInfoUI.getString(R.string.iad));
        linkedList2.add(0);
        tw4.e1.d(productFurtherInfoUI.getContext(), "", linkedList, linkedList2, "", false, new s(this));
        return true;
    }
}
