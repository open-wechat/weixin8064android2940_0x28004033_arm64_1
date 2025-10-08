package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class e4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.contact.item.d f138203d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyExclusiveSelectContactUI f138204e;

    public e4(LuckyMoneyExclusiveSelectContactUI luckyMoneyExclusiveSelectContactUI, com.tencent.mm.ui.contact.item.d dVar) {
        this.f138204e = luckyMoneyExclusiveSelectContactUI;
        this.f138203d = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String str = this.f138203d.f193927r;
        int i17 = LuckyMoneyExclusiveSelectContactUI.K;
        this.f138204e.n7(str);
    }
}
