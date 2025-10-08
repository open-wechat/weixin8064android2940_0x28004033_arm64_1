package pe4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import w95.b0;
import wq4.lc;

/* loaded from: classes10.dex */
public class d extends t {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f326761c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(u uVar, WalletBaseUI walletBaseUI, b0 b0Var) {
        super(uVar, walletBaseUI, b0Var);
        this.f326761c = uVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        m2.j("MicroMsg.PayProcess", "start do authen", null);
        lc lcVar = (lc) objArr[0];
        u uVar = this.f326761c;
        Authen authen = (Authen) uVar.f200444c.getParcelable("key_authen");
        Bankcard bankcard = new Bankcard();
        bankcard.field_bindSerial = lcVar.f403941g;
        String str = lcVar.f403939e;
        bankcard.field_mobile = str;
        bankcard.field_desc = lcVar.f403942h;
        bankcard.field_bankcardType = authen.f169526g;
        uVar.f200444c.putString("key_mobile", str);
        uVar.f200444c.putParcelable("key_bankcard", bankcard);
        Orders orders = (Orders) uVar.f200444c.getParcelable("key_orders");
        authen.I = lcVar.f403938d;
        authen.f169522J = lcVar.f403941g;
        authen.K = lcVar.f403940f;
        authen.L = "1";
        re4.b bVarA = qe4.a.a(authen, orders, false);
        if (bVarA != null) {
            this.f390011b.d(bVarA, true);
        }
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof re4.b)) {
            return false;
        }
        m2.j("MicroMsg.PayProcess", "finish auth", null);
        re4.b bVar = (re4.b) n1Var;
        Authen authen = bVar.B;
        Orders orders = bVar.A;
        u uVar = this.f326761c;
        uVar.f200444c.putParcelable("key_authen", authen);
        uVar.f200444c.putParcelable("key_orders", orders);
        uVar.f200444c.putString("kreq_token", bVar.C);
        uVar.f200444c.putBoolean("key_is_return_from_switch_phone", true);
        uVar.f200444c.putInt("key_err_code", 0);
        Bankcard bankcard = (Bankcard) uVar.f200444c.getParcelable("key_bankcard");
        bankcard.field_bankcardType = authen.f169526g;
        bankcard.field_bindSerial = authen.f169527h;
        uVar.m(this.f390010a);
        return true;
    }
}
