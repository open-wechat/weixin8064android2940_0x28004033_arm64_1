package pe4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import me4.f1;

/* loaded from: classes10.dex */
public class q extends t {
    @Override // w95.g
    public CharSequence a(int i16) {
        MMActivity mMActivity = this.f390010a;
        if (i16 == 0) {
            return mMActivity.getString(R.string.kff);
        }
        if (i16 != 1) {
            return null;
        }
        return mMActivity.getString(R.string.kfe);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        Orders orders = (Orders) objArr[0];
        Bankcard bankcard = f1.aa().da().f345170h;
        if (bankcard == null) {
            m2.j("MicroMsg.PayProcess", "balance == null", null);
            return false;
        }
        bankcard.H2 += orders.f169646h;
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
