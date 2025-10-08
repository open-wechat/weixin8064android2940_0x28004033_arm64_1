package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class nb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f138602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138603e;

    public nb(com.tencent.mm.modelbase.n1 n1Var, LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138602d = n1Var;
        this.f138603e = luckyMoneyNewPrepareUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        if (com.tencent.mm.plugin.luckymoney.model.u5.N(this.f138602d)) {
            this.f138603e.finish();
        }
    }
}
