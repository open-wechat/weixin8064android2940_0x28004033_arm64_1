package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class y5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyIndexUI f139050d;

    public y5(LuckyMoneyIndexUI luckyMoneyIndexUI) {
        this.f139050d = luckyMoneyIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 3, 0, 0, 0, 4);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LuckyMoneyIndexUI luckyMoneyIndexUI = this.f139050d;
        linkedList.add(luckyMoneyIndexUI.getString(R.string.glw));
        linkedList2.add(0);
        linkedList.add(luckyMoneyIndexUI.getString(R.string.gly));
        linkedList2.add(1);
        tw4.e1.d(luckyMoneyIndexUI.getContext(), "", linkedList, linkedList2, "", false, new x5(this));
        return true;
    }
}
