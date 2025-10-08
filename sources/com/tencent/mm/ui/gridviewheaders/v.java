package com.tencent.mm.ui.gridviewheaders;

import android.database.DataSetObserver;

/* loaded from: classes10.dex */
public final class v extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ x f195608a;

    public v(x xVar, u uVar) {
        this.f195608a = xVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        x xVar = this.f195608a;
        xVar.f195612e = xVar.a(xVar.f195611d);
        xVar.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        x xVar = this.f195608a;
        xVar.f195612e = xVar.a(xVar.f195611d);
        xVar.notifyDataSetInvalidated();
    }
}
