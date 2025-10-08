package lm4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes10.dex */
public class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298779d;

    public j(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298779d = walletWXCreditChangeAmountUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298779d;
        if ((walletWXCreditChangeAmountUI.f178310g == null || walletWXCreditChangeAmountUI.f178311h == null || (walletWXCreditChangeAmountUI.f178321u.getVisibility() == 0 && x8.K0(walletWXCreditChangeAmountUI.f178321u.getText().toString())) || ((walletWXCreditChangeAmountUI.f178322v.getVisibility() == 0 && x8.K0(walletWXCreditChangeAmountUI.f178322v.getText().toString())) || ((walletWXCreditChangeAmountUI.f178319s.getVisibility() == 0 && x8.K0(walletWXCreditChangeAmountUI.f178319s.getText().toString())) || ((walletWXCreditChangeAmountUI.f178323w.getVisibility() == 0 && x8.K0(walletWXCreditChangeAmountUI.f178323w.getText().toString())) || ((walletWXCreditChangeAmountUI.f178324x.getVisibility() == 0 && x8.K0(walletWXCreditChangeAmountUI.f178324x.getText().toString())) || (walletWXCreditChangeAmountUI.f178320t.getVisibility() == 0 && x8.K0(walletWXCreditChangeAmountUI.f178320t.getText().toString()))))))) ? false : true) {
            km4.l lVar = walletWXCreditChangeAmountUI.f178310g;
            if (lVar.f291560h == null) {
                lVar.f291555c = walletWXCreditChangeAmountUI.f178321u.getText().toString();
            } else if (walletWXCreditChangeAmountUI.f178322v.getVisibility() == 0) {
                walletWXCreditChangeAmountUI.f178310g.f291560h.f291555c = walletWXCreditChangeAmountUI.f178322v.getText().toString();
            }
            km4.l lVar2 = walletWXCreditChangeAmountUI.f178311h;
            if (lVar2.f291560h == null) {
                lVar2.f291555c = walletWXCreditChangeAmountUI.f178323w.getText().toString();
            } else if (walletWXCreditChangeAmountUI.f178324x.getVisibility() == 0) {
                walletWXCreditChangeAmountUI.f178311h.f291560h.f291555c = walletWXCreditChangeAmountUI.f178324x.getText().toString();
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(walletWXCreditChangeAmountUI.f178310g);
            arrayList2.add(walletWXCreditChangeAmountUI.f178311h);
            walletWXCreditChangeAmountUI.doSceneForceProgress(new km4.c(arrayList2, walletWXCreditChangeAmountUI.getInput().getString("kreq_token"), walletWXCreditChangeAmountUI.getInput().getString("key_bank_type")));
        } else {
            u7.makeText(walletWXCreditChangeAmountUI.getContext(), R.string.l2x, 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
