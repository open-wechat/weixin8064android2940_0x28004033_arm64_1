package ig4;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardDetailUI;
import com.tencent.mm.plugin.wallet_payu.bind.ui.WalletPayUBankcardDetailUI;
import com.tencent.mm.plugin.wallet_payu.pwd.ui.WalletPayUCheckPwdUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import tw4.u7;
import w95.b0;

/* loaded from: classes10.dex */
public class h extends je4.b {
    @Override // je4.b
    public void F(Activity activity, Bundle bundle) {
        B(activity, WalletPayUBankcardDetailUI.class, bundle);
    }

    @Override // je4.b, com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        if (this.f200444c.getInt("key_errcode_payu", -1) == 0) {
            u7.makeText(activity, R.string.kst, 0).show();
        } else {
            u7.makeText(activity, R.string.klj, 0).show();
        }
        m2.j("MicroMsg.PayUUnbindProcess", " walletMallV2 switch is \uff1a%s", Boolean.TRUE);
        j(activity, "mall", ".ui.MallIndexUIv2");
    }

    @Override // je4.b, com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (activity instanceof WalletBankcardDetailUI) {
            B(activity, WalletPayUCheckPwdUI.class, bundle);
        } else if (activity instanceof WalletPayUCheckPwdUI) {
            f(activity, bundle);
        }
    }

    @Override // je4.b, com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, b0 b0Var) {
        return mMActivity instanceof WalletPayUCheckPwdUI ? new g(this, mMActivity, b0Var) : super.p(mMActivity, b0Var);
    }

    @Override // je4.b, com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return false;
    }
}
