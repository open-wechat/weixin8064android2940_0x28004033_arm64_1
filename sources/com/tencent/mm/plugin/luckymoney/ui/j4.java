package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class j4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.j0 f138424d;

    public j4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, com.tencent.mm.plugin.luckymoney.model.j0 j0Var) {
        this.f138424d = j0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.i iVar = this.f138424d.f200528c;
        if (iVar != null) {
            iVar.e();
        }
    }
}
