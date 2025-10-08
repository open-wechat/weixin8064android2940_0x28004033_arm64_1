package pe4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import jf4.e0;
import w95.b0;

/* loaded from: classes10.dex */
public class o extends t {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f326776c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar, WalletBaseUI walletBaseUI, b0 b0Var) {
        super(uVar, walletBaseUI, b0Var);
        this.f326776c = uVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        Authen authen = (Authen) objArr[0];
        Orders orders = (Orders) objArr[1];
        StringBuilder sb6 = new StringBuilder("WalletCardElementUI onNext pay_flag : ");
        u uVar = this.f326776c;
        sb6.append(uVar.f200444c.getInt("key_pay_flag", 0));
        m2.j("MicroMsg.PayProcess", sb6.toString(), null);
        int i16 = uVar.f200444c.getInt("key_pay_flag", 0);
        b0 b0Var = this.f390011b;
        if (i16 == 1) {
            if (uVar.r()) {
                authen.f169523d = 4;
            } else {
                authen.f169523d = 1;
            }
            b0Var.d(new re4.b(authen, orders, false), true);
            return true;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return false;
            }
            if (uVar.r()) {
                authen.f169523d = 6;
            } else {
                authen.f169523d = 3;
            }
            b0Var.d(new re4.b(authen, orders, false), true);
            return true;
        }
        if (uVar.r()) {
            authen.f169523d = 5;
        } else {
            authen.f169523d = 2;
        }
        if (uVar.f200444c.getBoolean("key_is_changing_balance_phone_num", false)) {
            b0Var.d(qe4.a.b(authen, orders, uVar.f200444c.getBoolean("key_isbalance", false)), true);
        } else {
            b0Var.d(new re4.b(authen, orders, false), true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        PayInfo payInfo;
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof re4.b;
        u uVar = this.f326776c;
        if (z16) {
            re4.b bVar = (re4.b) n1Var;
            uVar.f326780e = bVar;
            uVar.f200444c.putString("kreq_token", bVar.C);
            if (bVar.isPaySuccess) {
                uVar.f200444c.putParcelable("key_orders", bVar.A);
            }
            RealnameGuideHelper realnameGuideHelper = bVar.f200704s;
            if (realnameGuideHelper != null) {
                uVar.f200444c.putParcelable("key_realname_guide_helper", realnameGuideHelper);
            }
        } else if (n1Var instanceof re4.c) {
            re4.c cVar = (re4.c) n1Var;
            uVar.f326780e = cVar;
            uVar.f200444c.putString("kreq_token", cVar.C);
            if (cVar.isPaySuccess) {
                uVar.f200444c.putParcelable("key_orders", cVar.A);
            }
        }
        MMActivity mMActivity = this.f390010a;
        if (!uVar.t(mMActivity, null)) {
            if (!z16 || !((re4.b) n1Var).f344670x) {
                uVar.o(mMActivity, 0, uVar.f200444c);
            }
            return true;
        }
        Bundle bundle = uVar.f200444c;
        String str2 = "";
        if (bundle != null && (payInfo = (PayInfo) bundle.getParcelable("key_pay_info")) != null) {
            str2 = payInfo.f181654m;
        }
        this.f390011b.d(new e0(str2, 13), true);
        return true;
    }
}
