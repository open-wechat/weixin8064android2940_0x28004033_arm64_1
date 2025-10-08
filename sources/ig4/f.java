package ig4;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_payu.bind.ui.WalletPayUBankcardManageUI;
import com.tencent.mm.plugin.wallet_payu.bind.ui.WalletPayUCardElementUI;
import com.tencent.mm.plugin.wallet_payu.pwd.ui.WalletPayUCheckPwdUI;
import com.tencent.mm.ui.MMActivity;
import tw4.u7;
import w95.b0;

/* loaded from: classes10.dex */
public class f extends com.tencent.mm.wallet_core.h {
    @Override // com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        B(activity, WalletPayUCheckPwdUI.class, bundle);
        return this;
    }

    @Override // com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        m(activity);
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return "PayUBindProcess";
    }

    @Override // com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        if (this.f200444c.getInt("key_errcode_payu", -1) == 0) {
            u7.makeText(activity, R.string.kst, 0).show();
            i(activity, WalletPayUBankcardManageUI.class, -1, false);
        } else {
            u7.makeText(activity, R.string.klj, 0).show();
            i(activity, WalletPayUBankcardManageUI.class, 0, false);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (activity instanceof WalletPayUCheckPwdUI) {
            B(activity, WalletPayUCardElementUI.class, bundle);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, b0 b0Var) {
        if (mMActivity instanceof WalletPayUCheckPwdUI) {
            return new d(this, mMActivity, b0Var, this.f200444c);
        }
        if (mMActivity instanceof WalletPayUCardElementUI) {
            return new e(this, mMActivity, b0Var);
        }
        return null;
    }

    @Override // com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return false;
    }
}
