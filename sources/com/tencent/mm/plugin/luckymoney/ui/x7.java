package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import wq4.gd3;

/* loaded from: classes10.dex */
public final class x7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f139008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f139009e;

    public x7(com.tencent.mm.modelbase.f fVar, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f139008d = fVar;
        this.f139009e = luckyMoneyNewDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$getRedpacketFissionEntrance$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = new Object[1];
        com.tencent.mm.modelbase.f fVar = this.f139008d;
        gd3 gd3Var = (gd3) fVar.f66523d;
        objArr[0] = gd3Var != null ? gd3Var.f399832h : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "click fissison entrance\uff1a %s", objArr);
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f139009e;
        i13.h.a(22, luckyMoneyNewDetailUI.P2);
        AppCompatActivity context = luckyMoneyNewDetailUI.getContext();
        gd3 gd3Var2 = (gd3) fVar.f66523d;
        com.tencent.mm.wallet_core.ui.r1.Y(context, gd3Var2 != null ? gd3Var2.f399832h : null, true);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$getRedpacketFissionEntrance$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
