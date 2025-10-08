package xk3;

import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class r1 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.h f424513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitSelectPayeeUI f424514b;

    public r1(BankRemitSelectPayeeUI bankRemitSelectPayeeUI, vk3.h hVar) {
        this.f424514b = bankRemitSelectPayeeUI;
        this.f424513a = hVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.BankRemitSelectPayeeUI", "modify success", null);
        vk3.h hVar = this.f424513a;
        String str2 = hVar.f383954u;
        String str3 = hVar.f383955v;
        int i18 = BankRemitSelectPayeeUI.f147230r;
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424514b;
        bankRemitSelectPayeeUI.getClass();
        m2.j("MicroMsg.BankRemitSelectPayeeUI", "do modify record", null);
        if (bankRemitSelectPayeeUI.f147235m == null) {
            bankRemitSelectPayeeUI.f147235m = new ArrayList();
        }
        int size = ((ArrayList) bankRemitSelectPayeeUI.f147234i).size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            TransferRecordParcel transferRecordParcel = (TransferRecordParcel) ((ArrayList) bankRemitSelectPayeeUI.f147234i).get(size);
            if (transferRecordParcel.f147164d.equals(str2)) {
                transferRecordParcel.f147170m = str3;
                bankRemitSelectPayeeUI.f147235m.add(transferRecordParcel);
                break;
            }
        }
        bankRemitSelectPayeeUI.f147233h.notifyDataSetChanged();
        bankRemitSelectPayeeUI.f147239q.putParcelableArrayListExtra("key_modified_record_list", bankRemitSelectPayeeUI.f147235m);
        bankRemitSelectPayeeUI.setResult(0, bankRemitSelectPayeeUI.f147239q);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14673, 5);
    }
}
