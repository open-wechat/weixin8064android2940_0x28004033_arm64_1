package hf4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import jf4.w;
import pb0.a3;
import pf4.l;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class g extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f261283c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f261283c = jVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        return this.f390010a.getString(R.string.l0h);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        j jVar = this.f261283c;
        jVar.a("WalletVerifyCodeUI onNext", objArr);
        m2.j("MicroMsg.BindCardProcess", "onNext, do bind verify!", null);
        z0 z0Var = (z0) objArr[1];
        if (((a3) n0.c(a3.class)).Ma().w()) {
            z0Var.f345193a = "2";
        } else {
            z0Var.f345193a = "1";
        }
        boolean zEquals = "realname_verify_process".equals(jVar.e());
        b0 b0Var = this.f390011b;
        if (zEquals) {
            b0Var.d(new w(z0Var, jVar.f200444c.getInt("entry_scene", -1), jVar.f200444c.getString("key_realname_sessionid")), true);
        } else {
            b0Var.d(new w(z0Var), true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof if4.a;
        j jVar = this.f261283c;
        if (z16) {
            m2.j("MicroMsg.BindCardProcess", "verify code success!", null);
            jVar.f200444c.putString("kreq_token", ((if4.a) n1Var).f269780e);
            return true;
        }
        if (!(n1Var instanceof w)) {
            return n1Var instanceof l;
        }
        jVar.F(this.f390011b);
        BindCardOrder bindCardOrder = ((w) n1Var).f279753d;
        if (bindCardOrder == null) {
            return false;
        }
        jVar.f200444c.putParcelable("key_bindcard_value_result", bindCardOrder);
        return false;
    }
}
