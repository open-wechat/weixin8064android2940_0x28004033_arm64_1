package xk3;

import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class l1 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.e f424491a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitSelectPayeeUI f424492b;

    public l1(BankRemitSelectPayeeUI bankRemitSelectPayeeUI, vk3.e eVar) {
        this.f424492b = bankRemitSelectPayeeUI;
        this.f424491a = eVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2 = this.f424491a.f383943u;
        int i18 = BankRemitSelectPayeeUI.f147230r;
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424492b;
        bankRemitSelectPayeeUI.getClass();
        m2.j("MicroMsg.BankRemitSelectPayeeUI", "do remove record", null);
        int size = ((ArrayList) bankRemitSelectPayeeUI.f147234i).size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((TransferRecordParcel) ((ArrayList) bankRemitSelectPayeeUI.f147234i).get(size)).f147164d.equals(str2)) {
                ((ArrayList) bankRemitSelectPayeeUI.f147234i).remove(size);
                break;
            }
        }
        bankRemitSelectPayeeUI.f147233h.notifyDataSetChanged();
        if (bankRemitSelectPayeeUI.f147236n == null) {
            bankRemitSelectPayeeUI.f147236n = new ArrayList();
        }
        bankRemitSelectPayeeUI.f147236n.add(str2);
        bankRemitSelectPayeeUI.f147239q.putStringArrayListExtra("key_delete_seq_no_list", bankRemitSelectPayeeUI.f147236n);
        bankRemitSelectPayeeUI.setResult(0, bankRemitSelectPayeeUI.f147239q);
    }
}
