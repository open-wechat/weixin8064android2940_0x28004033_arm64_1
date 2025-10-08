package xk3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class s implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424515d;

    public s(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424515d = bankRemitBankcardInputUI;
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
        ie0.a.b("com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI$27", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        m2.j("MicroMsg.BankRemitBankcardInputUI", "name_remind_list click: %d", Integer.valueOf(i16));
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424515d;
        bankRemitBankcardInputUI.I = false;
        bankRemitBankcardInputUI.H = (TransferRecordParcel) adapterView.getAdapter().getItem(i16);
        bankRemitBankcardInputUI.Y6();
        TransferRecordParcel transferRecordParcel = bankRemitBankcardInputUI.H;
        String str = transferRecordParcel.f147164d;
        String str2 = bankRemitBankcardInputUI.f147189z;
        m2.j("MicroMsg.BankRemitBankcardInputUI", "do query bankinfo by seq: %s", str);
        bankRemitBankcardInputUI.doSceneProgress(new vk3.a(str, str2, transferRecordParcel.f147168h), false);
        x3.i(new r(this), 500L);
        bankRemitBankcardInputUI.f147180q.setVisibility(8);
        bankRemitBankcardInputUI.hideVKB();
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI$27", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
