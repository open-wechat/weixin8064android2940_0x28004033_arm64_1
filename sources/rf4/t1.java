package rf4;

import android.text.TextUtils;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class t1 {

    /* renamed from: a */
    public ArrayList f345144a = new ArrayList();

    /* renamed from: b */
    public String f345145b;

    public Bankcard a(String str) {
        Bankcard bankcard;
        if (this.f345144a.size() <= 0) {
            m2.e("MicroMsg.WalletRepaymentBankcardMgr", "repayment bankcard list size is 0", null);
            return null;
        }
        Iterator it = this.f345144a.iterator();
        while (true) {
            if (!it.hasNext()) {
                bankcard = null;
                break;
            }
            bankcard = (Bankcard) it.next();
            if (bankcard.field_bindSerial.equals(str)) {
                break;
            }
        }
        if (bankcard == null) {
            m2.e("MicroMsg.WalletRepaymentBankcardMgr", "getBankcardBySerialNo return null", null);
        } else {
            m2.j("MicroMsg.WalletRepaymentBankcardMgr", "getBankcardBySerialNo succ", null);
        }
        return bankcard;
    }

    public Bankcard b() {
        if (!c()) {
            m2.e("MicroMsg.WalletRepaymentBankcardMgr", "Repayment card list is null", null);
            return null;
        }
        if (!TextUtils.isEmpty(this.f345145b)) {
            return a(this.f345145b);
        }
        m2.j("MicroMsg.WalletRepaymentBankcardMgr", "last_use_card_serialno is empty,return the first one", null);
        return (Bankcard) this.f345144a.get(0);
    }

    public boolean c() {
        return this.f345144a.size() > 0;
    }
}
