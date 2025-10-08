package com.tencent.mm.ui.conversation;

import android.database.DataSetObserver;

/* loaded from: classes7.dex */
public class m7 extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ q7 f194966a;

    public m7(q7 q7Var) {
        this.f194966a = q7Var;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        q7 q7Var = this.f194966a;
        y7 y7Var = q7Var.f195147p;
        if (y7Var != null) {
            y7Var.c();
        }
        q7Var.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        q7 q7Var = this.f194966a;
        y7 y7Var = q7Var.f195147p;
        if (y7Var != null) {
            y7Var.c();
        }
        q7Var.notifyDataSetInvalidated();
    }
}
