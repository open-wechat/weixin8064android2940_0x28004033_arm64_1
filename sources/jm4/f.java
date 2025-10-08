package jm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class f extends w95.g {
    public f(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
    }

    @Override // w95.g
    public boolean c(Object... objArr) {
        Bankcard bankcard = (Bankcard) objArr[0];
        this.f390011b.d(new km4.d(bankcard.field_bindSerial, true, bankcard.field_bankcardType), true);
        return true;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
