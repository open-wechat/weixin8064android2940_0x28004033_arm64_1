package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.gm3;
import wq4.im3;

/* loaded from: classes10.dex */
public final class k7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138476d;

    public k7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138476d = luckyMoneyNewDetailUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 menu) {
        gm3 gm3Var;
        kotlin.jvm.internal.o.g(menu, "menu");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "add OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_RECORD", null);
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138476d;
        menu.f(0, luckyMoneyNewDetailUI.getString(R.string.gjn));
        AppCompatActivity context = luckyMoneyNewDetailUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int intExtra = ((v9) d05.z.f207384a.a(context).a(v9.class)).getIntent().getIntExtra("key_receive_envelope_widget_status_flag", 0);
        boolean z16 = (intExtra & 32) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[needShowUpRightCornerLiteApp] needShow \uff1a" + z16 + " , statusFlag \uff1a" + intExtra, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "add OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_BASIC_OPTIONAL_URL", null);
            menu.f(1, luckyMoneyNewDetailUI.getString(R.string.nyl));
        }
        ArrayList arrayListO6 = LuckyMoneyNewDetailUI.O6(luckyMoneyNewDetailUI);
        if (arrayListO6 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "ComplaintEntrance is false || mTextInfoList == null || mTextInfoList.size() ==0", null);
            return;
        }
        Iterator it = arrayListO6.iterator();
        int i16 = 2;
        while (it.hasNext()) {
            im3 im3Var = (im3) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(im3Var.f401718d) && (gm3Var = im3Var.f401719e) != null) {
                if (!(gm3Var != null && gm3Var.f400047d == 0)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "add option\uff1a%s, index\uff1a%s", im3Var.f401718d, Integer.valueOf(i16));
                    menu.f(i16, im3Var.f401718d);
                }
            }
            i16++;
        }
    }
}
