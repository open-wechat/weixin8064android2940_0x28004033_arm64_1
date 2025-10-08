package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;

/* loaded from: classes7.dex */
public class vo implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ Intent f138931a;

    /* renamed from: b */
    public final /* synthetic */ SelectLuckyMoneyContactUI f138932b;

    public vo(SelectLuckyMoneyContactUI selectLuckyMoneyContactUI, Intent intent) {
        this.f138932b = selectLuckyMoneyContactUI;
        this.f138931a = intent;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            Intent intent = this.f138931a;
            SelectLuckyMoneyContactUI selectLuckyMoneyContactUI = this.f138932b;
            selectLuckyMoneyContactUI.setResult(-1, intent);
            selectLuckyMoneyContactUI.finish();
        }
    }
}
