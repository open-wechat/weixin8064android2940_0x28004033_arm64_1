package xk3;

import android.view.View;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.au6;
import wq4.cu6;

/* loaded from: classes4.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ cu6 f424526d;

    /* renamed from: e */
    public final /* synthetic */ BankRemitMoneyInputUI f424527e;

    public u0(BankRemitMoneyInputUI bankRemitMoneyInputUI, cu6 cu6Var) {
        this.f424527e = bankRemitMoneyInputUI;
        this.f424526d = cu6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitMoneyInputUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cu6 cu6Var = this.f424526d;
        m2.j("MicroMsg.BankRemitMoneyInputUI", " click option item : %s ,type:%s", cu6Var.f396781d, Integer.valueOf(cu6Var.f396782e.f395113d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28871, 3, 2);
        au6 au6Var = cu6Var.f396782e;
        int i16 = au6Var.f395113d;
        if (i16 == 1) {
            m2.j("MicroMsg.BankRemitMoneyInputUI", " textInfo.jumpInfo.url \uff1a%s", au6Var.f395114e);
            com.tencent.mm.wallet_core.ui.r1.Y(this.f424527e.getContext(), cu6Var.f396782e.f395114e, false);
        } else if (i16 == 2) {
            m2.j("MicroMsg.BankRemitMoneyInputUI", " textInfo.jumpInfo.username \uff1a%s", au6Var.f395115f);
            au6 au6Var2 = cu6Var.f396782e;
            com.tencent.mm.wallet_core.ui.r1.d0(au6Var2.f395115f, au6Var2.f395116g, 0, 1000);
        } else if (i16 != 3) {
            m2.e("MicroMsg.BankRemitMoneyInputUI", "unknow text info type", null);
        } else {
            m2.e("MicroMsg.BankRemitMoneyInputUI", " text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitMoneyInputUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
