package vf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import pb0.a3;
import rf4.x1;

/* loaded from: classes10.dex */
public class t extends z1 {

    /* renamed from: d */
    public final /* synthetic */ me4.b f381462d;

    /* renamed from: e */
    public final /* synthetic */ WcPayCashierDialog f381463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(WcPayCashierDialog wcPayCashierDialog, me4.b bVar) {
        super(false);
        this.f381463e = wcPayCashierDialog;
        this.f381462d = bVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Throwable {
        m2.j("MicroMsg.WcPayCashierDialog", "click bank favor btn", null);
        WcPayCashierDialog wcPayCashierDialog = this.f381463e;
        wcPayCashierDialog.S = false;
        x1 x1VarMa = ((a3) bv4.n0.c(a3.class)).Ma();
        me4.b bVar = this.f381462d;
        wcPayCashierDialog.P = x1VarMa.e(bVar.f304476d.f304601f);
        FavorPayInfo favorPayInfoG = com.tencent.mm.plugin.wallet_core.ui.h0.INSTANCE.a(wcPayCashierDialog.M).g(bVar.f304478f);
        m2.j("MicroMsg.WcPayCashierDialog", "set favor info: %s", favorPayInfoG.f169635d);
        if (favorPayInfoG.f169635d.equals("0")) {
            wcPayCashierDialog.p();
        } else {
            wcPayCashierDialog.N = favorPayInfoG;
        }
        wcPayCashierDialog.s();
        wcPayCashierDialog.w();
        wcPayCashierDialog.v();
        wcPayCashierDialog.x();
        wcPayCashierDialog.y(8);
    }
}
