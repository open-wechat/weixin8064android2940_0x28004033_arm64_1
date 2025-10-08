package hf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.ui.MMActivity;
import pf4.l;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class h extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f261284c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f261284c = jVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        z0 z0Var = (z0) objArr[0];
        j jVar = this.f261284c;
        jVar.f200444c.getString("verify_card_flag", "0");
        boolean zEquals = "realname_verify_process".equals(jVar.e());
        b0 b0Var = this.f390011b;
        if (zEquals) {
            b0Var.a(new if4.b(z0Var, jVar.f200444c.getInt("entry_scene", -1), jVar.f200444c.getString("key_realname_sessionid"), (RealNameBundle) jVar.f200444c.getParcelable("realname_verify_process_bundle")), true);
        } else {
            b0Var.a(new if4.b(z0Var), true);
        }
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof if4.b)) {
            return n1Var instanceof l;
        }
        b0 b0Var = this.f390011b;
        j jVar = this.f261284c;
        jVar.F(b0Var);
        BindCardOrder bindCardOrder = ((if4.b) n1Var).f269782d;
        if (bindCardOrder == null) {
            return false;
        }
        jVar.f200444c.putParcelable("key_bindcard_value_result", bindCardOrder);
        return false;
    }
}
