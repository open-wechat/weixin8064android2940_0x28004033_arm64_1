package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.view.MenuItem;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f148514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148515e;

    public m5(RemittanceDetailUI remittanceDetailUI, ArrayList arrayList) {
        this.f148515e = remittanceDetailUI;
        this.f148514d = arrayList;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f148515e, 1, false);
        i1Var.f198461i = new k5(this);
        i1Var.f198469q = new l5(this);
        i1Var.u();
        return true;
    }
}
