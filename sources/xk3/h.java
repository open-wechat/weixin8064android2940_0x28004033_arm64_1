package xk3;

import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.p55;

/* loaded from: classes8.dex */
public class h implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.k f424476a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424477b;

    public h(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.k kVar) {
        this.f424477b = bankRemitBankcardInputUI;
        this.f424476a = kVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424477b;
        bankRemitBankcardInputUI.M = false;
        vk3.k kVar = this.f424476a;
        p55 p55Var = kVar.f383963s;
        bankRemitBankcardInputUI.f147189z = p55Var.f407130h;
        bankRemitBankcardInputUI.f147183t = TransferRecordParcel.a(p55Var.f407129g);
        bankRemitBankcardInputUI.f147184u = TransferRecordParcel.a(kVar.f383963s.f407128f);
        m2.j("MicroMsg.BankRemitBankcardInputUI", "selfList: %d, freqList: %d", Integer.valueOf(bankRemitBankcardInputUI.f147183t.size()), Integer.valueOf(bankRemitBankcardInputUI.f147184u.size()));
        bankRemitBankcardInputUI.f147180q = (ListView) bankRemitBankcardInputUI.findViewById(R.id.k3p);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = bankRemitBankcardInputUI.f147183t;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        ArrayList arrayList3 = bankRemitBankcardInputUI.f147184u;
        if (arrayList3 != null) {
            arrayList.addAll(arrayList3);
        }
        bankRemitBankcardInputUI.f147180q.setOnItemClickListener(new s(bankRemitBankcardInputUI));
        bankRemitBankcardInputUI.f147182s = new t(bankRemitBankcardInputUI);
        wk3.h hVar = new wk3.h(bankRemitBankcardInputUI, arrayList);
        bankRemitBankcardInputUI.f147181r = hVar;
        bankRemitBankcardInputUI.f147180q.setAdapter((ListAdapter) hVar);
    }
}
