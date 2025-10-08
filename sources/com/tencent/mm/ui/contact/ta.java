package com.tencent.mm.ui.contact;

import android.view.MenuItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ta implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectLabelContactUI f194247d;

    public ta(SelectLabelContactUI selectLabelContactUI) {
        this.f194247d = selectLabelContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectLabelContactUI selectLabelContactUI = this.f194247d;
        ArrayList arrayList = new ArrayList(selectLabelContactUI.G);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectLabelContactUI", "SelectUser: %s", arrayList.toString());
        selectLabelContactUI.n7(com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ","));
        return true;
    }
}
