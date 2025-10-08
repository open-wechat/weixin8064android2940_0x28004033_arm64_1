package xk3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class m1 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitSelectPayeeUI f424493d;

    public m1(BankRemitSelectPayeeUI bankRemitSelectPayeeUI) {
        this.f424493d = bankRemitSelectPayeeUI;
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
        ie0.a.b("com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitSelectPayeeUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        TransferRecordParcel transferRecordParcel = (TransferRecordParcel) adapterView.getAdapter().getItem(i16);
        if (transferRecordParcel != null) {
            BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424493d;
            bankRemitSelectPayeeUI.f147239q.putExtra("key_bank_card_seqno", transferRecordParcel.f147164d);
            bankRemitSelectPayeeUI.setResult(-1, bankRemitSelectPayeeUI.f147239q);
            bankRemitSelectPayeeUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitSelectPayeeUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
