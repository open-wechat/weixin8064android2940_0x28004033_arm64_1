package xk3;

import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o1 implements tw4.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TransferRecordParcel f424501a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitSelectPayeeUI f424502b;

    public o1(BankRemitSelectPayeeUI bankRemitSelectPayeeUI, TransferRecordParcel transferRecordParcel) {
        this.f424502b = bankRemitSelectPayeeUI;
        this.f424501a = transferRecordParcel;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        TransferRecordParcel transferRecordParcel = this.f424501a;
        String str = transferRecordParcel.f147170m;
        if ((str == null && charSequence == null) || (str != null && str.equals(charSequence))) {
            m2.j("MicroMsg.BankRemitSelectPayeeUI", "no change: %s, %s", transferRecordParcel.f147170m, charSequence);
            return true;
        }
        String str2 = transferRecordParcel.f147164d;
        String str3 = "" + ((Object) charSequence);
        int i16 = BankRemitSelectPayeeUI.f147230r;
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424502b;
        bankRemitSelectPayeeUI.getClass();
        m2.j("MicroMsg.BankRemitSelectPayeeUI", "do modify remark: %s", str3);
        bankRemitSelectPayeeUI.doSceneProgress(new vk3.h(str2, str3), true);
        return true;
    }
}
