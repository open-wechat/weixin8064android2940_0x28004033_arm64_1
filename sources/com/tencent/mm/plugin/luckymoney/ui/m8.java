package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch;

/* loaded from: classes7.dex */
public final class m8 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f138564e;

    public m8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, View view) {
        this.f138563d = luckyMoneyNewDetailUI;
        this.f138564e = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138563d;
        String string = luckyMoneyNewDetailUI.getString(R.string.gnk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = luckyMoneyNewDetailUI.Z1;
        if (com.tencent.mm.sdk.platformtools.x8.C0(luckyMoneyEmojiSwitch != null ? Integer.valueOf(luckyMoneyEmojiSwitch.f136492g) : null, 0)) {
            string = luckyMoneyNewDetailUI.getString(R.string.gkp);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else {
            g4Var.a(1, R.string.gm6);
        }
        g4Var.f(2, string);
        if (com.tencent.mm.sdk.platformtools.x8.C0(this.f138564e.getTag(), "nodelete")) {
            return;
        }
        g4Var.d(3, luckyMoneyNewDetailUI.getResources().getColor(R.color.f36193xj), luckyMoneyNewDetailUI.getContext().getString(R.string.gjr));
    }
}
