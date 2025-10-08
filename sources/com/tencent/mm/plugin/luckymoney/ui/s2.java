package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.gm3;
import wq4.im3;

/* loaded from: classes10.dex */
public class s2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f138784d;

    public s2(u2 u2Var) {
        this.f138784d = u2Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        gm3 gm3Var;
        com.tencent.mm.plugin.luckymoney.model.d6 d6VarA;
        ArrayList arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "add OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_RECORD", null);
        u2 u2Var = this.f138784d;
        g4Var.f(0, u2Var.f138862d.getString(R.string.gjn));
        LuckyMoneyDetailUI luckyMoneyDetailUI = u2Var.f138862d;
        AppCompatActivity activity = luckyMoneyDetailUI.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        int intExtra = ((a4) d05.z.f207384a.a(activity).a(a4.class)).getIntent().getIntExtra("key_receive_envelope_widget_status_flag", 0);
        boolean z16 = (intExtra & 32) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[needShowUpRightCornerLiteApp] needShow \uff1a" + z16 + " , statusFlag \uff1a" + intExtra, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "add OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_BASIC_OPTIONAL_URL", null);
            g4Var.f(1, luckyMoneyDetailUI.getString(R.string.nyl));
        }
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = luckyMoneyDetailUI.O2;
        ArrayList arrayList2 = (z0Var == null || (d6VarA = com.tencent.mm.plugin.luckymoney.model.d6.a(z0Var.T)) == null || (arrayList = d6VarA.f136574c) == null || arrayList.size() <= 0) ? null : d6VarA.f136574c;
        if (arrayList2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "ComplaintEntrance is false || mTextInfoList == null || mTextInfoList.size() ==0", null);
            return;
        }
        Iterator it = arrayList2.iterator();
        int i16 = 2;
        while (it.hasNext()) {
            im3 im3Var = (im3) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(im3Var.f401718d) && (gm3Var = im3Var.f401719e) != null && gm3Var.f400047d != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "add option\uff1a%s, index\uff1a%s", im3Var.f401718d, Integer.valueOf(i16));
                g4Var.f(i16, im3Var.f401718d);
            }
            i16++;
        }
    }
}
