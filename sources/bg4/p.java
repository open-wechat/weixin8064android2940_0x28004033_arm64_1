package bg4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet.balance.model.lqt.e3;
import com.tencent.mm.plugin.wallet_ecard.ui.WalletOpenLqbProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import tw4.e1;
import w95.b0;
import wq4.e34;
import wq4.up4;

/* loaded from: classes10.dex */
public class p extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f15728c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f15728c = rVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        ((Integer) objArr[0]).intValue();
        String str = (String) objArr[1];
        b0 b0Var = this.f390011b;
        b0Var.c(2996);
        b0Var.a(new e3(r.F(this.f15728c), str), true);
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        com.tencent.mm.plugin.wallet.balance.ui.lqt.d dVar;
        if (!(n1Var instanceof e3)) {
            return false;
        }
        m2.j("MicroMsg.OpenECardProcess", "openLqbAccount scene end, errType: %s, errCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        e3 e3Var = (e3) n1Var;
        Bundle bundle = new Bundle();
        r rVar = this.f15728c;
        MMActivity mMActivity = this.f390010a;
        if (i16 == 0 && i17 == 0) {
            up4 up4Var = e3Var.f167603d;
            e34 e34Var = up4Var.f411843f;
            if (e34Var != null && (mMActivity instanceof WalletOpenLqbProxyUI) && (dVar = ((WalletOpenLqbProxyUI) mMActivity).f170999e) != null) {
                dVar.a(e34Var, null);
            }
            if (up4Var.f411841d == 0) {
                rVar.f200444c.putBoolean("key_goto_lqt_detail", true);
                bundle.putInt("key_process_result_code", -1);
            } else if (up4Var.f411843f == null) {
                m2.j("MicroMsg.OpenECardProcess", "toast: %s", up4Var.f411842e);
                co.a.makeText(mMActivity, up4Var.f411842e, 1).show();
            }
        } else {
            m2.s("MicroMsg.OpenECardProcess", "net error: %s", n1Var);
            e1.E(mMActivity, ag4.f.a(mMActivity, str), "", false);
        }
        rVar.f(mMActivity, bundle);
        return true;
    }
}
