package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.gd3;

/* loaded from: classes10.dex */
public final class y7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f139052a;

    public y7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f139052a = luckyMoneyNewDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        LinearLayout linearLayout;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "getRedpacketFission resp errType: %s, errCode: %s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f139052a;
        if (luckyMoneyNewDetailUI.isFinishing() || luckyMoneyNewDetailUI.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "this activity has finished do not show fissison entrance", null);
        } else if (fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null && ((gd3) fVar).f399828d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "show fissison entrance", null);
            luckyMoneyNewDetailUI.f137507m2 = true;
            LinearLayout linearLayout2 = luckyMoneyNewDetailUI.Y;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            i13.h.a(21, luckyMoneyNewDetailUI.P2);
            TextView textView = luckyMoneyNewDetailUI.f137513p0;
            if (textView != null) {
                gd3 gd3Var = (gd3) fVar2.f66523d;
                textView.setText(gd3Var != null ? gd3Var.f399829e : null);
            }
            vu0.a aVarB = vu0.a.b();
            gd3 gd3Var2 = (gd3) fVar2.f66523d;
            String str = gd3Var2 != null ? gd3Var2.f399830f : null;
            ImageView imageView = luckyMoneyNewDetailUI.Z;
            wu0.f fVar3 = new wu0.f();
            fVar3.f417294o = R.drawable.bgo;
            fVar3.f417282c = true;
            aVarB.h(str, imageView, fVar3.a());
            gd3 gd3Var3 = (gd3) fVar2.f66523d;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(gd3Var3 != null ? gd3Var3.f399832h : null) && (linearLayout = luckyMoneyNewDetailUI.Y) != null) {
                linearLayout.setOnClickListener(new x7(fVar2, luckyMoneyNewDetailUI));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "do not show fissison entrance", null);
            luckyMoneyNewDetailUI.f137507m2 = false;
            LinearLayout linearLayout3 = luckyMoneyNewDetailUI.Y;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
        }
        return null;
    }
}
