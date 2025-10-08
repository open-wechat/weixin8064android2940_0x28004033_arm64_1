package pe4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.utils.a1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class p extends t {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f326777c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, WalletBaseUI walletBaseUI, b0 b0Var) {
        super(uVar, walletBaseUI, b0Var);
        this.f326777c = uVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        z0 z0Var = (z0) objArr[1];
        u uVar = this.f326777c;
        Orders orders = (Orders) uVar.f200444c.getParcelable("key_orders");
        m2.j("MicroMsg.PayProcess", "WalletVerifyCodeUI onNext pay_flag : " + uVar.f200444c.getInt("key_pay_flag", 0), null);
        boolean z16 = uVar.f200444c.getBoolean("key_is_changing_balance_phone_num");
        int i16 = uVar.f200444c.getInt("key_pay_flag", 0);
        b0 b0Var = this.f390011b;
        if (i16 == 1) {
            z0Var.f345193a = "1";
            if (z16) {
                b0Var.d(qe4.a.c(z0Var, orders), true);
            } else {
                ue4.g gVarD = qe4.a.d(z0Var, orders);
                if (gVarD != null) {
                    b0Var.d(gVarD, true);
                }
            }
            return true;
        }
        if (i16 == 2) {
            if (uVar.r()) {
                z0Var.f345193a = "5";
            } else {
                z0Var.f345193a = "2";
            }
            if (z16) {
                b0Var.d(qe4.a.c(z0Var, orders), true);
            } else {
                ue4.g gVarD2 = qe4.a.d(z0Var, orders);
                if (gVarD2 != null) {
                    b0Var.d(gVarD2, true);
                }
            }
            return true;
        }
        if (i16 != 3) {
            return false;
        }
        if (uVar.r()) {
            z0Var.f345193a = "6";
        } else {
            z0Var.f345193a = "3";
        }
        if (z16) {
            b0Var.d(qe4.a.c(z0Var, orders), true);
        } else {
            ue4.g gVarD3 = qe4.a.d(z0Var, orders);
            if (gVarD3 != null) {
                b0Var.d(gVarD3, true);
            }
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        if (!(n1Var instanceof ue4.g) && !(n1Var instanceof ue4.b)) {
            return n1Var instanceof re4.b;
        }
        ue4.g gVar = (ue4.g) n1Var;
        boolean z16 = gVar.isPaySuccess;
        u uVar = this.f326777c;
        if (z16) {
            uVar.f200444c.putParcelable("key_orders", gVar.f372596x);
        }
        RealnameGuideHelper realnameGuideHelper = gVar.f200704s;
        if (realnameGuideHelper != null) {
            uVar.f200444c.putParcelable("key_realname_guide_helper", realnameGuideHelper);
        }
        g0.INSTANCE.c(10707, 1, Integer.valueOf((int) ((System.currentTimeMillis() - a1.f170813a) / 1000)));
        return false;
    }

    @Override // w95.g
    public boolean f(Object... objArr) {
        u uVar = this.f326777c;
        re4.b bVar = uVar.f326780e;
        if (bVar == null) {
            return false;
        }
        bVar.resend();
        this.f390011b.a(uVar.f326780e, false);
        return true;
    }
}
