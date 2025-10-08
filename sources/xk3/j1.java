package xk3;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectBankUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.sc;

/* loaded from: classes4.dex */
public class j1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BankRemitSelectBankUI f424484d;

    public j1(BankRemitSelectBankUI bankRemitSelectBankUI) {
        this.f424484d = bankRemitSelectBankUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitSelectBankUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        sc scVar = (sc) ((vw4.n) adapterView.getAdapter().getItem(i16)).f387048b;
        if (scVar != null) {
            BankcardElemParcel bankcardElemParcel = new BankcardElemParcel(scVar);
            Intent intent = new Intent();
            intent.putExtra("key_bank_card_elem_parcel", bankcardElemParcel);
            BankRemitSelectBankUI bankRemitSelectBankUI = this.f424484d;
            bankRemitSelectBankUI.setResult(-1, intent);
            bankRemitSelectBankUI.finish();
        } else {
            m2.s("MicroMsg.BankRemitSelectBankUI", "bankcardelem is null, : %s", Integer.valueOf(i16));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitSelectBankUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
