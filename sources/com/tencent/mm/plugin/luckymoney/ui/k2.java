package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class k2 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f138467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138468b;

    public k2(LuckyMoneyDetailUI luckyMoneyDetailUI, Dialog dialog) {
        this.f138468b = luckyMoneyDetailUI;
        this.f138467a = dialog;
    }

    @Override // e65.e
    public void a(Object obj) {
        Dialog dialog = this.f138467a;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "fetch detail failed: %s", obj);
        if (obj != null) {
            boolean z16 = obj instanceof String;
            LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138468b;
            co.a.makeText(luckyMoneyDetailUI.getContext(), z16 ? obj.toString() : luckyMoneyDetailUI.getString(R.string.kpu), 1).show();
        }
    }
}
