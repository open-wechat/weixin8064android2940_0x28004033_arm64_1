package we4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet.pwd.ui.WalletForgotPwdBindNewUI;
import com.tencent.mm.plugin.wallet.pwd.ui.WalletForgotPwdSelectUI;
import com.tencent.mm.plugin.wallet.pwd.ui.WalletForgotPwdUI;
import com.tencent.mm.plugin.wallet.pwd.ui.WalletForgotPwdVerifyIdUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletBankcardIdUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletCardElementUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletConfirmCardIDUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletPwdConfirmUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletSetPasswordUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletVerifyCodeUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.Collections;
import me4.f1;
import tw4.e1;
import w95.b0;
import xe4.s;

/* loaded from: classes10.dex */
public class h extends hf4.b {

    /* renamed from: d */
    public g f391523d;

    /* renamed from: e */
    public s f391524e;

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        this.f200444c.putBoolean("key_is_oversea", !f1.aa().da().t());
        this.f200444c.putInt("key_support_bankcard", f1.aa().da().t() ? 1 : 2);
        this.f200444c.putBoolean("key_is_forgot_process", true);
        boolean z16 = bundle.getBoolean("isFromKinda");
        boolean z17 = bundle.getBoolean("isDomesticUser");
        if (f1.aa().da().t() || (z16 && z17)) {
            B(activity, WalletForgotPwdVerifyIdUI.class, bundle);
        } else {
            B(activity, WalletForgotPwdUI.class, bundle);
        }
        return this;
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return "ForgotPwdProcess";
    }

    @Override // com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        if (f1.aa().da().t()) {
            i(activity, WalletForgotPwdVerifyIdUI.class, -1, false);
            g gVar = this.f391523d;
            if (gVar != null) {
                gVar.run(0);
                return;
            }
            return;
        }
        i(activity, WalletForgotPwdUI.class, -1, false);
        g gVar2 = this.f391523d;
        if (gVar2 != null) {
            gVar2.run(-1);
        }
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (activity instanceof WalletForgotPwdUI) {
            if (bundle.containsKey("key_is_force_bind") && bundle.getBoolean("key_is_force_bind")) {
                B(activity, WalletForgotPwdBindNewUI.class, bundle);
                return;
            } else {
                B(activity, WalletCardElementUI.class, bundle);
                return;
            }
        }
        if (activity instanceof WalletCardElementUI) {
            if (r()) {
                B(activity, WalletSetPasswordUI.class, bundle);
                return;
            } else {
                B(activity, WalletVerifyCodeUI.class, bundle);
                return;
            }
        }
        if (activity instanceof WalletVerifyCodeUI) {
            B(activity, WalletSetPasswordUI.class, bundle);
            return;
        }
        if (activity instanceof WalletSetPasswordUI) {
            B(activity, WalletPwdConfirmUI.class, bundle);
            return;
        }
        if (activity instanceof WalletPwdConfirmUI) {
            f(activity, bundle);
            return;
        }
        if ((activity instanceof WalletBankcardIdUI) || (activity instanceof WalletConfirmCardIDUI)) {
            a("startActivity2", activity, WalletCardElementUI.class, bundle, "flag: 67108864");
            Intent intent = new Intent(activity, (Class<?>) WalletCardElementUI.class);
            intent.putExtra("process_id", h.class.hashCode());
            intent.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/wallet_core/WalletProcess", "startActivity", "(Landroid/app/Activity;Ljava/lang/Class;ILandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/wallet_core/WalletProcess", "startActivity", "(Landroid/app/Activity;Ljava/lang/Class;ILandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (bundle != null) {
                this.f200444c.putAll(bundle);
            }
            this.f200444c.getInt("key_support_bankcard", 1);
            return;
        }
        if (activity instanceof WalletForgotPwdVerifyIdUI) {
            if (!bundle.containsKey("key_is_support_face") || bundle.getInt("key_is_support_face") != 1) {
                m2.j("MicroMsg.ProcessManager", "forward not support face", null);
                B(activity, WalletForgotPwdUI.class, bundle);
                return;
            } else {
                m2.j("MicroMsg.ProcessManager", "forward support face", null);
                g0.INSTANCE.c(15774, Integer.valueOf(this.f200444c.getInt("key_forgot_scene", 1)), 1);
                B(activity, WalletForgotPwdSelectUI.class, bundle);
                return;
            }
        }
        if (activity instanceof WalletForgotPwdSelectUI) {
            if (bundle.containsKey("key_select_bank_card") && bundle.getBoolean("key_select_bank_card")) {
                m2.j("MicroMsg.ProcessManager", "forward select bankcard", null);
                B(activity, WalletForgotPwdUI.class, bundle);
            } else {
                m2.j("MicroMsg.ProcessManager", "forward after face check", null);
                B(activity, WalletSetPasswordUI.class, bundle);
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, b0 b0Var) {
        if (mMActivity instanceof WalletForgotPwdUI) {
            return new a(this, mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletForgotPwdVerifyIdUI) {
            return new b(this, mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletCardElementUI) {
            return new c(this, mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletVerifyCodeUI) {
            return new d(this, mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletPwdConfirmUI) {
            return new e(this, mMActivity, b0Var);
        }
        return null;
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public int q(MMActivity mMActivity, int i16) {
        return R.string.km1;
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return activity instanceof WalletPwdConfirmUI;
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public boolean w(WalletBaseUI walletBaseUI, int i16, String str) {
        if (i16 != 404) {
            return false;
        }
        e1.D(walletBaseUI, str, null, walletBaseUI.getString(R.string.km1), false, new f(this, walletBaseUI));
        return true;
    }
}
