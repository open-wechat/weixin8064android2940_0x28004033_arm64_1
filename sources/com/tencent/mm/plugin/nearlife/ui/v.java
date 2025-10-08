package com.tencent.mm.plugin.nearlife.ui;

import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import java.util.LinkedList;
import nt0.n8;
import tw4.e1;
import wq4.oh5;

/* loaded from: classes10.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearLifeCreatePoiUI f143524d;

    public v(NearLifeCreatePoiUI nearLifeCreatePoiUI) {
        this.f143524d = nearLifeCreatePoiUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        g0 g0Var = g0.INSTANCE;
        NearLifeCreatePoiUI nearLifeCreatePoiUI = this.f143524d;
        g0Var.c(11138, "2", "0", nearLifeCreatePoiUI.f143452s);
        nearLifeCreatePoiUI.f143450q = e1.P(nearLifeCreatePoiUI.getContext(), nearLifeCreatePoiUI.getString(R.string.h9k), nearLifeCreatePoiUI.getString(R.string.h9l), true, true, new u(this));
        nearLifeCreatePoiUI.f143442f = nearLifeCreatePoiUI.f143446m.getText().toString();
        nearLifeCreatePoiUI.f143443g = nearLifeCreatePoiUI.f143448o.getText().toString();
        nearLifeCreatePoiUI.f143445i = nearLifeCreatePoiUI.f143447n.getText().toString();
        String string = ((EditText) nearLifeCreatePoiUI.findViewById(R.id.di1)).getText().toString();
        String string2 = ((TextView) nearLifeCreatePoiUI.findViewById(R.id.op1)).getText().toString();
        LinkedList linkedList = new LinkedList();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = string2;
        oh5Var.f406578e = true;
        linkedList.add(oh5Var);
        nearLifeCreatePoiUI.f143451r = new vb3.j(nearLifeCreatePoiUI.f143442f, nearLifeCreatePoiUI.f143443g, nearLifeCreatePoiUI.f143445i, nearLifeCreatePoiUI.f143441e, linkedList.size(), linkedList, string, null);
        n8.e().g(nearLifeCreatePoiUI.f143451r);
        return true;
    }
}
