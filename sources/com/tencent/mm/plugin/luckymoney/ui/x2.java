package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import com.tencent.mm.R;
import wq4.gd3;

/* loaded from: classes10.dex */
public class x2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyDetailUI f139003a;

    public x2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f139003a = luckyMoneyDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "getRedpacketFission resp errType: %s, errCode: %s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f139003a;
        if (luckyMoneyDetailUI.isFinishing() || luckyMoneyDetailUI.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "this activity has finished do not show fissison entrance", null);
        } else if (fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null && ((gd3) fVar).f399828d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "show fissison entrance", null);
            luckyMoneyDetailUI.f137383m2 = true;
            luckyMoneyDetailUI.Y.setVisibility(0);
            i13.h.a(21, luckyMoneyDetailUI.P2);
            luckyMoneyDetailUI.f137389p0.setText(((gd3) fVar2.f66523d).f399829e);
            vu0.a aVarB = vu0.a.b();
            String str = ((gd3) fVar2.f66523d).f399830f;
            ImageView imageView = luckyMoneyDetailUI.Z;
            wu0.f fVar3 = new wu0.f();
            fVar3.f417294o = R.drawable.bgo;
            fVar3.f417282c = true;
            aVarB.h(str, imageView, fVar3.a());
            if (!com.tencent.mm.sdk.platformtools.x8.K0(((gd3) fVar2.f66523d).f399832h)) {
                luckyMoneyDetailUI.Y.setOnClickListener(new w2(this, fVar2));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "do not show fissison entrance", null);
            luckyMoneyDetailUI.f137383m2 = false;
            luckyMoneyDetailUI.Y.setVisibility(8);
        }
        return null;
    }
}
