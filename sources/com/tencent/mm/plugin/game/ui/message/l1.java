package com.tencent.mm.plugin.game.ui.message;

import android.database.DataSetObserver;

/* loaded from: classes9.dex */
public class l1 extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ m1 f133135a;

    public l1(m1 m1Var, k1 k1Var) {
        this.f133135a = m1Var;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        super.onChanged();
        m1 m1Var = this.f133135a;
        m1Var.f133141f = true;
        m1Var.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        super.onInvalidated();
        m1 m1Var = this.f133135a;
        m1Var.f133141f = false;
        m1Var.notifyDataSetChanged();
    }
}
