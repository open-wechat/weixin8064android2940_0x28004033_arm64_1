package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class mo extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyWishFooter f138588d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(LuckyMoneyWishFooter luckyMoneyWishFooter) {
        super(false);
        this.f138588d = luckyMoneyWishFooter;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        StringBuilder sb6 = new StringBuilder("state onClick");
        LuckyMoneyWishFooter luckyMoneyWishFooter = this.f138588d;
        sb6.append(luckyMoneyWishFooter.f138029s);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", sb6.toString(), null);
        if (luckyMoneyWishFooter.f138029s == 0) {
            luckyMoneyWishFooter.setModeClick(true);
            luckyMoneyWishFooter.f138025o.setImageResource(R.raw.icons_outlined_emoji);
            luckyMoneyWishFooter.f138029s = 1;
            luckyMoneyWishFooter.f138031u = false;
        } else {
            luckyMoneyWishFooter.setModeClick(false);
            luckyMoneyWishFooter.f138031u = false;
            luckyMoneyWishFooter.f138025o.setImageResource(R.raw.icons_outlined_emoji);
            luckyMoneyWishFooter.f138029s = 0;
        }
        luckyMoneyWishFooter.j();
    }
}
