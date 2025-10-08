package com.tencent.mm.ui.conversation;

import android.database.DataSetObserver;

/* loaded from: classes10.dex */
public class r7 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y7 f195184a;

    public r7(y7 y7Var) {
        this.f195184a = y7Var;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        y7 y7Var = this.f195184a;
        y7.a(y7Var, -1);
        y7Var.c();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        y7 y7Var = this.f195184a;
        y7.b(y7Var, -1);
        y7Var.c();
    }
}
