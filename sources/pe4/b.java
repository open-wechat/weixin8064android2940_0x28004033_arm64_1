package pe4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import jf4.z;
import pb0.a3;
import w95.b0;

/* loaded from: classes10.dex */
public class b extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f326760c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(u uVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f326760c = uVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        m2.j("MicroMsg.PayProcess", "onNext for select bank card", null);
        this.f326760c.f200444c.putInt("key_err_code", 0);
        Bankcard bankcard = (Bankcard) this.f326760c.f200444c.getParcelable("key_bankcard");
        if (bankcard == null) {
            m2.j("MicroMsg.PayProcess", "directToBindNew()", null);
            u uVar = this.f326760c;
            uVar.f200444c.putInt("key_pay_flag", 2);
            uVar.o(this.f390010a, 0, uVar.f200444c);
        } else if (((a3) n0.c(a3.class)).f326223d.a(bankcard.field_bankcardType) != null) {
            g();
        } else {
            this.f390011b.d(new z("", "", null), true);
        }
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0 && (n1Var instanceof re4.c)) {
            m2.j("MicroMsg.PayProcess", "onSceneEnd for select bank card, forward", null);
            u uVar = this.f326760c;
            uVar.o(this.f390010a, 0, uVar.f200444c);
            return true;
        }
        if (i16 == 0 && i17 == 0 && (n1Var instanceof z)) {
            m2.j("MicroMsg.PayProcess", "onSceneEnd for select bank card, directToNext", null);
            g();
        }
        return false;
    }

    public final void g() {
        m2.j("MicroMsg.PayProcess", "directToNext()", null);
        boolean z16 = this.f326760c.f200444c.getBoolean("key_balance_change_phone_need_confirm_phone", false);
        Authen authen = (Authen) this.f326760c.f200444c.getParcelable("key_authen");
        Orders orders = (Orders) this.f326760c.f200444c.getParcelable("key_orders");
        Bankcard bankcard = (Bankcard) this.f326760c.f200444c.getParcelable("key_bankcard");
        ElementQuery elementQueryA = ((a3) n0.c(a3.class)).f326223d.a(bankcard.field_bankcardType);
        this.f326760c.f200444c.putParcelable("elemt_query", elementQueryA);
        if (z16) {
            authen.f169526g = bankcard.field_bankcardType;
            authen.f169527h = bankcard.field_bindSerial;
            u uVar = this.f326760c;
            uVar.o(this.f390010a, 0, uVar.f200444c);
            return;
        }
        authen.f169531o = "";
        authen.f169526g = bankcard.field_bankcardType;
        authen.f169527h = bankcard.field_bindSerial;
        this.f326760c.f200444c.putString("key_mobile", bankcard.field_mobile);
        if (elementQueryA != null && !elementQueryA.f169620i && !elementQueryA.f169621m) {
            this.f390011b.a(qe4.a.b(authen, orders, this.f326760c.f200444c.getBoolean("key_isbalance", false)), true);
            return;
        }
        m2.j("MicroMsg.PayProcess", "hy: need rewrite cvv or validThru", null);
        u uVar2 = this.f326760c;
        uVar2.o(this.f390010a, 0, uVar2.f200444c);
    }
}
