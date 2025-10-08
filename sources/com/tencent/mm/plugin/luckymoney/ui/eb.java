package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class eb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138212d;

    public eb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138212d = luckyMoneyNewPrepareUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        this.f138212d.f137578o2 = false;
    }
}
