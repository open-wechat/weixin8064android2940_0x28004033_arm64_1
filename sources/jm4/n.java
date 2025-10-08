package jm4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.utils.a1;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.r1;
import jf4.z;
import pb0.a3;
import rf4.y0;
import tw4.e1;
import w95.b0;

/* loaded from: classes10.dex */
public class n extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public Authen f281363c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f281364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281364d = qVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        a1.e();
        Authen authen = new Authen();
        this.f281363c = authen;
        authen.f169532p = (String) objArr[0];
        authen.f169526g = (String) objArr[1];
        authen.f169531o = (String) objArr[2];
        q qVar = this.f281364d;
        qVar.f200444c.putString("key_bank_phone", (String) objArr[3]);
        this.f281363c.f169523d = ((a3) n0.c(a3.class)).Ma().w() ? 2 : 1;
        Authen authen2 = this.f281363c;
        authen2.f169530n = 1;
        authen2.f169538v = (PayInfo) qVar.f200444c.getParcelable("key_pay_info");
        this.f281363c.f169525f = qVar.f200444c.getString("key_pwd1");
        if (!qVar.f200444c.getBoolean("key_has_indentity_info", false)) {
            this.f281363c.f169528i = qVar.f200444c.getString("key_name");
            this.f281363c.f169529m = qVar.f200444c.getString("key_indentity");
        }
        qVar.f200444c.putString("key_mobile", r1.g0(this.f281363c.f169531o));
        qVar.f200444c.putBoolean("key_is_oversea", false);
        this.f390011b.d(new if4.a(this.f281363c, "", ""), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof if4.a)) {
            return false;
        }
        if4.a aVar = (if4.a) n1Var;
        if (aVar.f269781f == null) {
            q qVar = this.f281364d;
            qVar.f200444c.putString("kreq_token", aVar.f269780e);
            qVar.o(this.f390010a, 0, qVar.f200444c);
            return true;
        }
        m2.j("MicroMsg.OpenWXCreditProcess", "NetSceneTenpayBindBankcard show juveniles dialog", null);
        MMActivity mMActivity = this.f390010a;
        y0 y0Var = aVar.f269781f;
        e1.z(mMActivity, y0Var.f345184a, "", y0Var.f345186c, y0Var.f345185b, new l(this), new m(this));
        return true;
    }

    @Override // w95.g
    public boolean f(Object... objArr) {
        this.f390011b.d(new z("", (String) objArr[0], (PayInfo) this.f281364d.f200444c.getParcelable("key_pay_info")), true);
        return true;
    }
}
